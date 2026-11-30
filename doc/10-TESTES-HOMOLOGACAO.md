# 10 — Plano de QA, UAT e homologação

Implementar testes unitários (domínio), integração real com PostgreSQL via Testcontainers, contract tests dos adaptadores, E2E Playwright, carga, segurança, acessibilidade e restauro. Mocks só em dev/test. Cada caso deve guardar evidência de execução, commit e ambiente; nenhum caso abaixo foi executado nesta fase de especificação.

| ID | Cenário | Resultado esperado | Referências |
|---|---|---|---|
| AC-001 | Criar donativo de 100 Kz | 10000 unidades mínimas, estado CREATED | RN-001, FIN-001 |
| AC-002 | Montante inválido/negativo/overflow | 422, sem transacção criada | FIN-001 |
| AC-003 | Repetir pedido com chave e corpo iguais | Mesmo resultado, sem duplicação | FIN-003 |
| AC-004 | Mesma chave com corpo diferente | 409, sem efeito adicional | FIN-003 |
| AC-005 | Callback navegador diz sucesso sem confirmação | Continua pendente, sem receita | FIN-004 |
| AC-006 | Webhook inválido | Rejeitado, sem efeito, alerta apropriado | SEC-008 |
| AC-007 | Webhook válido duplicado 100 vezes | Um evento lógico, um lançamento, um recibo | FIN-003 |
| AC-008 | Webhook com valor/moeda divergente | Excepção; não creditar saldo | FIN-004 |
| AC-009 | Eventos fora de ordem | Sem regressão/duplicação; revisão se ambíguo | FIN-004 |
| AC-010 | Pagamento confirmado não liquidado | Receita/recebível, sem saldo utilizável | FIN-005 |
| AC-011 | Doação 100, taxa 2, liquidação 98 | Ledger equilibrado, líquido 98, sem duplicar taxa | FIN-007 |
| AC-012 | Extracto duplicado | Não duplica movimentos ou reconciliação | RF-036 |
| AC-013 | Reconciliação ambígua | EXCEPTION, não autoriza saldo automaticamente | RF-061 |
| AC-014 | Duas reservas concorrentes de 80 com saldo 100 | Uma aprovada, outra bloqueada; sem saldo negativo | FIN-006 |
| AC-015 | Despesa acima do orçamento apesar de saldo | Bloqueada | RN-022 |
| AC-016 | Solicitação em fundo restrito incompatível | Bloqueada | RN-023 |
| AC-017 | Solicitante tenta aprovar a própria despesa | 403 | RN-026 |
| AC-018 | Mesmo aprovador tenta aprovar duas vezes | Não satisfaz dupla aprovação | RN-026 |
| AC-019 | Aprovador tenta executar desembolso | 403 | RN-026 |
| AC-020 | Alteração do IBAN após aprovação | Invalida aprovações e exige verificação | RN-075 |
| AC-021 | Timeout do prestador de desembolso | EXCEPTION; retry cego bloqueado | FIN-008 |
| AC-022 | Pagamento efectivado consome reserva | Saldo reduzido uma vez; reserva CONSUMED | FIN-006 |
| AC-023 | Reserva de pagamento incerto expira | Não libertada automaticamente | FIN-008 |
| AC-024 | Editar/apagar ledger POSTED | Negado; apenas compensação | RN-019/020 |
| AC-025 | Lançamento desequilibrado | Transacção rejeitada | RN-030 |
| AC-026 | Devoluções concorrentes acima do recebido | Excesso bloqueado | RN-069 |
| AC-027 | Estorno após gasto do fundo | Compensação, défice sinalizado, novas reservas bloqueadas | RN-078 |
| AC-028 | Pagamento tardio de referência expirada | Fila de revisão e tratamento rastreável | RN-077 |
| AC-029 | Doar a campanha suspensa | Nova intenção bloqueada | RN-054 |
| AC-030 | Gestor aprova própria campanha | Negado | RN-049 |
| AC-031 | Rejeitar pedido sem motivo | Negado | RN-039 |
| AC-032 | Pedido sem documentos | Encaminhamento humano disponível | RN-037 |
| AC-033 | Caso urgente | Triagem prioritária e encaminhamento | RN-038 |
| AC-034 | Recurso atribuído ao decisor original | Negado | RN-040 |
| AC-035 | Utilizador tenta ler caso alheio por UUID | 403/404, sem fuga | SEC-002 |
| AC-036 | Coordenador acede a outra província sem atribuição | Negado | SEC-002 |
| AC-037 | Admin genérico tenta editar saldo | Negado | RN-019 |
| AC-038 | Upload com ficheiro malicioso ou MIME falso | Quarentena/rejeição | SEC-011 |
| AC-039 | URL privada de documento expirada | Acesso negado | SEC-011 |
| AC-040 | Doador anónimo consulta relatório público | Sem nome/identificador exposto | RN-011 |
| AC-041 | Relatório tenta publicar métrica fictícia em prod | Bloqueado por fonte reconciliada e revisão | RN-066 |
| AC-042 | Cancelar mandato recorrente | Futuras cobranças canceladas/estado em verificação; histórico preservado | RN-068 |
| AC-043 | Tentativa de recorrência sem consentimento | Negada | RN-006 |
| AC-044 | Correcção de relatório publicado | Nova versão, histórico preservado | RN-061 |
| AC-045 | Login admin sem MFA | Negado para acesso protegido | SEC-001 |
| AC-046 | Exportação de dados sem permissão | Negada e auditada | SEC-019 |
| AC-047 | Teste de restauro DB + reconciliação | RTO/RPO medidos, sem dupla receita | RNF-006/007 |
| AC-048 | Carga de 50 req/s e dataset representativo | Metas P95 medidas; sem perda de eventos | RNF-004 |
| AC-049 | Navegação móvel/teclado/leitor de ecrã | Fluxos essenciais utilizáveis | RNF-008/009 |
| AC-050 | Modo sandbox em produção | Deploy/arranque bloqueado, sem mock como dinheiro real | SEC-017 |
| AC-051 | Arredondamento de alocação 85/10/5 em valor ímpar | Soma exacta dos cêntimos | FIN-006 |
| AC-052 | Conta administrativa revogada | Sessões e acessos críticos revogados | SEC-024 |
| AC-053 | Cancelar despesa sem pagamento pendente | Reserva libertada uma vez | RN-022 |
| AC-054 | Despesa dividida para escapar à matriz | Sinalização e revisão do conjunto | RN-071 |
| AC-055 | Fila indisponível após commit financeiro | Outbox preservada e processada posteriormente | FIN-006 |
| AC-056 | Tentativa de ler dados clínicos sem atribuição | Negada e auditada | SEC-012 |

## Gates de lançamento
G0: aprovação do âmbito e arquitectura; G1: entidade e políticas legais aprovadas, conta institucional; G2: contrato bancário, mínimo de 100 Kz e taxas confirmados, sandbox e reconciliação testados; G3: todos AC P0 aprovados, cobertura das regras financeiras e autorização; G4: auditoria financeira, testes de intrusão, incident response e restauro comprovados; G5: piloto de transacções reais controladas autorizado, reconciliação integral; G6: homologação formal assinada por responsáveis jurídico, social, financeiro e técnico. Falha em qualquer gate crítico = NO-GO. Nenhuma IA pode marcar teste como aprovado sem execução e evidência.
