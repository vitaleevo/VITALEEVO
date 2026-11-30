package ao.atende.audit;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.sql.Types;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@Repository
class AuditRepository {

    private final JdbcClient jdbc;

    AuditRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    List<AuditEntry> read(AuditCursor cursor, int limit) {
        var statement = """
                SELECT id, actor_id, action, resource_type, resource_id, occurred_at, correlation_id, outcome
                FROM atende.audit_logs
                """;
        if (cursor != null) {
            statement += "WHERE (occurred_at, id) < (:occurredAt, :id)\n";
        }
        var query = jdbc.sql(statement + "ORDER BY occurred_at DESC, id DESC LIMIT :limit").param("limit", limit);
        if (cursor != null) {
            query.param("occurredAt", cursor.occurredAt().atOffset(ZoneOffset.UTC)).param("id", cursor.id());
        }

        return query.query((rs, row) -> new AuditEntry(rs.getObject("id", UUID.class),
                rs.getObject("actor_id", UUID.class), rs.getString("action"), rs.getString("resource_type"),
                rs.getObject("resource_id", UUID.class), rs.getObject("occurred_at", OffsetDateTime.class).toInstant(),
                rs.getObject("correlation_id", UUID.class), rs.getString("outcome"))).list();
    }

    void recordRead(UUID actor, UUID correlationId, boolean allowed) {
        jdbc.sql("""
                INSERT INTO atende.audit_logs (actor_id, action, resource_type, correlation_id, outcome)
                VALUES (:actor, 'AUDIT_LOG_READ', 'AUDIT_LOG', :correlationId, :outcome)
                """)
                .param("actor", actor, Types.OTHER)
                .param("correlationId", correlationId)
                .param("outcome", allowed ? "ALLOWED" : "DENIED")
                .update();
    }
}
