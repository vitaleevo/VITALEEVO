# Análise da especificação ATENDE v1.0

O ATENDE prevê donativos voluntários de referência de 100 Kz e assistência social em Angola. O piloto combina website, doação pontual, triagem humana, compras e desembolsos com segregação de funções, e transparência baseada em movimentos reconciliados. A fonte de trabalho são os ficheiros numerados [00–12](../doc/00-README.md). Os dois consolidados e o ZIP reproduzem os capítulos. A pasta inicial continha exclusivamente documentação.

## Dependências entre domínios

- **Doações e pagamentos.** Registar valores em cêntimos de AOA com inteiros exactos. Confirmar pelo prestador autenticado. Deduplicar intenção, transacção, evento e lançamento pelos respectivos identificadores, distinguindo erros técnicos de contribuições genuínas. Um comprovativo segue confirmação e a elegibilidade para reservas segue reconciliação.
- **Contabilidade e fundos.** Lançar em partidas dobradas, conservar o histórico e provar saldo elegível e orçamento numa única transacção. Segregar solicitante, dois aprovadores e executor. A validação de destinatário e alterações materiais voltam a exigir aprovação. Em desembolsos incertos, consultar o prestador antes de repetir.
- **Assistência e privacidade.** Autorizar por função, caso, atribuição e território. Tratar ausência documental por encaminhamento humano. Decisões, revisões e entregas são atribuíveis. Acesso a evidências privadas tem finalidade e fica auditado. Publicações dependem de agregação e revisão.
- **Operação.** A API tem contratos explícitos de comandos, concorrência e idempotência. Processamento assíncrono usa inbox e outbox duráveis, com consumidores idempotentes. Indicadores públicos exigem fonte reconciliada, data de corte e supressão de agregados pequenos.

## Conflitos a resolver

| Questão | Observação | Proposta técnica para revisão |
|---|---|---|
| Fornecedores | PRD P1, RF-054 P0, FIN-009 obrigatório. F3 inclui desembolsos e F4 inclui fornecedores. | Validação mínima de fornecedor na fase do desembolso. Gestão operacional expandida no escopo a aprovar. |
| Aceitação F2 | AC-007 e AC-010 verificam lançamentos de confirmação. AC-011 inclui taxa e liquidação. F3 prevê o registo contabilístico e a reconciliação. | Definir a parte do registo contabilístico que entra em F2 ou rever formalmente os critérios entre F2 e F3. Até lá, manter os AC como pendentes segundo o roteiro original. |
| Inbox de pagamentos | O modelo enumera hash e metadados de webhook. O processamento assíncrono exige dados verificados recuperáveis depois de confirmada a recepção. | Persistir atomicamente campos canónicos mínimos ou referência durável e validar o contrato com o prestador. |
| Campanhas públicas | A UI usa slug e a API lista um detalhe com UUID. A UX inclui P1 na navegação de referência. | Fechar a resolução de slug e a política de apresentação de funcionalidades activas ao definir OpenAPI e o website F2. |
| Entrega de assistência | RF-058 exige evidência P0. A UX lista distribuição P1. | Preservar evidência de entrega por caso no piloto e explicitar o módulo logístico posterior. |
| Mínimo bancário | G2 cita mínimo de 100 Kz. RN-003 prevê limites contratuais e FIN prevê estudar alternativa autorizada se inviável. | Decisão conjunta de produto e financeiro sobre o valor praticável e o texto de G2 após receber contrato e taxas. |

As propostas acima aguardam decisão do responsável. As regras dos documentos 03, 04 e 09 prevalecem sobre exemplos e ecrãs. Nenhuma política de produção foi activada. [Decisões D-01 a D-11](../doc/11-ROADMAP.md#decisões-pendentes-não-assumir)

## Sequência de entrega

| Fase | Critério de saída |
|---|---|
| F0 | Registo da entidade, conta institucional, responsáveis e políticas aprovadas. Viabilidade bancária, financeira e social documentada. |
| F1 | Repositório reproduzível, infraestrutura local, API e frontend executáveis, migração, OIDC, autorização negativa e persistência imutável de auditoria com resultados de testes registados. |
| F2 | Website de piloto e doações pontuais de teste, recibos, idempotência e eventos autenticados. AC-001 a AC-011 e AC-028 exigem demonstração ou alteração formal do critério. |
| F3 | Contabilidade, reservas concorrentes, reconciliação e desembolsos. Testes de saldo, reversão, segregação e concorrência passam. |
| F4 | Casos, revisão independente e entregas, campanhas e fornecedores. Testes de autorização por recurso e tratamento de dados passam. |
| F5 | Transparência, auditoria operacional, reclamações, acessibilidade, observabilidade e segurança. Prova de que métricas publicadas correspondem ao registo reconciliado. |
| F6 | Restauro, carga, avaliação independente, contrato e piloto autorizado com reconciliação integral. Evidência dos gates G0–G6. |
| F7 | Expansão, recorrência suportada, parceiros, voluntariado, stock e logística. Validar capacidade e produtos disponíveis no prestador. |
| F8 | Aplicação móvel, internacionalização e apoio não decisório por IA, com avaliação própria. |
