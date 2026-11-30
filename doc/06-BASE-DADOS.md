# 06 — Modelo de dados lógico e invariantes

Modelo proposto, não DDL executado. Implementar migrações Flyway, UUIDs, timestamps UTC, colunas de versão para alterações concorrentes, FKs e índices. Montantes `BIGINT` em cêntimos (ou NUMERIC exacto se necessário). Identificadores públicos opacos. PII separada e cifrada conforme classificação; documentos privados fora da DB. Todas as entidades mutáveis têm created_at, updated_at e actor quando pertinente. Soft delete não substitui política de retenção; ledger não aceita delete.

## Entidades por domínio
| Domínio | Tabelas |
|---|---|
| Identidade | users, user_profiles, roles, permissions, user_roles, role_permissions, organizations, organization_members, consent_records, user_sessions, authentication_events |
| Doação/pagamentos | donors, donations, recurring_donations, payment_intents, payment_transactions, payment_methods, payment_providers, payment_webhooks, payment_settlements, payment_refunds, payment_disputes, reconciliation_batches, reconciliation_items, donation_receipts, donation_allocations |
| Assistência | beneficiaries, beneficiary_households, household_members, assistance_requests, request_documents, social_assessments, vulnerability_scores, field_visits, case_assignments, case_decisions, case_appeals, assistance_deliveries, beneficiary_feedback |
| Financeiro | funds, fund_restrictions, bank_accounts, bank_statements, bank_statement_lines, chart_of_accounts, journal_entries, journal_entry_lines, budgets, budget_items, fund_reservations, expenses, expense_approvals, disbursements, suppliers, invoices, fiscal_periods, fund_balances |
| Campanhas/operações | campaigns, campaign_categories, campaign_updates, campaign_documents, campaign_reports, campaign_beneficiaries, volunteers, volunteer_assignments, partners, warehouses, inventory_items, inventory_movements, distribution_events, provinces, municipalities |
| Administração | audit_logs, security_events, fraud_alerts, risk_assessments, notifications, notification_preferences, complaints, whistleblower_reports, system_settings, idempotency_keys, outbox_events, data_access_logs, report_publications, configuration_versions |

Nem todas as tabelas são necessárias no P0. IdP é autoridade das credenciais; não duplicar senhas ou tokens persistentes sem necessidade. Geografia por catálogo versionado, sem assumir número fixo de províncias/municípios.

## Campos essenciais e restrições
| Tabela | Campos de domínio e invariantes |
|---|---|
| donations | id, donor_id nullable, fund_id, campaign_id nullable, amount_minor >0, currency AOA, anonymous_publicly, policy_version_id, status; sem alteração de montante após intenção |
| payment_intents | id, donation_id, provider_id, external_reference unique por prestador, expires_at, status, amount_minor, currency; intenção activa única por tentativa |
| payment_transactions | id, intent_id, provider_id, provider_transaction_id, amount_minor, currency, confirmed_at; UNIQUE(provider_id, provider_transaction_id); uma doação pode ter tentativas, só a contribuição elegível é contabilizada; pagamentos adicionais reais vão para revisão |
| payment_webhooks | provider_id, event_id, payload_hash, received_at, processing_state, retry_count; UNIQUE(provider_id,event_id) |
| payment_settlements | provider_id, external_id, payment_id, gross_minor, fees_minor, net_minor, settled_at, reconciliation_state; suportar lotes e linhas de liquidação agregada |
| payment_refunds | payment_id, amount_minor, status, reason, approved_by, external_reference, idempotency_key; limite acumulado transaccional |
| donation_receipts | donation_id, receipt_no unique, version, issued_at, status; original único, revisões referenciam original |
| donation_allocations | payment_id, fund_id, amount_minor, allocation_policy_version; soma igual ao líquido atribuído, correcções separadas |
| funds | id, type GENERAL/RESTRICTED/OPERATING/EMERGENCY, currency, status, purpose, restriction_version |
| fund_balances | fund_id, currency, reconciled_minor, spent_minor, reserved_minor, blocked_minor, version; projecção derivada do ledger e reservas, nunca editável por API genérica |
| journal_entries | id, source_type, source_id, operation, fiscal_period_id, status, posted_at, reversal_of nullable; UNIQUE(source_type,source_id,operation); POSTED imutável |
| journal_entry_lines | entry_id, account_id, fund_id nullable, currency, debit_minor, credit_minor; apenas um lado positivo; débitos=créditos verificado ao postar |
| fund_reservations | id, fund_id, expense_id ou case_id, amount_minor, status, expires_at; associação inequívoca e reserva consumida apenas uma vez |
| budgets / budget_items | fundo, campanha, período, valor aprovado, versão; consumo não supera autorização |
| expenses | id, requester_id, fund_id, supplier_id, amount_minor, budget_item_id, reservation_id, purpose, version, approval_hash, status |
| expense_approvals | expense_id, expense_version, approver_id, decision, approved_hash, role_snapshot, decided_at; UNIQUE(expense_id,expense_version,approver_id); segregação de funções |
| disbursements | expense_id, executor_id, bank_reference, amount_minor, status, idempotency_key; instrução única activa por versão; confirmação incerta impede nova instrução |
| beneficiaries | id, private_identity_ref, contact_ref, household_id, scope_id; acesso por caso/território, não publicar |
| assistance_requests | id, protocol_no unique, beneficiary_id, representative_id nullable, category, requested_amount_minor nullable, priority, status, assigned_team_id, version |
| social_assessments | case_id, assessor_id, criteria_version, component_scores, total_score, reason, created_at; total 0–100, validação por componente |
| case_decisions / case_appeals | case_id, actor, outcome, reason, version, date; revisor de recurso diferente do decisor original |
| campaigns | id, slug unique, purpose, target_minor, fund_id, territory_id, status, terms_version, budget_version, starts_at, ends_at, responsible_id |
| audit_logs | actor_id, action, resource_type, resource_id, timestamp, correlation_id, change_summary_redacted, outcome; append-only com armazenamento independente |
| idempotency_keys | actor_scope, operation, key, request_hash, response_ref, expires_at; UNIQUE(actor_scope,operation,key) |
| outbox_events | event_id unique, type, aggregate_id, version, payload_minimal, state, attempts, available_at |
| report_publications | report_type, period, version, cutoff_at, checksum, approver_id, published_at; UNIQUE(report_type,period,version) |

## Relações centrais
Doador 0..1 → N doações; doação 1 → N intenções; intenção 1 → N transacções verificadas; transacção 1 → N devoluções, alocações e liquidações; fundo 1 → N alocações, reservas, despesas e linhas contabilísticas; despesa 1 → N aprovações e tentativas controladas de desembolso; beneficiário 1 → N casos; caso 1 → N avaliações, decisões, recursos e entregas; campanha 1 → fundo e N casos por associação.

## Índices e consistência
Indexar `(status, created_at)`, `(fund_id, status)`, `(territory_id, status)`, `(beneficiary_id, created_at)`, `(donor_id, created_at)`, referências externas e chaves de eventos. Paginação keyset em grandes tabelas. Usar constraints CHECK/FK/UNIQUE e triggers ou procedure de posting para imutabilidade/equilíbrio do ledger. Regras que atravessam várias tabelas: transacção serializável ou row locks consistentes. Testar deadlocks, concorrência e overflow. Proibir hard delete de registos sujeitos a retenção; anonimizar dados pessoais separáveis quando autorizado. Auditar acessos e alterações a documentos.
