# Matriz de rastreabilidade ATENDE v1.0

A matriz liga a especificação oficial aos pontos de implementação, persistência e verificação. Os paths de produto usam a base `/api/v1`. Um endpoint listado como destino planeado permanece sujeito ao OpenAPI da fase. A ligação a um AC indica um caso pertinente no plano, com as condições de execução registadas na evidência da fase.

- **Parcial F1** identifica uma capacidade comprovável da fundação, com o requisito completo ainda pendente.
- **Planeado** indica trabalho a entregar na fase indicada e **NOT RUN** assinala um cenário oficial sem evidência de execução integral.
- [Código de fundação](../apps/api/src/main/java/ao/atende) · [Flyway V1](../apps/api/src/main/resources/db/migration/V1__identity_and_audit.sql) · [OpenAPI F1](openapi/foundation.yml) · [Testes de integração](../apps/api/src/test/java/ao/atende/FoundationIT.java) · [Fases](analise-e-fases.md)

## Requisitos funcionais

[Origem](../doc/02-REQUISITOS.md)

| ID | Fase e estado | Regra ou controlo | Módulo | Contrato | Persistência | Verificação |
|---|---|---|---|---|---|---|
| RF-001 | F2 · Planeado | RN-050, RN-066 | Website | UI pública | conteúdo versionado | F2 website e políticas |
| RF-002 | F2 · Planeado | RN-001, RN-003, RN-005, FIN-001 | Doações | POST /donations | donations, payment_methods | AC-001, AC-002 |
| RF-003 | F5 · Planeado | RN-058–RN-061 | Transparência | GET /public/transparency | report_publications, journal_entries, reconciliation_items | AC-041, AC-044 |
| RF-004 | F5 · Planeado | RN-060, RN-062 | Transparência/Assistência | GET /public/transparency | beneficiaries, assistance_deliveries, report_publications | F5 agregação e supressão |
| RF-005 | F2/F4 · Planeado | RN-049, RN-054 | Campanhas | GET /campaigns | campaigns | AC-029, AC-030 |
| RF-006 | F5 · Planeado | RN-058, RN-061, RN-065 | Relatórios | GET /public/reports | report_publications | AC-044 |
| RF-007 | F4 · Planeado | RN-031, RN-032, RN-036 | Assistência | POST /assistance-requests | assistance_requests, beneficiaries | AC-032, AC-035 |
| RF-008 | F2 · Planeado | RN-001, FIN-001 | Website | UI simulador | Sem persistência de cenário | F2 cálculo exacto e estimativa bruta |
| RF-009 | F7 · Planeado | RN-062, RN-074 | Website/Campanhas | UI URL pública | campaigns | F7 URL redigida |
| RF-010 | F5 · Planeado | RN-067, SEC-002 | Denúncias | POST /complaints | complaints, whistleblower_reports | F5 acesso confidencial |
| RF-011 | F7 · Planeado | RN-050, RN-074 | Parcerias | API pública a especificar | partners | F7 visibilidade aprovada |
| RF-012 | F2/F4 · Planeado | RN-006, RN-015, RN-053, RN-080 | Configuração/Identidade | GET /public/config | configuration_versions, consent_records | F2 termos vigentes |
| RF-013 | F2 · Planeado | RN-012, SEC-002 | Identidade/Doadores | Cadastro a especificar | users, donors, organizations | F2 cadastro individual e institucional |
| RF-014 | F2 · Planeado | RN-011, RN-012 | Doações | POST /donations | donations | AC-040 |
| RF-015 | F2 · Planeado | SEC-002 | Doações | GET /me/donations | donors, donations | F2 isolamento de titulares |
| RF-016 | F2 · Planeado | RN-014, SEC-002 | Recibos | GET /donations/{id}/receipt | donation_receipts | AC-007 e teste de acesso |
| RF-017 | F7 · Planeado | RN-006, RN-007, FIN-002 | Recorrência | POST /recurring-donations | recurring_donations, consent_records | AC-043 |
| RF-018 | F7 · Planeado | RN-068 | Recorrência | POST /recurring-donations/{id}/cancel | recurring_donations | AC-042 |
| RF-019 | F2/F3 · Planeado | RN-023, RN-057 | Doações/Fundos | GET /public/config, POST /donations | funds, fund_restrictions, donations | AC-016 |
| RF-020 | F2/F4 · Planeado | RN-049, RN-054, RN-057 | Campanhas/Doações | POST /donations | campaigns, donations | AC-029 |
| RF-021 | F7 · Planeado | RN-058–RN-062 | Transparência | GET /public/transparency | report_publications | F7 atribuição e agregação |
| RF-022 | F7 · Planeado | RN-072 | Notificações | Preferências e assinaturas a especificar | notification_preferences, notifications | F7 revogação de preferências |
| RF-023 | F2 · Planeado | RN-072, SEC-020 | Identidade | Perfil e consentimentos a especificar | user_profiles, consent_records | F2 versionamento e autorização |
| RF-024 | F5 · Planeado | RN-067, SEC-020 | Privacidade/Denúncias | POST /complaints e correcção a especificar | complaints, user_profiles | F5 titular e trilho de decisão |
| RF-025 | F4 · Planeado | RN-031, RN-036 | Assistência | POST /assistance-requests | assistance_requests | F4 protocolo único |
| RF-026 | F4 · Planeado | RN-031, RN-036, RN-042 | Assistência | POST /assistance-requests | beneficiaries, assistance_requests | F4 legitimidade do representante |
| RF-027 | F4 · Planeado | RN-036, RN-041, SEC-011 | Assistência/Documentos | POST /assistance-requests/{id}/documents | request_documents, armazenamento privado | AC-038, AC-039, AC-056 |
| RF-028 | F4 · Planeado | SEC-002, SEC-012 | Assistência | GET /assistance-requests/{id} | assistance_requests, case_assignments | AC-035, AC-036, AC-056 |
| RF-029 | F4 · Planeado | RN-036, RN-037, RN-072 | Assistência | Pedido de complemento a especificar | assistance_requests, notifications | AC-032 |
| RF-030 | F4 · Planeado | RN-039, RN-072 | Assistência | POST /admin/cases/{id}/decisions | case_decisions, notifications | AC-031 |
| RF-031 | F4 · Planeado | RN-032, RN-040 | Assistência | POST /assistance-requests/{id}/appeals | case_appeals, case_decisions | AC-034 |
| RF-032 | F4 · Planeado | RN-039, RN-043, RN-045 | Entregas | Confirmação de recepção a especificar | assistance_deliveries, beneficiary_feedback | F4 vínculo com o caso |
| RF-033 | F7 · Planeado | RN-036, RN-080 | Avaliação social | Actualização a especificar | social_assessments, beneficiary_households | F7 histórico de condições |
| RF-034 | F4 · Planeado | RN-031, RN-037, SEC-002 | Assistência | POST /assistance-requests | assistance_requests, audit_logs | F4 operador identificado |
| RF-035 | F2 · Planeado | RN-009, RN-010, FIN-004, SEC-008 | Pagamentos | POST /webhooks/payments/{provider} | payment_transactions, payment_webhooks | AC-005–AC-010 |
| RF-036 | F3 · Planeado | RN-025, FIN-005 | Reconciliação | POST /admin/reconciliation/imports | bank_statement_lines, reconciliation_items | AC-012, AC-013 |
| RF-037 | F2/F3 · Planeado | RN-004, RN-010, FIN-003 | Pagamentos/Financeiro | Intenções, webhooks e comandos idempotentes | idempotency_keys, payment_webhooks, journal_entries | AC-003, AC-004, AC-007, AC-012 |
| RF-038 | F3 · Planeado | RN-023, RN-057, RN-079, FIN-006 | Fundos | Fundos e reservas a especificar | funds, fund_restrictions, donation_allocations | AC-014, AC-016, AC-051 |
| RF-039 | F3 · Planeado | RN-017, RN-022, RN-047 | Orçamentos | Orçamentos a especificar | budgets, budget_items | AC-015 |
| RF-040 | F3 · Planeado | RN-024, RN-030, RN-063 | Contabilidade | GET /admin/ledger/entries | journal_entries, chart_of_accounts | AC-011, AC-025 |
| RF-041 | F3 · Planeado | RN-026, RN-027, RN-075, FIN-009 | Despesas | POST /admin/expenses/{id}/approve | expense_approvals, expenses | AC-017–AC-020, AC-054 |
| RF-042 | F3/F5 · Planeado | RN-029, RN-030, FIN-007 | Contabilidade/Relatórios | GET /admin/ledger/entries e balancete a especificar | journal_entries, journal_entry_lines, fiscal_periods | AC-024, AC-025 e teste de fecho |
| RF-043 | F3 · Planeado | RN-024, FIN-005, FIN-007 | Contabilidade | GET /admin/ledger/entries | payment_settlements, journal_entry_lines | AC-011 |
| RF-044 | F3 · Planeado | RN-069, RN-078, FIN-010 | Devoluções | POST /admin/refunds, POST /admin/refunds/{id}/approve | payment_refunds, payment_disputes | AC-026, AC-027 |
| RF-045 | F3 · Planeado | RN-017, RN-018, RN-021, RN-030 | Contabilidade | Obrigações a especificar | invoices, journal_entries, expenses | F3 reconhecimento e baixa |
| RF-046 | F3 · Planeado | RN-017, RN-022, RN-078, FIN-006, FIN-008 | Fundos/Despesas | POST /admin/expenses/{id}/submit, POST /admin/expenses/{id}/disbursements | fund_reservations, budget_items, disbursements | AC-014–AC-016, AC-021–AC-023, AC-027, AC-053, AC-055 |
| RF-047 | F3 · Planeado | RN-019, RN-020, RN-029, FIN-007 | Contabilidade | Compensação a especificar | journal_entries, fiscal_periods | AC-024, AC-025, AC-037 |
| RF-048 | F7 · Planeado | RN-062, SEC-019 | Relatórios | Exportações a especificar | report_publications, data_access_logs | AC-046 e teste do escopo de exportação |
| RF-049 | F4 · Planeado | RN-046–RN-056, RN-074 | Campanhas | Comandos /admin/campaigns | campaigns, campaign_documents, campaign_reports | AC-029, AC-030 |
| RF-050 | F3/F4 · Planeado | RN-052, RN-053, RN-057, RN-070 | Fundos/Campanhas | Comandos de política a especificar | fund_restrictions, campaigns, configuration_versions | AC-016 e teste de excedente |
| RF-051 | F1/F4/F5 · Parcial F1 | SEC-001–SEC-003, SEC-024 | Identidade | GET /admin/audit-logs; gestão de perfis a especificar | users, roles, user_roles, territories | FoundationIT#requiresMfaAndGlobalGrantAndRevokesAccessWithExistingToken; AC-035, AC-036, AC-045, AC-052 |
| RF-052 | F1/F2–F5 · Parcial F1 | RN-039, RN-070, SEC-010, SEC-013 | Auditoria | GET /admin/audit-logs | audit_logs; data_access_logs planeada | FoundationIT#enforcesImmutableAuditAndLeastPrivilegeInPostgres; AC-046, AC-056 |
| RF-053 | F5 · Planeado | RN-028, RN-071, SEC-023 | Risco | API de revisão a especificar | fraud_alerts, risk_assessments | AC-054 e revisão humana |
| RF-054 | F3/F4 · Planeado | RN-018, RN-045, RN-075, FIN-009, SEC-022 | Fornecedores | Validação a especificar | suppliers, invoices | AC-020 e teste de fornecedor verificado |
| RF-055 | F7 · Planeado | SEC-002, SEC-019 | Voluntariado | API a especificar | volunteers, volunteer_assignments | F7 consentimento e acesso limitado |
| RF-056 | F7 · Planeado | RN-050, RN-064, SEC-022 | Parcerias | API a especificar | partners | F7 revisão de conflitos e visibilidade |
| RF-057 | F7 · Planeado | RN-045, SEC-010 | Inventário | API a especificar | inventory_items, inventory_movements, warehouses | F7 consistência de movimentos |
| RF-058 | F4/F7 · Planeado | RN-039, RN-043, RN-045 | Entregas/Logística | POST /admin/cases/{id}/deliveries | assistance_deliveries; distribution_events em F7 | F4 evidência de entrega; F7 distribuição |
| RF-059 | F5 · Planeado | RN-072 | Notificações | Preferências a especificar; outbox interna | notifications, notification_preferences, outbox_events | F5 PII, separação e opt-in |
| RF-060 | F3/F5 · Planeado | RN-070, RN-076, SEC-003 | Configuração | POST /admin/configurations/{id}/approve | configuration_versions | F3 versão e revisão independente |
| RF-061 | F3 · Planeado | RN-025, RN-077, FIN-005, FIN-008 | Reconciliação | POST /admin/reconciliation/items/{id}/resolve | reconciliation_batches, reconciliation_items | AC-013, AC-021, AC-028 |
| RF-062 | F2/F5 · Planeado | RN-076, SEC-018 | Pagamentos/Incidentes | Comando de suspensão a especificar | configuration_versions, audit_logs | AC-050 e teste de suspensão de novas intenções |
| RF-063 | F5 · Planeado | SEC-019, SEC-020 | Privacidade | API de histórico de pedidos a especificar | data_access_logs, data requests a modelar | AC-046 e teste de retenção |
| RF-064 | F7 · Planeado | RN-060, RN-062, SEC-002 | Relatórios | API operacional a especificar | report_publications, case_assignments | F7 acesso territorial |

