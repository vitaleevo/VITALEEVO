# 05 — Arquitectura técnica e requisitos não funcionais

## Decisão arquitectural proposta (ADR-001)
Monólito modular, frontend separado, PostgreSQL como fonte de verdade, processamento assíncrono com outbox/inbox. Não iniciar com microsserviços, blockchain ou Kubernetes. Stack proposta: Next.js + React + TypeScript + Tailwind/shadcn; Java/Spring Boot; PostgreSQL; Keycloak/OIDC; Redis para cache/rate limiting (não é fonte financeira); RabbitMQ; armazenamento privado S3; Docker, Nginx, GitHub Actions, OpenTelemetry, Prometheus/Grafana. Fixar versões estáveis compatíveis após verificação das respectivas documentações; não presumir versões. Se alternativa for necessária, apresentar ADR e pedir aprovação antes de substituir.

```mermaid
flowchart TD
  U[Website e portais] --> W[CDN / WAF / reverse proxy]
  W --> F[Next.js]
  F --> B[Spring Boot modular API]
  W --> H[Webhook endpoint]
  H --> B
  B --> P[(PostgreSQL)]
  B --> K[Keycloak OIDC]
  B --> R[Redis]
  B --> S[Private object storage]
  B --> Q[Outbox worker / RabbitMQ]
  Q --> N[Notificações e reconciliação]
  B --> G[Payment provider adapter]
```

## Bounded contexts
Identity/access; donations; payments; ledger; reconciliation; funds/budget; expenses/disbursements; campaigns; beneficiaries/cases; social assessment; fulfilment; suppliers; reports/transparency; audit/risk; complaints; notifications; configurations; geography; partners/volunteers/inventory (P1). Cada módulo possui domínio, application services, ports, adapters e testes. Dependências unidireccionais e contratos públicos; proibir acesso arbitrário a repositórios de outro módulo. O núcleo financeiro partilha uma fronteira transaccional para invariantes de saldo e ledger. Eventos não substituem a consistência ACID financeira.

## Estrutura sugerida
```
atende/
  apps/web/                 # Next.js public e portais
  apps/api/                 # Spring Boot modules
  apps/worker/              # opcional; mesmo código de domínio
  infra/docker/             # local dev + compose
  infra/keycloak/           # realm de desenvolvimento, sem segredos
  docs/                     # specs, ADRs, runbooks, openapi
  tests/e2e/                # Playwright
  .github/workflows/        # CI/CD
  .env.example              # placeholders apenas
```

## RNF
| ID | Critério proposto |
|---|---|
| RNF-001 | Disponibilidade mensal 99,9% para serviços sob controlo da plataforma; medir dependências separadamente |
| RNF-002 | Testar inicialmente 100 mil contas e 1 milhão de pagamentos históricos com dados sintéticos |
| RNF-003 | Evoluir para 5 milhões de contas; não alegar capacidade sem carga comprovada |
| RNF-004 | API interna de leitura/escrita comum P95 ≤500 ms a 50 req/s sustentados em ambiente representativo; pagamento externo medido separadamente |
| RNF-005 | LCP ≤2,5 s no percentil 75 em perfil móvel definido; medir em dispositivo/rede representativos |
| RNF-006 | RTO ≤2 h, demonstrado em restauro |
| RNF-007 | RPO ≤5 min para DB; reconciliar eventos externos após recuperação |
| RNF-008 | Layout responsivo desde 320 px e optimizado para conexão limitada |
| RNF-009 | Objectivo WCAG 2.2 AA; testes automáticos e manuais |
| RNF-010 | Português de Angola; UTF-8; fuso Africa/Luanda na apresentação, UTC na persistência |
| RNF-011 | Valores monetários exactos e consistência ACID |
| RNF-012 | Logs estruturados sem segredos, métricas e tracing com correlation ID |
| RNF-013 | Configuração externa e versionada; ambientes isolados |
| RNF-014 | Migrações versionadas, rollback operacional documentado, backup antes de alterações irreversíveis |
| RNF-015 | Cobertura de todos os cenários financeiros críticos e de autorização; sem atalhos em produção |
| RNF-016 | Retenção e eliminação conforme política legal aprovada; backups respeitam expiração e restauro seguro |

## Infraestrutura e operação
Local: Docker Compose, DB, IdP, fila, storage compatível S3, mail sink e fake gateway. Staging isolado com sandbox real se credenciais autorizadas. Produção: TLS, rede privada de DB, backups PITR, IAM mínimo, secret manager, health checks, deploy rolling/blue-green conforme hosting, migrações expand/contract. Não expor portas administrativas publicamente. Testar restauração, não só backup. Monitorizar falhas de webhook, fila, lag de reconciliação, locks, saldo divergente, latência, disponibilidade e alertas. Runbooks: indisponibilidade bancária, pagamento incerto, fuga de dados, restauro, suspensão e retomada de arrecadação. Interromper novas cobranças em incidente sem impedir processamento seguro das confirmações existentes.
