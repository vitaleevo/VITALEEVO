# 07 — Contratos REST e eventos

Base `/api/v1`, HTTPS, JSON UTF-8, OpenAPI 3.1 gerado/validado, OAuth2/OIDC para utilizadores autenticados, autorização por recurso, rate limit e correlation ID. Expor apenas dados necessários. IDs UUID, timestamps ISO 8601 UTC, valores `amountMinor` como strings de inteiros exactos em cêntimos. Erros RFC 9457 `application/problem+json` sem stack trace. Listas com `limit` (default 25, máximo 100) e cursor opaco.

## Endpoints mínimos
| Método | Path | Actor / comportamento |
|---|---|---|
| GET | /public/config | Público: métodos activos, mínimo, políticas vigentes |
| GET | /campaigns | Público: só publicados e visíveis |
| GET | /campaigns/{id} | Público: detalhe redigido |
| POST | /donations | Convidado/doador: cria intenção lógica de contribuição |
| POST | /donations/{id}/payment-intents | Titular/token convidado: cria tentativa no prestador |
| GET | /donations/{id} | Titular/token convidado: estado e referência mascarada |
| GET | /donations/{id}/receipt | Titular/token convidado: recibo com acesso protegido |
| GET | /me/donations | Doador autenticado: histórico próprio |
| POST | /recurring-donations | Doador: P1, mandato explícito |
| POST | /recurring-donations/{id}/cancel | Titular: cancela futuras cobranças |
| POST | /webhooks/payments/{provider} | Prestador: autenticação de webhook, inbox durável |
| POST | /assistance-requests | Cidadão/representante/operador assistido |
| GET | /assistance-requests/{id} | Titular ou operador autorizado |
| POST | /assistance-requests/{id}/documents | Titular/operador; upload com validação |
| POST | /assistance-requests/{id}/appeals | Titular; revisão independente |
| POST | /admin/cases/{id}/assessments | Assistente social atribuído |
| POST | /admin/cases/{id}/decisions | Revisor social autorizado |
| POST | /admin/cases/{id}/deliveries | Operador autorizado, evidência |
| POST | /admin/campaigns | Gestor; rascunho |
| POST | /admin/campaigns/{id}/submit | Gestor; revisão |
| POST | /admin/campaigns/{id}/approve | Revisor independente |
| POST | /admin/campaigns/{id}/publish | Publicador autorizado; política vigente |
| POST | /admin/campaigns/{id}/suspend | Actor autorizado, motivo |
| POST | /admin/expenses | Solicitante; cria rascunho |
| POST | /admin/expenses/{id}/submit | Reserva atómica e revisão |
| POST | /admin/expenses/{id}/approve | Aprovador distinto; versão e hash |
| POST | /admin/expenses/{id}/reject | Aprovador; fundamento |
| POST | /admin/expenses/{id}/disbursements | Executor distinto; instrução controlada |
| POST | /admin/refunds | Solicitante; autorização independente posterior |
| POST | /admin/refunds/{id}/approve | Aprovador independente |
| POST | /admin/reconciliation/imports | Analista; importação validada |
| POST | /admin/reconciliation/items/{id}/resolve | Analista; proposta/revisão conforme risco |
| GET | /admin/ledger/entries | Financeiro/auditor autorizado |
| GET | /admin/audit-logs | Auditor autorizado, filtros |
| GET | /public/transparency | Público; snapshot reconciliado |
| GET | /public/reports | Público; versões aprovadas |
| POST | /complaints | Público/autenticado; protocolo confidencial |
| POST | /admin/configurations/{id}/approve | Revisor independente |

Rotas administrativas adicionais de listagem, consulta e comandos devem ser especificadas no OpenAPI antes da implementação. Não oferecer PATCH arbitrário em estado financeiro; usar comandos explícitos com validação de transição.

## Exemplo de pedido e resposta
`POST /api/v1/donations` — `Idempotency-Key: <uuid>`
```json
{"amountMinor":"10000","currency":"AOA","fundType":"GENERAL","campaignId":null,"anonymousPublicly":true,"frequency":"ONE_TIME","policyVersion":"v1"}
```
Resposta `201 Created`:
```json
{"id":"00000000-0000-4000-8000-000000000001","amountMinor":"10000","currency":"AOA","status":"CREATED","paymentRequired":true}
```
Em convidado, entregar token opaco de escopo restrito por mecanismo seguro; armazenar apenas hash, expirar, evitar query strings/logs. Em criação de intenção, `paymentMethod` deve pertencer à configuração activa. Resposta do gateway com redirect URL validada, referência ou instruções conforme método contratado; nunca inventar credenciais ou referência real. O frontend consulta estado; retorno do gateway não confirma pagamento.

## Erro exemplificativo
```json
{"type":"urn:atende:problem:insufficient-funds","title":"Saldo insuficiente","status":409,"code":"INSUFFICIENT_FUNDS","traceId":"example-trace"}
```
400 formato inválido; 401 ausência de autenticação; 403 operação proibida; 404 recurso inexistente ou não visível; 409 estado, versão ou idempotência conflitante; 422 validação de domínio; 429 rate limit; 503 dependência indisponível. Evitar enumeração de beneficiários.

## Idempotência e concorrência
Obrigatória em criação de pagamento, despesas, aprovações, desembolsos, devoluções, importações e comandos com efeitos financeiros. Mesmo actor/operação/chave e hash retorna resultado equivalente; hash divergente retorna 409. Usar `If-Match` ou versão explícita em comandos sobre recursos mutáveis; aprovação sobre versão antiga retorna 409. Chaves técnicas não substituem constraints permanentes de transacções e eventos.

## Eventos internos (outbox)
DonationCreated, PaymentConfirmed, PaymentSettled, PaymentReconciled, PaymentRefunded, PaymentReversed, FundsAllocated, FundsReserved, ReservationReleased, ExpenseApproved, DisbursementConfirmed, CampaignPublished, AssistanceRequestSubmitted, AssistanceApproved, AssistanceDelivered, ReportPublished, FraudAlertRaised. Envelope: eventId, eventType, schemaVersion, aggregateId, aggregateVersion, occurredAt, correlationId, payload mínimo. Entrega pelo menos uma vez; consumidor idempotente; versionar schema; sem PII clínica em eventos genéricos.