## Regras de negócio

[Origem](../doc/03-REGRAS-NEGOCIO.md)

| ID | Requisitos ligados | Módulo responsável | Verificação prevista | Estado |
|---|---|---|---|---|
| RN-001 | RF-002, RF-008 | Doações, Website | AC-001 | Planeado em F2 |
| RN-002 | RF-002 | Doações | Cenário dedicado nas RF RF-002 | Planeado em F2 |
| RN-003 | RF-002, RF-035 | Doações, Pagamentos | Cenário dedicado nas RF RF-002, RF-035 | Planeado em F2 |
| RN-004 | RF-037 | Pagamentos/Financeiro | Cenário dedicado nas RF RF-037 | Planeado em F2/F3 |
| RN-005 | RF-002 | Doações | Cenário dedicado nas RF RF-002 | Planeado em F2 |
| RN-006 | RF-017 | Recorrência | AC-043 | Planeado em F7 |
| RN-007 | RF-017 | Recorrência | Cenário dedicado nas RF RF-017 | Planeado em F7 |
| RN-008 | RF-001, RF-002 | Website, Doações | Cenário dedicado nas RF RF-001, RF-002 | Planeado em F2 |
| RN-009 | RF-035 | Pagamentos | Cenário dedicado nas RF RF-035 | Planeado em F2 |
| RN-010 | RF-035, RF-037 | Pagamentos, Pagamentos/Financeiro | Cenário dedicado nas RF RF-035, RF-037 | Planeado em F2/F3 |
| RN-011 | RF-014 | Doações | AC-040 | Planeado em F2 |
| RN-012 | RF-014, RF-013 | Doações, Identidade/Doadores | Cenário dedicado nas RF RF-014, RF-013 | Planeado em F2 |
| RN-013 | RF-002, RF-035 | Doações, Pagamentos | Cenário dedicado nas RF RF-002, RF-035 | Planeado em F2 |
| RN-014 | RF-016 | Recibos | Cenário dedicado nas RF RF-016 | Planeado em F2 |
| RN-015 | RF-012, RF-002 | Configuração/Identidade, Doações | Cenário dedicado nas RF RF-012, RF-002 | Planeado em F2/F4 |
| RN-016 | RF-036 | Reconciliação | Cenário dedicado nas RF RF-036 | Planeado em F3 |
| RN-017 | RF-041, RF-046 | Despesas, Fundos/Despesas | Cenário dedicado nas RF RF-041, RF-046 | Planeado em F3 |
| RN-018 | RF-045, RF-054 | Contabilidade, Fornecedores | Cenário dedicado nas RF RF-045, RF-054 | Planeado em F3/F4 |
| RN-019 | RF-047 | Contabilidade | AC-024, AC-037 | Planeado em F3 |
| RN-020 | RF-047 | Contabilidade | Cenário dedicado nas RF RF-047 | Planeado em F3 |
| RN-021 | RF-045, RF-046 | Contabilidade, Fundos/Despesas | Cenário dedicado nas RF RF-045, RF-046 | Planeado em F3 |
| RN-022 | RF-039, RF-046 | Orçamentos, Fundos/Despesas | AC-015, AC-053 | Planeado em F3 |
| RN-023 | RF-019, RF-038, RF-050 | Doações/Fundos, Fundos, Fundos/Campanhas | AC-016 | Planeado em F2/F3/F4 |
| RN-024 | RF-040, RF-043 | Contabilidade | Cenário dedicado nas RF RF-040, RF-043 | Planeado em F3 |
| RN-025 | RF-036, RF-061 | Reconciliação | Cenário dedicado nas RF RF-036, RF-061 | Planeado em F3 |
| RN-026 | RF-041 | Despesas | AC-017, AC-018, AC-019 | Planeado em F3 |
| RN-027 | RF-041, RF-060 | Despesas, Configuração | Cenário dedicado nas RF RF-041, RF-060 | Planeado em F3/F5 |
| RN-028 | RF-053 | Risco | Cenário dedicado nas RF RF-053 | Planeado em F5 |
| RN-029 | RF-042, RF-047 | Contabilidade/Relatórios, Contabilidade | Cenário dedicado nas RF RF-042, RF-047 | Planeado em F3/F5 |
| RN-030 | RF-042 | Contabilidade/Relatórios | AC-025 | Planeado em F3/F5 |
| RN-031 | RF-007, RF-025, RF-026 | Assistência | Cenário dedicado nas RF RF-007, RF-025, RF-026 | Planeado em F4 |
| RN-032 | RF-007, RF-031 | Assistência | Cenário dedicado nas RF RF-007, RF-031 | Planeado em F4 |
| RN-033 | RF-007, RF-030 | Assistência | Cenário dedicado nas RF RF-007, RF-030 | Planeado em F4 |
| RN-034 | RF-030 | Assistência | Cenário dedicado nas RF RF-030 | Planeado em F4 |
| RN-035 | RF-025 | Assistência | Cenário dedicado nas RF RF-025 | Planeado em F4 |
| RN-036 | RF-007, RF-026, RF-027, RF-029 | Assistência, Assistência/Documentos | Cenário dedicado nas RF RF-007, RF-026, RF-027, RF-029 | Planeado em F4 |
| RN-037 | RF-029, RF-034 | Assistência | AC-032 | Planeado em F4 |
| RN-038 | RF-025, RF-029 | Assistência | AC-033 | Planeado em F4 |
| RN-039 | RF-030, RF-052, RF-058 | Assistência, Auditoria, Entregas/Logística | AC-031 | Planeado em F4/F1/F2–F5/F7 |
| RN-040 | RF-031 | Assistência | AC-034 | Planeado em F4 |
| RN-041 | RF-027, RF-028 | Assistência/Documentos, Assistência | Cenário dedicado nas RF RF-027, RF-028 | Planeado em F4 |
| RN-042 | RF-026, RF-027 | Assistência, Assistência/Documentos | Cenário dedicado nas RF RF-026, RF-027 | Planeado em F4 |
| RN-043 | RF-032, RF-058 | Entregas, Entregas/Logística | Cenário dedicado nas RF RF-032, RF-058 | Planeado em F4/F7 |
| RN-044 | RF-046, RF-058 | Fundos/Despesas, Entregas/Logística | Cenário dedicado nas RF RF-046, RF-058 | Planeado em F3/F4/F7 |
| RN-045 | RF-032, RF-054, RF-058 | Entregas, Fornecedores, Entregas/Logística | Cenário dedicado nas RF RF-032, RF-054, RF-058 | Planeado em F4/F3/F7 |
| RN-046 | RF-049 | Campanhas | Cenário dedicado nas RF RF-049 | Planeado em F4 |
| RN-047 | RF-039, RF-049 | Orçamentos, Campanhas | Cenário dedicado nas RF RF-039, RF-049 | Planeado em F3/F4 |
| RN-048 | RF-049 | Campanhas | Cenário dedicado nas RF RF-049 | Planeado em F4 |
| RN-049 | RF-005, RF-049 | Campanhas | AC-030 | Planeado em F2/F4 |
| RN-050 | RF-001, RF-049 | Website, Campanhas | Cenário dedicado nas RF RF-001, RF-049 | Planeado em F2/F4 |
| RN-051 | RF-049 | Campanhas | Cenário dedicado nas RF RF-049 | Planeado em F4 |
| RN-052 | RF-049, RF-050 | Campanhas, Fundos/Campanhas | Cenário dedicado nas RF RF-049, RF-050 | Planeado em F4/F3 |
| RN-053 | RF-012, RF-050 | Configuração/Identidade, Fundos/Campanhas | Cenário dedicado nas RF RF-012, RF-050 | Planeado em F2/F4/F3 |
| RN-054 | RF-005, RF-020 | Campanhas, Campanhas/Doações | AC-029 | Planeado em F2/F4 |
| RN-055 | RF-006, RF-049 | Relatórios, Campanhas | Cenário dedicado nas RF RF-006, RF-049 | Planeado em F5/F4 |
| RN-056 | RF-049 | Campanhas | Cenário dedicado nas RF RF-049 | Planeado em F4 |
| RN-057 | RF-019, RF-038, RF-050 | Doações/Fundos, Fundos, Fundos/Campanhas | Cenário dedicado nas RF RF-019, RF-038, RF-050 | Planeado em F2/F3/F4 |
| RN-058 | RF-003, RF-006, RF-021 | Transparência, Relatórios | Cenário dedicado nas RF RF-003, RF-006, RF-021 | Planeado em F5/F7 |
| RN-059 | RF-003, RF-042 | Transparência, Contabilidade/Relatórios | Cenário dedicado nas RF RF-003, RF-042 | Planeado em F5/F3 |
| RN-060 | RF-003, RF-004, RF-021, RF-064 | Transparência, Transparência/Assistência, Relatórios | Cenário dedicado nas RF RF-003, RF-004, RF-021, RF-064 | Planeado em F5/F7 |
| RN-061 | RF-006 | Relatórios | AC-044 | Planeado em F5 |
| RN-062 | RF-004, RF-048, RF-064 | Transparência/Assistência, Relatórios | Cenário dedicado nas RF RF-004, RF-048, RF-064 | Planeado em F5/F7 |
| RN-063 | RF-040, RF-006 | Contabilidade, Relatórios | Cenário dedicado nas RF RF-040, RF-006 | Planeado em F3/F5 |
| RN-064 | RF-041, RF-056 | Despesas, Parcerias | Cenário dedicado nas RF RF-041, RF-056 | Planeado em F3/F7 |
| RN-065 | RF-006 | Relatórios | Cenário dedicado nas RF RF-006 | Planeado em F5 |
| RN-066 | RF-001, RF-003 | Website, Transparência | AC-041 | Planeado em F2/F5 |
| RN-067 | RF-010, RF-024 | Denúncias, Privacidade/Denúncias | Cenário dedicado nas RF RF-010, RF-024 | Planeado em F5 |
| RN-068 | RF-018 | Recorrência | AC-042 | Planeado em F7 |
| RN-069 | RF-044 | Devoluções | AC-026 | Planeado em F3 |
| RN-070 | RF-050, RF-060 | Fundos/Campanhas, Configuração | Cenário dedicado nas RF RF-050, RF-060 | Planeado em F3/F4/F5 |
| RN-071 | RF-041, RF-053 | Despesas, Risco | AC-054 | Planeado em F3/F5 |
| RN-072 | RF-022, RF-030, RF-059 | Notificações, Assistência | Cenário dedicado nas RF RF-022, RF-030, RF-059 | Planeado em F7/F4/F5 |
| RN-073 | RF-030, RF-046 | Assistência, Fundos/Despesas | Cenário dedicado nas RF RF-030, RF-046 | Planeado em F4/F3 |
| RN-074 | RF-049 | Campanhas | Cenário dedicado nas RF RF-049 | Planeado em F4 |
| RN-075 | RF-041, RF-054 | Despesas, Fornecedores | AC-020 | Planeado em F3/F4 |
| RN-076 | RF-060, RF-062 | Configuração, Pagamentos/Incidentes | Cenário dedicado nas RF RF-060, RF-062 | Planeado em F3/F5/F2 |
| RN-077 | RF-035, RF-061 | Pagamentos, Reconciliação | AC-028 | Planeado em F2/F3 |
| RN-078 | RF-044, RF-046 | Devoluções, Fundos/Despesas | AC-027 | Planeado em F3 |
| RN-079 | RF-038 | Fundos | Cenário dedicado nas RF RF-038 | Planeado em F3 |
| RN-080 | RF-033, RF-030 | Avaliação social, Assistência | Cenário dedicado nas RF RF-033, RF-030 | Planeado em F7/F4 |

