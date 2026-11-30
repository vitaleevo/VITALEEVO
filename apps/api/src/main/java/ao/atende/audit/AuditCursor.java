package ao.atende.audit;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Base64;
import java.util.UUID;

record AuditCursor(Instant occurredAt, UUID id) {

    static AuditCursor parse(String raw) {
        if (raw == null) {
            return null;
        }
        if (raw.length() > 96) {
            throw invalid();
        }
        try {
            var value = new String(Base64.getUrlDecoder().decode(raw), StandardCharsets.UTF_8);
            var parts = value.split("\\|", -1);
            if (parts.length != 2) {
                throw invalid();
            }
            var cursor = new AuditCursor(Instant.parse(parts[0]), UUID.fromString(parts[1]));
            if (!cursor.encode().equals(raw) || cursor.occurredAt().isBefore(Instant.EPOCH)
                    || cursor.occurredAt().isAfter(Instant.parse("9999-12-31T23:59:59Z"))) {
                throw invalid();
            }
            return cursor;
        } catch (IllegalArgumentException | DateTimeParseException ex) {
            throw invalid();
        }
    }

    static String from(AuditEntry entry) {
        return new AuditCursor(entry.occurredAt(), entry.id()).encode();
    }

    private String encode() {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString((occurredAt + "|" + id).getBytes(StandardCharsets.UTF_8));
    }

    private static IllegalArgumentException invalid() {
        return new IllegalArgumentException("Cursor de auditoria inválido.");
    }
}
