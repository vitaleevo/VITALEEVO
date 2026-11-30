# 04 — Especificação financeira e integração bancária

## Princípios e invariantes
FIN-001: moeda AOA, armazenamento exacto em unidade mínima (100 Kz = 10.000 cêntimos); converter conforme contrato do gateway. Usar BIGINT/NUMERIC e serializar montantes como string decimal inteira nas APIs; nunca float. Valores de entrada positivos, limites explícitos e proteção contra overflow.
FIN-002: pagamentos processados por banco/prestador habilitado; nunca armazenar PIN/CVV. Multicaixa Express, referências Multicaixa, transferências e eventual gateway EMIS/ProxyPay são candidatos, não integrações confirmadas. Recorrência real depende de mandato suportado.
FIN-003: chave única de evento (provider, event_id), transacção (provider, transaction_id) e lançamento (source_type, source_id, operation). Idempotência por actor/escopo/operação. Mesmo identificador com payload divergente gera alerta e conflito.
FIN-004: confirmação vem do prestador autenticado e corresponde a referência, moeda e montante. Nunca confiar na página de retorno ou comprovativo enviado isoladamente.
FIN-005: confirmação regista receita/recebível; liquidação regista movimento bancário; reconciliação comprova correspondência. Somente valor efectivamente elegível e reconciliado pode financiar novas reservas.
FIN-006: toda reserva e lançamento ocorre em transacção ACID. Bloquear linha de fundo/orçamento em ordem consistente, verificar disponibilidade, inserir reserva e outbox atomicamente. Retry limitado em conflito de serialização. Sem saldo negativo autorizado; estorno externo inevitável pode gerar défice que é registado e bloqueia novas despesas.
FIN-007: lançamento POSTED imutável; total débitos = créditos por moeda; período aberto; referência rastreável; compensação em período apropriado. Não apagar histórico.
FIN-008: uma operação incerta não deve ser repetida cegamente. Consultar prestador, reconciliar e exigir revisão antes de retry de pagamento.
FIN-009: desembolso exige fornecedor validado, orçamento, reserva, evidências, dois aprovadores independentes e executor distinto. A aprovação está vinculada ao hash do conteúdo e versão da despesa.
FIN-010: limitar devoluções ao valor efectivamente recebido menos devoluções, reversões e montantes bloqueados por disputa; tratar concorrência sob bloqueio.

## Contabilidade: exemplo ilustrativo
Doação 100 Kz, comissão 2 Kz hipotética, liquidação 98 Kz. A comissão NÃO é taxa bancária verificada.
| Evento | Débito | Crédito | Kz |
|---|---|---|---:|
| Confirmação | Recebíveis do prestador | Receita de donativos | 100 |
| Liquidação | Banco | Recebíveis do prestador | 98 |
| Comissão | Despesa financeira | Recebíveis do prestador | 2 |
| Despesa social liquidada | Despesa social | Banco | 50 |

Saldo bancário ilustrativo 48 Kz; receita bruta 100; taxa 2; arrecadação líquida 98. Reconciliação não gera nova receita. O plano de contas e reconhecimento de obrigações serão validados por contabilista. Reservas de gestão não são nova despesa contabilística.

## Alocação e saldo
- Donativo livre: proposta 85% assistência, 10% funcionamento, 5% emergência, sobre líquido após taxas e devoluções. Não activar sem aprovação. Fundos restritos respeitam condições do doador/campanha. Usar método determinístico de distribuição de cêntimos (maiores restos, desempate fixo por código de fundo); soma exacta.
- Disponível por fundo = entradas liquidadas e reconciliadas atribuídas − desembolsos − reservas activas − bloqueios − ajustes não incluídos nas entradas. Não deduzir taxa ou devolução duas vezes. Reservas consumidas deixam de ser activas quando o pagamento é registado, atomicamente. Projecção de despesas não equivale a saldo bancário.
- Em reversões, reverter alocações originais de forma rastreável, inclusive quando houver défice. Alertar e suspender novas reservas do fundo afectado.
- Reservas: ACTIVE, CONSUMED, RELEASED, EXPIRED; expiração nunca liberta reserva ligada a instrução pendente/incerta. Limites de orçamento verificados juntamente com saldo.

## Aprovação financeira proposta (não vigente)
| Valor Kz | Aprovadores mínimos, além de solicitante e executor distintos |
|---:|---|
| ≤ 50.000 | Coordenador + Financeiro |
| >50.000 até 500.000 | Director operacional + Financeiro |
| >500.000 até 5.000.000 | Direcção executiva + Financeiro |
| >5.000.000 até 20.000.000 | Conselho directivo (decisão formal) + Financeiro |
| >20.000.000 | Órgão estatutariamente competente + Financeiro |

A matriz é versionada. Somas de despesas relacionadas devem ser avaliadas em conjunto para evitar fraccionamento. Mudança de valor, finalidade, fornecedor, IBAN ou evidências materiais invalida autorizações. Autorizar pagamentos bancários com controlos equivalentes fora do sistema. Emergência exige procedimento acelerado aprovado, não dispensa rastreabilidade e segregação.

## Integração PaymentProvider
Interface conceptual: `createPayment(intent, idempotencyKey)`, `getPayment(reference)`, `verifyWebhook(rawBody, headers)`, `parseEvent(rawBody)`, `refund(payment, amount, idempotencyKey)`, `getSettlementReport(period)`, `cancelMandate(mandateId)` (quando suportado). Adaptadores sandbox e real separados. Métodos indisponíveis não são apresentados no UI.

Webhook: preservar raw body para validação; verificar assinatura/certificado e janela temporal conforme contrato; persistir inbox com hash e metadados mínimos; responder sucesso somente após persistência durável; processar de modo assíncrono idempotente; retry com backoff e dead-letter queue; eventos fora de ordem não regridem estado nem duplicam lançamento; consultar prestador quando necessário. Não guardar segredos ou PII desnecessária em payloads/logs.

## Reconciliação
Importar extracto (origem, conta, período, checksum, linhas únicas). Fazer match exacto por referência/valor/moeda, e agrupar liquidações quando o prestador agrega pagamentos. Match ambíguo ou divergência gera EXCEPTION; nenhum match aproximado automático. Analista propõe resolução, segundo revisor aprova casos excepcionais. Fecho mensal exige excepções resolvidas ou explicitamente justificadas e reportadas.

## Recibos e relatórios
Comprovativo: número único, entidade legal, data, montante, moeda, referência mascarada, fundo/campanha, estado e eventual devolução. Não divulgar nome publicamente. Não emitir segunda receita para reenvio de recibo. Relatório público indica corte, bruto confirmado, devoluções, taxas, líquido, montante reconciliado, despesas sociais/operacionais, reservas, saldo elegível. Publicação agrega e não contém identificadores bancários. Separar métricas de fluxo de métricas de saldo.

## Validação bancária obrigatória
Obter por escrito: valor mínimo, taxas fixas/percentuais, prazo de liquidação, formato de webhook, retries, referências, reconciliação, devoluções, contestação, limites, suporte recorrente, ambiente sandbox e procedimentos de incidente. Simular volume, custo efectivo por contribuição de 100 Kz e margem líquida. Se não viável, propor alternativas autorizadas como doação acumulada voluntária, sem criar carteira digital própria.