## Invariantes financeiros

[Origem](../doc/04-FINANCEIRO-PAGAMENTOS.md)

| ID | Requisitos ligados | Módulo responsável | Verificação prevista | Estado |
|---|---|---|---|---|
| FIN-001 | RF-002, RF-008, RF-035 | Doações, Website, Pagamentos | AC-001, AC-002 | Planeado em F2 |
| FIN-002 | RF-002, RF-017, RF-035 | Doações, Recorrência, Pagamentos | Cenário dedicado nas RF RF-002, RF-017, RF-035 | Planeado em F2/F7 |
| FIN-003 | RF-037 | Pagamentos/Financeiro | AC-003, AC-004, AC-007 | Planeado em F2/F3 |
| FIN-004 | RF-035 | Pagamentos | AC-005, AC-008, AC-009 | Planeado em F2 |
| FIN-005 | RF-036, RF-043, RF-061 | Reconciliação, Contabilidade | AC-010 | Planeado em F3 |
| FIN-006 | RF-038, RF-046 | Fundos, Fundos/Despesas | AC-014, AC-022, AC-051, AC-055 | Planeado em F3 |
| FIN-007 | RF-042, RF-043, RF-047 | Contabilidade/Relatórios, Contabilidade | AC-011 | Planeado em F3/F5 |
| FIN-008 | RF-046, RF-061 | Fundos/Despesas, Reconciliação | AC-021, AC-023 | Planeado em F3 |
| FIN-009 | RF-041, RF-054 | Despesas, Fornecedores | Cenário dedicado nas RF RF-041, RF-054 | Planeado em F3/F4 |
| FIN-010 | RF-044 | Devoluções | Cenário dedicado nas RF RF-044 | Planeado em F3 |

