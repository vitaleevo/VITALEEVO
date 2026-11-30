package ao.atende.audit;

import java.time.Instant;
import java.util.UUID;

record AuditEntry(UUID id, UUID actorId, String action, String resourceType, UUID resourceId,
                  Instant occurredAt, UUID correlationId, String outcome) {}
