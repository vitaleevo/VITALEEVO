package ao.atende.audit;

import java.util.List;

record AuditPage(List<AuditEntry> items, String nextCursor) {}