## Controlos de segurança

[Origem](../doc/09-SEGURANCA-CONFORMIDADE.md)

| ID | Requisitos ligados | Módulo responsável | Verificação prevista | Estado |
|---|---|---|---|---|
| SEC-001 | RF-051 | Identidade | FoundationIT; Playwright keycloak.spec.ts testa senha, TOTP e destinatário; AC-045 | Parcial F1; recuperação institucional pendente |
| SEC-002 | RF-015, RF-028, RF-051 | Identidade/Autorização por recurso | FoundationIT testa recusa, função global, território e revogação; AC-035, AC-036 | Parcial F1; autorização de casos em F4 |
| SEC-003 | RF-041, RF-051, RF-060 | Despesas, Identidade, Configuração | Cenário dedicado nas RF RF-041, RF-051, RF-060 | Planeado em F3/F1/F4/F5 |
| SEC-004 | RF-027, RF-052 | Infraestrutura/Protecção de dados | Verificar TLS, encriptação, IAM e procedimentos de rotação | Planeado F4/F6 |
| SEC-005 | RF-015, RF-051 | Doações, Identidade | Cenário dedicado nas RF RF-015, RF-051 | F1 bearer sem cookies no API; sessão web pendente |
| SEC-006 | RF-001, RF-027, RF-035 | Website, Assistência/Documentos, Pagamentos | Cenário dedicado nas RF RF-001, RF-027, RF-035 | F1 SQL parametrizado e cabeçalhos básicos; restantes vectores a cobrir nos módulos |
| SEC-007 | RF-002, RF-010, RF-051 | Doações, Denúncias, Identidade | Cenário dedicado nas RF RF-002, RF-010, RF-051 | F1 defesa de brute force no realm; rate limiting por rota pendente |
| SEC-008 | RF-035, RF-037 | Pagamentos | AC-005–AC-009 e AC-028 com contratos autenticados do prestador | Planeado F2 |
| SEC-009 | RF-051, RF-062 | Identidade, Pagamentos/Incidentes | Cenário dedicado nas RF RF-051, RF-062 | F1 segredo externo ao Git; secret manager em F6 |
| SEC-010 | RF-052 | Auditoria/Observabilidade | FoundationIT verifica trilho, permissões e bloqueio de UPDATE, DELETE e TRUNCATE | Parcial F1; exportação e detecção externa pendentes |
| SEC-011 | RF-027 | Assistência/Documentos | AC-038, AC-039 | Planeado em F4 |
| SEC-012 | RF-027, RF-028 | Assistência/Documentos, Assistência | AC-056 | Planeado em F4 |
| SEC-013 | RF-027, RF-052, RF-059 | Assistência/Documentos, Auditoria, Notificações | Cenário dedicado nas RF RF-027, RF-052, RF-059 | F1 auditoria sem tokens nem dados clínicos; restante cobertura acompanha novos módulos |
| SEC-014 | RF-036, RF-042 | Infraestrutura/Operação | AC-047; testar encriptação, PITR e restauro com revisão de acessos | Planeado F6 |
| SEC-015 | RF-051, RF-052 | CI/Segurança | Workflow F1, auditoria das dependências, SAST e SBOM; análise de imagens em F6 | Parcial F1; resultados em evidências |
| SEC-016 | RF-051, RF-063 | Segurança | Avaliação pré-produção e evidência independente de correcção | Planeado F6 |
| SEC-017 | RF-062 | Infraestrutura | Guard de perfis e AC-050 quando existir modo sandbox | Parcial F1; F2/F6 |
| SEC-018 | RF-053, RF-062 | Risco, Pagamentos/Incidentes | Cenário dedicado nas RF RF-053, RF-062 | Planeado em F5/F2 |
| SEC-019 | RF-048, RF-063 | Relatórios, Privacidade | AC-046 | Planeado em F7/F5 |
| SEC-020 | RF-023, RF-024, RF-063 | Identidade, Privacidade/Denúncias, Privacidade | Cenário dedicado nas RF RF-023, RF-024, RF-063 | Planeado em F2/F5 |
| SEC-021 | RF-051, RF-062 | Infraestrutura/Identidade | FoundationIT verifica separação de roles PostgreSQL; validar IAM e rotação em ambiente aprovado | Parcial F1; F6 |
| SEC-022 | RF-041, RF-054 | Despesas, Fornecedores | Cenário dedicado nas RF RF-041, RF-054 | Planeado em F3/F4 |
| SEC-023 | RF-053 | Risco | Cenário dedicado nas RF RF-053 | Planeado em F5 |
| SEC-024 | RF-051 | Identidade/Operação | FoundationIT testa revogação de acesso com token previamente emitido; AC-052 completo em F6 | Parcial F1; gestão de sessões pendente |
| SEC-025 | RF-004, RF-006, RF-064 | Transparência/Assistência, Relatórios | Cenário dedicado nas RF RF-004, RF-006, RF-064 | Planeado em F5/F7 |

