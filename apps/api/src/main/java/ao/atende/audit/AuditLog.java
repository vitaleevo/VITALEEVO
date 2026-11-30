package ao.atende.audit;

import ao.atende.identity.AuditAccess;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
class AuditLog {

    private final AuditAccess access;
    private final AuditRepository repository;

    AuditLog(AuditAccess access, AuditRepository repository) {
        this.access = access;
        this.repository = repository;
    }

    @Transactional
    public Optional<AuditPage> read(Jwt token, String requestedLimit, String rawCursor, UUID correlationId) {
        var actor = access.resolve(token);
        if (actor.isEmpty() || !actor.get().canReadAudit()) {
            repository.recordRead(actor.map(AuditAccess.Actor::id).orElse(null), correlationId, false);
            return Optional.empty();
        }

        final int limit;
        final AuditCursor cursor;
        try {
            limit = Integer.parseInt(requestedLimit);
            if (limit < 1 || limit > 100) {
                throw new IllegalArgumentException();
            }
            cursor = AuditCursor.parse(rawCursor);
        } catch (IllegalArgumentException ex) {
            throw new InvalidPagination();
        }

        var entries = repository.read(cursor, limit + 1);
        boolean hasMore = entries.size() > limit;
        var items = hasMore ? List.copyOf(entries.subList(0, limit)) : entries;
        String nextCursor = hasMore ? AuditCursor.from(items.getLast()) : null;
        repository.recordRead(actor.get().id(), correlationId, true);
        return Optional.of(new AuditPage(items, nextCursor));
    }

    static class InvalidPagination extends RuntimeException {}
}
