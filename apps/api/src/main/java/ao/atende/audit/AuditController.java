package ao.atende.audit;

import ao.atende.platform.ApiProblem;
import ao.atende.platform.CorrelationFilter;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.CacheControl;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.transaction.TransactionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class AuditController {

    private final AuditLog audit;

    AuditController(AuditLog audit) {
        this.audit = audit;
    }

    @GetMapping("/api/v1/admin/audit-logs")
    ResponseEntity<?> read(@AuthenticationPrincipal Jwt token,
                           @RequestParam(defaultValue = "25") String limit,
                           @RequestParam(required = false) String cursor,
                           HttpServletRequest request) {
        var result = audit.read(token, limit, cursor, CorrelationFilter.requestId(request));
        if (result.isEmpty()) {
            return problem(ApiProblem.ACCESS_DENIED, request);
        }
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(result.get());
    }

    @ExceptionHandler(AuditLog.InvalidPagination.class)
    ResponseEntity<ProblemDetail> invalidPagination(HttpServletRequest request) {
        return problem(ApiProblem.INVALID_PAGINATION, request);
    }

    @ExceptionHandler({DataAccessException.class, TransactionException.class})
    ResponseEntity<ProblemDetail> databaseUnavailable(HttpServletRequest request) {
        LoggerFactory.getLogger(AuditController.class).error("Falha ao aceder ao registo de auditoria");
        return problem(ApiProblem.SERVICE_UNAVAILABLE, request);
    }

    private ResponseEntity<ProblemDetail> problem(ApiProblem kind, HttpServletRequest request) {
        var detail = kind.toDetail(request);
        return ResponseEntity.status(detail.getStatus()).cacheControl(CacheControl.noStore()).body(detail);
    }
}