## Requisitos não funcionais

[Origem](../doc/05-ARQUITECTURA.md)

| ID | Requisitos ligados | Módulo responsável | Verificação prevista | Estado |
|---|---|---|---|---|
| RNF-001 | RF-062, RF-064 | Infraestrutura/Operação | F6 validar disponibilidade por serviço e dependência; F7 medir em escala | Planeado F6/F7 |
| RNF-002 | RF-035, RF-064 | Infraestrutura/Dados | Dataset de 100 mil contas e 1 milhão de pagamentos sintéticos | Planeado F6 |
| RNF-003 | RF-064 | Infraestrutura/Dados | Ensaio representativo com até 5 milhões de contas | Planeado F7 |
| RNF-004 | RF-015, RF-035, RF-064 | API/Infraestrutura | AC-048 e P95 a 50 pedidos/s sustentados | Planeado F6 |
| RNF-005 | RF-001, RF-008 | Website/QA | LCP P75 no perfil móvel e rede definidos | Planeado F5/F6 |
| RNF-006 | RF-036, RF-062 | Operação/Restauro | AC-047; medir RTO em restauro de PostgreSQL | Planeado F6 |
| RNF-007 | RF-036, RF-062 | Operação/Restauro | AC-047; medir RPO e reconciliar eventos após recuperação | Planeado F6 |
| RNF-008 | RF-001, RF-007, RF-008 | Website/Assistência | Playwright foundation.spec.ts a 320 px e desktop; AC-049 nos fluxos | Parcial F1; F2/F4/F5 |
| RNF-009 | RF-001, RF-007, RF-008 | Website/QA | AC-049; verificar WCAG 2.2 AA automática e manualmente | Planeado F5/F6 |
| RNF-010 | RF-001, RF-052 | Website/API/Persistência | Playwright verifica lang pt-AO; Flyway V1 usa timestamptz; fusos a testar com UI temporal | Parcial F1; F2/F4/F5 |
| RNF-011 | RF-035, RF-046 | Pagamentos/Contabilidade | AC-001, AC-002, AC-014, AC-025, AC-051, AC-055 | Planeado F2/F3 |
| RNF-012 | RF-052, RF-062 | Plataforma/Observabilidade | FoundationIT verifica sondas e correlação; medir métricas e tracing | Parcial F1; F5 |
| RNF-013 | RF-060, RF-062 | Plataforma/Configuração | Guard de perfis; Compose local; AC-050 após integração de sandbox | Parcial F1; F2/F6 |
| RNF-014 | RF-036, RF-052 | Plataforma/Persistência | Flyway V1 aplicado em FoundationIT; AC-047 em F6 | Parcial F1; F6 |
| RNF-015 | RF-035, RF-041, RF-046, RF-051 | Financeiro/Identidade/QA | FoundationIT cobre autorização da auditoria; AC de operações financeiras | Parcial F1; F2/F3/F6 |
| RNF-016 | RF-024, RF-063 | Privacidade/Operação | Medição de expiração e restauro seguro após definição de D-06 | Planeado F5/F6 |

