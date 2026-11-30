package ao.atende.identity;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class AuditAccess {

    private final JdbcClient jdbc;

    AuditAccess(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<Actor> resolve(Jwt token) {
        if (!"Bearer".equals(token.getClaimAsString("typ"))) {
            return Optional.empty();
        }
        UUID subject;
        try {
            subject = UUID.fromString(token.getSubject() == null ? "" : token.getSubject());
            if (!subject.toString().equals(token.getSubject())) {
                return Optional.empty();
            }
        } catch (IllegalArgumentException ignored) {
            return Optional.empty();
        }

        boolean mfa = "2".equals(token.getClaimAsString("acr"));
        return jdbc.sql("""
                SELECT u.id, u.enabled, EXISTS (
                    SELECT 1 FROM atende.user_roles AS g
                    WHERE g.user_id = u.id AND g.role_code = 'AUDITOR' AND g.territory_code IS NULL
                ) AS global_auditor
                FROM atende.users AS u WHERE u.oidc_subject = :subject
                """)
                .param("subject", subject)
                .query((rs, row) -> new Actor(rs.getObject("id", UUID.class),
                        rs.getBoolean("enabled") && rs.getBoolean("global_auditor") && mfa))
                .optional();
    }

    public record Actor(UUID id, boolean canReadAudit) {}
}
