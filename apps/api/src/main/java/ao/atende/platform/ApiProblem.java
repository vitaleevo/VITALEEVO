package ao.atende.platform;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.net.URI;

public enum ApiProblem {
    AUTHENTICATION_REQUIRED(HttpStatus.UNAUTHORIZED, "authentication-required", "Autenticação necessária"),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "access-denied", "Acesso negado"),
    INVALID_PAGINATION(HttpStatus.BAD_REQUEST, "invalid-pagination", "Paginação inválida"),
    SERVICE_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, "service-unavailable", "Serviço indisponível");

    private final HttpStatus status;
    private final String type;
    private final String title;

    ApiProblem(HttpStatus status, String type, String title) {
        this.status = status;
        this.type = type;
        this.title = title;
    }

    public ProblemDetail toDetail(HttpServletRequest request) {
        var detail = ProblemDetail.forStatus(status);
        detail.setType(URI.create("urn:atende:problem:" + type));
        detail.setTitle(title);
        detail.setProperty("code", name());
        detail.setProperty("traceId", CorrelationFilter.requestId(request));
        return detail;
    }
}