## Homologação

[Cenários oficiais](../doc/10-TESTES-HOMOLOGACAO.md)

| ID | Cenário | Referências oficiais | Fase segundo o roteiro e a decomposição técnica | Estado |
|---|---|---|---|---|
| AC-001 | Criar donativo de 100 Kz | RN-001, FIN-001 | F2 | NOT RUN |
| AC-002 | Montante inválido/negativo/overflow | FIN-001 | F2 | NOT RUN |
| AC-003 | Repetir pedido com chave e corpo iguais | FIN-003 | F2 | NOT RUN |
| AC-004 | Mesma chave com corpo diferente | FIN-003 | F2 | NOT RUN |
| AC-005 | Callback navegador diz sucesso sem confirmação | FIN-004 | F2 | NOT RUN |
| AC-006 | Webhook inválido | SEC-008 | F2 | NOT RUN |
| AC-007 | Webhook válido duplicado 100 vezes | FIN-003 | F2 | NOT RUN |
| AC-008 | Webhook com valor/moeda divergente | FIN-004 | F2 | NOT RUN |
| AC-009 | Eventos fora de ordem | FIN-004 | F2 | NOT RUN |
| AC-010 | Pagamento confirmado não liquidado | FIN-005 | F2 | NOT RUN |
| AC-011 | Doação 100, taxa 2, liquidação 98 | FIN-007 | F2 | NOT RUN |
| AC-012 | Extracto duplicado | RF-036 | F3 | NOT RUN |
| AC-013 | Reconciliação ambígua | RF-061 | F3 | NOT RUN |
| AC-014 | Duas reservas concorrentes de 80 com saldo 100 | FIN-006 | F3 | NOT RUN |
| AC-015 | Despesa acima do orçamento apesar de saldo | RN-022 | F3 | NOT RUN |
| AC-016 | Solicitação em fundo restrito incompatível | RN-023 | F3 | NOT RUN |
| AC-017 | Solicitante tenta aprovar a própria despesa | RN-026 | F3 | NOT RUN |
| AC-018 | Mesmo aprovador tenta aprovar duas vezes | RN-026 | F3 | NOT RUN |
| AC-019 | Aprovador tenta executar desembolso | RN-026 | F3 | NOT RUN |
| AC-020 | Alteração do IBAN após aprovação | RN-075 | F3 | NOT RUN |
| AC-021 | Timeout do prestador de desembolso | FIN-008 | F3 | NOT RUN |
| AC-022 | Pagamento efectivado consome reserva | FIN-006 | F3 | NOT RUN |
| AC-023 | Reserva de pagamento incerto expira | FIN-008 | F3 | NOT RUN |
| AC-024 | Editar/apagar ledger POSTED | RN-019/020 | F3 | NOT RUN |
| AC-025 | Lançamento desequilibrado | RN-030 | F3 | NOT RUN |
| AC-026 | Devoluções concorrentes acima do recebido | RN-069 | F3 | NOT RUN |
| AC-027 | Estorno após gasto do fundo | RN-078 | F3 | NOT RUN |
| AC-028 | Pagamento tardio de referência expirada | RN-077 | F2 | NOT RUN |
| AC-029 | Doar a campanha suspensa | RN-054 | F4 | NOT RUN |
| AC-030 | Gestor aprova própria campanha | RN-049 | F4 | NOT RUN |
| AC-031 | Rejeitar pedido sem motivo | RN-039 | F4 | NOT RUN |
| AC-032 | Pedido sem documentos | RN-037 | F4 | NOT RUN |
| AC-033 | Caso urgente | RN-038 | F4 | NOT RUN |
| AC-034 | Recurso atribuído ao decisor original | RN-040 | F4 | NOT RUN |
| AC-035 | Utilizador tenta ler caso alheio por UUID | SEC-002 | F4 | NOT RUN |
| AC-036 | Coordenador acede a outra província sem atribuição | SEC-002 | F4 | NOT RUN |
| AC-037 | Admin genérico tenta editar saldo | RN-019 | F3 | NOT RUN |
| AC-038 | Upload com ficheiro malicioso ou MIME falso | SEC-011 | F4 | NOT RUN |
| AC-039 | URL privada de documento expirada | SEC-011 | F4 | NOT RUN |
| AC-040 | Doador anónimo consulta relatório público | RN-011 | F5 | NOT RUN |
| AC-041 | Relatório tenta publicar métrica fictícia em prod | RN-066 | F5 | NOT RUN |
| AC-042 | Cancelar mandato recorrente | RN-068 | F7 | NOT RUN |
| AC-043 | Tentativa de recorrência sem consentimento | RN-006 | F7 | NOT RUN |
| AC-044 | Correcção de relatório publicado | RN-061 | F5 | NOT RUN |
| AC-045 | Login admin sem MFA | SEC-001 | F6; base em F1 | NOT RUN |
| AC-046 | Exportação de dados sem permissão | SEC-019 | F5 | NOT RUN |
| AC-047 | Teste de restauro DB + reconciliação | RNF-006/007 | F6 | NOT RUN |
| AC-048 | Carga de 50 req/s e dataset representativo | RNF-004 | F6 | NOT RUN |
| AC-049 | Navegação móvel/teclado/leitor de ecrã | RNF-008/009 | F6; base em F1 | NOT RUN |
| AC-050 | Modo sandbox em produção | SEC-017 | F6; base em F1 | NOT RUN |
| AC-051 | Arredondamento de alocação 85/10/5 em valor ímpar | FIN-006 | F3 | NOT RUN |
| AC-052 | Conta administrativa revogada | SEC-024 | F6; base em F1 | NOT RUN |
| AC-053 | Cancelar despesa sem pagamento pendente | RN-022 | F3 | NOT RUN |
| AC-054 | Despesa dividida para escapar à matriz | RN-071 | F3 | NOT RUN |
| AC-055 | Fila indisponível após commit financeiro | FIN-006 | F3 | NOT RUN |
| AC-056 | Tentativa de ler dados clínicos sem atribuição | SEC-012 | F4 | NOT RUN |

Os testes de fundação verificam partes dos riscos cobertos por AC-045, AC-049, AC-050 e AC-052. Os critérios oficiais continuam a exigir os fluxos completos e o ambiente correspondente. A dependência de AC-007, AC-010 e AC-011 do registo contabilístico consta da [análise](analise-e-fases.md#conflitos-a-resolver).

### Gates

| Gate | Evidência exigida | Estado |
|---|---|---|
| G0 | Aprovação formal de âmbito e arquitectura | Pendente |
| G1 | Entidade, políticas e conta institucional aprovadas | Pendente |
| G2 | Contrato e viabilidade bancária; reconciliação demonstrada | Pendente |
| G3 | Casos P0 e cobertura financeira e de autorização | Pendente |
| G4 | Auditoria financeira, avaliação de segurança, incidentes e restauro | Pendente |
| G5 | Piloto real autorizado com reconciliação integral | Pendente |
| G6 | Homologação assinada pelos responsáveis | Pendente |
