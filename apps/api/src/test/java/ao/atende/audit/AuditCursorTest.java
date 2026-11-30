package ao.atende.audit;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AuditCursorTest {

    @Test
    void roundTripsTimestampAndId() {
        var id = UUID.randomUUID();
        var timestamp = Instant.parse("2026-11-30T10:10:10.123456Z");
        var entry = new AuditEntry(id, null, "AUDIT_LOG_READ", "AUDIT_LOG", null, timestamp, id, "ALLOWED");
        assertThat(AuditCursor.parse(AuditCursor.from(entry))).isEqualTo(new AuditCursor(timestamp, id));
    }

    @Test
    void rejectsInvalidAndOversizedCursors() {
        assertThat(AuditCursor.parse(null)).isNull();
        for (var value : new String[]{"", "not a cursor", "YQ", "a".repeat(97)}) {
            assertThatThrownBy(() -> AuditCursor.parse(value)).isInstanceOf(IllegalArgumentException.class);
        }
    }
}
