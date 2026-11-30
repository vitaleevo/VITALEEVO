# ATENDE — Especificação consolidada para IA

# ATENDE — pacote de especificações v1.0

**Estado:** proposta para implementação; não homologada. **Data:** 30-11-2026. **Mercado inicial:** Angola. **Moeda:** AOA. **Idioma:** português de Angola.

O ATENDE é uma iniciativa de solidariedade que pretende transformar microdonativos de referência de 100 Kz em assistência social verificável. Este pacote define o produto, não constitui uma entidade jurídica nem autoriza a recolha de dinheiro real.

## Ordem de leitura para a IA de desenvolvimento

| Ficheiro | Conteúdo |
|---|---|
| 01-PRODUTO.md | Visão, escopo, personas, finanças e indicadores |
| 02-REQUISITOS.md | Requisitos funcionais, permissões e fluxos |
| 03-REGRAS-NEGOCIO.md | Regras normativas e máquinas de estados |
| 04-FINANCEIRO-PAGAMENTOS.md | Ledger, pagamentos, reconciliação, desembolsos |
| 05-ARQUITECTURA.md | Stack, módulos, infraestrutura e requisitos não funcionais |
| 06-BASE-DADOS.md | Entidades, integridade e índices |
| 07-API.md | Contratos REST, idempotência e eventos |
| 08-UX-UI.md | Páginas, navegação, conteúdo e estados |
| 09-SEGURANCA-CONFORMIDADE.md | Segurança, privacidade, governação e risco |
| 10-TESTES-HOMOLOGACAO.md | Cenários verificáveis e gates de lançamento |
| 11-ROADMAP.md | Backlog, fases, entregas e decisões pendentes |
| 12-PROMPT-MESTRE.md | Instrução para a IA de desenvolvimento |

## Convenções
- MUST / DEVE: obrigatório; SHOULD / DEVERIA: recomendado; MAY / PODE: opcional.
- `RF`, `RN`, `FIN`, `SEC`, `RNF`, `AC`: identificadores rastreáveis de requisitos, regras, controlos e critérios de aceitação.
- P0: bloqueador de produção; P1: necessário para expansão; P2: futuro.
- Os valores 85/10/5%, limites financeiros, pontuação social e metas são propostas não aprovadas. Configurar com versionamento; não codificar como verdade institucional.
- Em conflito, os documentos 03, 04 e 09 prevalecem sobre exemplos e ecrãs; não resolver conflitos financeiros silenciosamente. O utilizador responsável aprova alterações.
- Não publicar dados fictícios como reais; todos os exemplos devem ser identificados como demonstração.
- Não activar dinheiro real enquanto os gates legais, bancários, operacionais e de segurança estiverem pendentes.

A IA deve iniciar pelo prompt mestre, ler os demais ficheiros e manter matriz de rastreabilidade. Nenhum ficheiro representa código já desenvolvido, teste executado ou integração homologada.


---

# 01 — Product Requirements Document (PRD)

## Identidade e missão
**ATENDE — Pouco de cada um. Muito para quem precisa.** Plataforma nacional proposta de solidariedade social sem fins lucrativos. Missão: mobilizar contribuições acessíveis e converter recursos em assistência digna, verificável e auditável. Visão: expandir de um piloto em Luanda para todo o país. Valores: solidariedade, imparcialidade, integridade, transparência, privacidade e prestação de contas.

O ATENDE não é banco, carteira digital, investimento, crédito, lotaria ou esquema de remuneração por indicação. Não promete rendimento nem garante que todo pedido será financiado.

## Problema e proposta de valor
Pequenos doadores precisam de um meio simples e confiável de contribuir; pessoas vulneráveis precisam de solicitar assistência sem exposição ou pagamento; gestores precisam de verificar casos e executar despesas com segregação de funções; parceiros precisam de prestação de contas.

## Personas e jornadas
| Persona | Objectivo | Resultado esperado |
|---|---|---|
| Visitante/doador | Doar 100 Kz sem fricção | Pagamento verificável e comprovativo |
| Doador recorrente | Contribuir regularmente | Consentimento, histórico, cancelamento |
| Beneficiário/representante | Solicitar apoio | Protocolo, decisão fundamentada, possibilidade de recurso |
| Assistente social | Avaliar necessidades | Caso documentado e protegido |
| Financeiro/tesoureiro | Gerir recursos | Ledger equilibrado e reconciliação |
| Aprovador/auditor | Prevenir desvios | Revisão independente, trilho de auditoria |
| Parceiro/voluntário | Prestar serviços | Actividades e entregas verificadas |

## Âmbito do produto
P0: website, doação pontual, gateway contratado, comprovativo, autenticação, pedidos assistidos e online, campanhas, avaliação social, orçamento e reservas, despesas e dupla aprovação, contabilidade, reconciliação, portal de transparência, auditoria, reclamações e segurança. P1: recorrência (apenas se suportada pelo banco), parceiros, fornecedores, stock, voluntários, logística, notificações expandidas, relatórios provinciais. P2: aplicações móveis nativas, outras línguas, donativos internacionais, IA de apoio à análise (sem decisão autónoma). A recorrência manual por lembrete pode anteceder a cobrança automática.

Áreas elegíveis propostas: saúde, alimentação, educação, protecção infantil, habitação, inclusão de idosos e pessoas com deficiência, água e saneamento, emergências, capacitação profissional e desenvolvimento comunitário. Começar o piloto por alimentação e saúde, sujeito à equipa social e acordos disponíveis.

## Cenários financeiros (brutos, antes de custos)
| Doadores | 100 Kz uma vez | 100 Kz/mês × 12 | 100 Kz/dia × 365 |
|---:|---:|---:|---:|
| 1.000 | 100.000 | 1.200.000 | 36.500.000 |
| 10.000 | 1.000.000 | 12.000.000 | 365.000.000 |
| 50.000 | 5.000.000 | 60.000.000 | 1.825.000.000 |
| 100.000 | 10.000.000 | 120.000.000 | 3.650.000.000 |
| 500.000 | 50.000.000 | 600.000.000 | 18.250.000.000 |
| 1.000.000 | 100.000.000 | 1.200.000.000 | 36.500.000.000 |
| 5.000.000 | 500.000.000 | 6.000.000.000 | 182.500.000.000 |

Cenário progressivo: Q1 10.000 doadores mensais × 3 meses = 3 M Kz; Q2 25.000 = 7,5 M; Q3 50.000 = 15 M; Q4 100.000 = 30 M; total 55,5 M Kz. Pressupõe frequência integral e metas atingidas no início de cada trimestre. Não é previsão garantida nem estimativa de doadores reais. Frequência diária é simulação, não requisito de cobrança diária.

## Política económica proposta
Donativos livres líquidos: 85% assistência, 10% operações, 5% reserva de emergência, sujeito a aprovação institucional e revisão de viabilidade. Fundos restritos seguem condições próprias. Patrocínios podem suportar custos operacionais. Taxas reais devem ser negociadas; testar viabilidade de 100 Kz antes de publicar. Não prometer que 100% chega ao beneficiário se houver custos.

## KPIs propostos
- 100.000 doadores mensais activos no fim do primeiro ano; 55,5 M Kz brutos no cenário progressivo; retenção >70% (coorte mensal com definição publicada).
- 100% de operações financeiras rastreáveis; 100% de liquidações reconciliadas ou em fila de excepção explícita; 12 relatórios mensais.
- 50 parceiros e 1.000 voluntários registados (meta, não valor real).
- Medir beneficiários únicos, agregados apoiados, custo por assistência, tempo mediano de triagem, execução por campanha e taxa de pedidos reconsiderados. Não contar entregas repetidas como pessoas distintas.

## Restrições e fora de escopo
Sem publicação de dados clínicos, documentos de identidade, localização residencial ou imagens identificáveis de menores sem base jurídica e salvaguardas. Sem transferências automáticas decididas por IA. Sem saldos resgatáveis de doadores. Sem promessa de benefício fiscal sem confirmação. A entidade, o banco, a marca e os responsáveis devem ser formalmente aprovados.


---

# 02 — Software Requirements Specification (SRS)

Todos os requisitos P0 exigem backend, testes e autorização quando aplicável. P1 e P2 não bloqueiam o piloto salvo dependência legal ou operacional.

| ID | Requisito verificável | Prioridade |
|---|---|---|
| RF-001 | Website público explica missão, funcionamento, contactos e políticas | P0 |
| RF-002 | Criar donativo de convidado sem conta, respeitando exigências bancárias | P0 |
| RF-003 | Mostrar indicadores reconciliados com data de corte | P0 |
| RF-004 | Mostrar beneficiários únicos verificados, sem exposição | P0 |
| RF-005 | Listar campanhas aprovadas e activas | P0 |
| RF-006 | Publicar relatórios financeiros versionados | P0 |
| RF-007 | Receber pedidos de assistência online | P0 |
| RF-008 | Simular contribuição por valor, pessoas e frequência | P0 |
| RF-009 | Partilhar URL pública sem dados pessoais | P1 |
| RF-010 | Receber denúncias confidenciais e reclamações | P0 |
| RF-011 | Mostrar parceiros autorizados | P1 |
| RF-012 | Exibir políticas e versão aplicável antes de consentimento | P0 |
| RF-013 | Registar doador individual ou institucional | P0 |
| RF-014 | Permitir anonimato perante o público | P0 |
| RF-015 | Consultar histórico próprio | P0 |
| RF-016 | Obter comprovativo por acesso autenticado ou token seguro | P0 |
| RF-017 | Criar autorização de recorrência com valor e periodicidade explícitos | P1 |
| RF-018 | Cancelar recorrência futura e confirmar estado | P1 |
| RF-019 | Seleccionar fundo/área disponível | P0 |
| RF-020 | Doar para campanha activa | P0 |
| RF-021 | Consultar impacto agregado sem atribuição causal fictícia | P1 |
| RF-022 | Receber actualizações conforme preferências | P1 |
| RF-023 | Gerir perfil e consentimentos | P0 |
| RF-024 | Solicitar correcção de dados e reclamar | P0 |
| RF-025 | Submeter pedido com protocolo único | P0 |
| RF-026 | Pedir assistência em nome de terceiro com legitimidade verificada | P0 |
| RF-027 | Anexar documentos com validação e acesso restrito | P0 |
| RF-028 | Consultar estado do próprio processo | P0 |
| RF-029 | Solicitar complemento de informação | P0 |
| RF-030 | Comunicar decisão e fundamento acessível | P0 |
| RF-031 | Registar recurso/reconsideração independente | P0 |
| RF-032 | Confirmar recepção de bens/serviços | P0 |
| RF-033 | Actualizar situação socioeconómica com histórico | P1 |
| RF-034 | Criar atendimento assistido por funcionário identificado | P0 |
| RF-035 | Registar confirmação autenticada do pagamento | P0 |
| RF-036 | Importar extracto e reconciliar liquidações | P0 |
| RF-037 | Detectar duplicação de eventos e operações | P0 |
| RF-038 | Controlar fundos livres e restritos | P0 |
| RF-039 | Aprovar orçamento por campanha/fundo | P0 |
| RF-040 | Registar custos operacionais separados | P0 |
| RF-041 | Exigir aprovação independente de despesas | P0 |
| RF-042 | Emitir balancete e relatórios contabilísticos | P0 |
| RF-043 | Registar taxas e comissões separadamente | P0 |
| RF-044 | Processar devolução com limite e autorização | P0 |
| RF-045 | Gerir obrigações a pagar | P0 |
| RF-046 | Bloquear despesa sem saldo elegível e orçamento | P0 |
| RF-047 | Corrigir por lançamento compensatório, sem apagar | P0 |
| RF-048 | Exportar relatórios com controlo de dados | P1 |
| RF-049 | Criar e aprovar campanhas; publicar e encerrar | P0 |
| RF-050 | Controlar excedentes e condições de fundos | P0 |
| RF-051 | Gerir funções e âmbito territorial | P0 |
| RF-052 | Registar auditoria de decisões, acessos e alterações | P0 |
| RF-053 | Gerir alertas de risco e revisão humana | P0 |
| RF-054 | Registar e validar fornecedores | P0 |
| RF-055 | Gerir voluntários, termos e actividades | P1 |
| RF-056 | Registar parcerias e contrapartidas permitidas | P1 |
| RF-057 | Inventariar entradas, saídas e perdas de bens | P1 |
| RF-058 | Registar distribuição e evidência de entrega | P0 |
| RF-059 | Enviar notificações transaccionais e controlar marketing | P0 |
| RF-060 | Gerir configurações versionadas com aprovação | P0 |
| RF-061 | Disponibilizar fila de excepções de reconciliação e alertas | P0 |
| RF-062 | Permitir suspensão de novos pagamentos por incidente | P0 |
| RF-063 | Permitir exportação de dados pessoais autorizada e revisão de retenção | P0 |
| RF-064 | Disponibilizar indicadores operacionais por âmbito autorizado | P1 |

## Perfis e controlo de acesso
| Perfil | Capacidades | Proibições / escopo |
|---|---|---|
| Visitante | Ler conteúdo público, doar, pedir apoio | Sem acesso a PII ou operações internas |
| Doador | Próprios donativos, perfil, recibos | Sem dados de outros doadores |
| Beneficiário/representante | Próprios casos e casos autorizados | Sem casos de terceiros não autorizados |
| Assistente social | Casos atribuídos, avaliação | Sem autorização financeira ou exportação em massa |
| Coordenador provincial | Triagem, distribuição e revisão de casos da sua área | Sem dados de outras áreas sem atribuição explícita |
| Gestor de campanha | Propor e actualizar campanha | Não aprova a própria campanha |
| Revisor social | Aprovar/rejeitar assistência, rever recurso | Não decide caso com conflito de interesses |
| Analista financeiro | Importar e reconciliar | Não executa pagamento nem aprova a própria reconciliação excepcional |
| Tesoureiro | Preparar despesa e instrução de pagamento | Não aprova a própria despesa |
| Aprovador financeiro | Autorizar segundo mandato | Não solicita/executa a mesma despesa |
| Executor financeiro | Executar desembolso autorizado | Não aprova a mesma despesa |
| Auditor | Ler evidências, trilho e relatórios | Sem alterações financeiras |
| Administrador | Configurar contas e funções | Sem poder financeiro implícito |
| Superadministrador | Infraestrutura e acesso de emergência controlado | Sem bypass financeiro; acesso excepcional auditado |
| Voluntário/parceiro | Actividades e entregas próprias autorizadas | Sem acesso a prontuários e dados desnecessários |

RBAC + autorização por recurso, finalidade, território e atribuição. Negar por defeito. Uma pessoa pode acumular funções compatíveis, mas nunca desempenhar etapas incompatíveis na mesma operação. Alteração de permissões críticas exige revisão independente. Perfis de menor privilégio devem funcionar sem acesso a dados clínicos.

## Fluxos e excepções
- Doação: escolher montante/fundo → validar configuração → criar intenção → autorizar fora do sistema → confirmar por evento autenticado → comprovativo → liquidar/reconciliar → actualizar transparência. Falha, expiração e duplicação não aumentam saldo.
- Pedido social: submissão → triagem → avaliação → decisão humana → reserva → execução → confirmação → acompanhamento. Informação em falta gera pedido de complemento. Rejeição fundamentada permite reconsideração. Emergência encaminhada sem esperar pagamento ou decisão administrativa.
- Despesa: proposta documentada → validar fornecedor e conflito → reservar fundos → duas aprovações distintas → executor → confirmação bancária → reconciliação → encerramento. Mudança de valor/destinatário invalida aprovações anteriores.
- Campanha: elaboração → revisão → aprovação → publicação → arrecadação → execução → relatório → encerramento. Suspensão impede novas intenções; pagamentos antigos confirmados exigem tratamento explícito.
- Denúncia: protocolo → triagem confidencial → investigação independente → decisão → comunicação compatível com segurança e privacidade.


---

# 03 — Business Rules (BRD)

As regras são invariantes do domínio e DEVEM ser aplicadas no backend e na persistência quando possível. Configurações institucionais exigem aprovação e histórico de vigência.

| ID | Regra |
|---|---|
| RN-001 | 100 Kz é o valor de referência; não um compromisso obrigatório. |
| RN-002 | Aceitar valores superiores aos 100 Kz dentro de limites validados. |
| RN-003 | Mínimo, máximo, moeda e métodos são configurados por prestador e contrato. |
| RN-004 | Permitir várias contribuições genuínas, sem confundir com repetição técnica. |
| RN-005 | Permitir convidado quando legalmente e contratualmente admissível. |
| RN-006 | Recorrência exige consentimento explícito, versão dos termos e autorização do prestador. |
| RN-007 | Donativos são voluntários; não usar caixas pré-seleccionadas de recorrência. |
| RN-008 | Donativo não gera retorno financeiro, saldo resgatável ou comissão de recrutamento. |
| RN-009 | Pendente não conta como receita confirmada nem saldo disponível. |
| RN-010 | Cada intenção, pagamento e evento possui identificador único. |
| RN-011 | Anonimato público ocultará nome e outros identificadores por defeito. |
| RN-012 | Anonimato público não afasta identificação legal exigida. |
| RN-013 | Registar moeda e montante originais; apenas AOA no MVP. |
| RN-014 | Pagamento confirmado gera comprovativo único, não certificado fiscal sem aprovação. |
| RN-015 | Não cobrar adicionais não divulgados e não autorizados. |
| RN-016 | Manter fundos em conta institucional segregada; proibir contas pessoais. |
| RN-017 | Nenhuma despesa sem orçamento, saldo elegível, autorização e evidências. |
| RN-018 | Exigir factura, cotação, recibo ou justificação excepcional verificada conforme etapa. |
| RN-019 | Lançamentos confirmados não podem ser apagados ou editados. |
| RN-020 | Corrigir por lançamentos compensatórios ligados ao original. |
| RN-021 | Identificar destinatário, finalidade, fundo e responsável. |
| RN-022 | Bloquear reserva e execução sem saldo disponível e limite orçamental. |
| RN-023 | Recursos restritos apenas para a finalidade consentida. |
| RN-024 | Taxas e comissões registadas separadamente, sem mascarar valor bruto. |
| RN-025 | Reconciliar confirmações, liquidações e extractos. |
| RN-026 | Solicitante, dois aprovadores distintos e executor são pessoas distintas na mesma operação. |
| RN-027 | Aprovações adicionais segundo matriz vigente; alterações relevantes reiniciam aprovação. |
| RN-028 | Alertas de risco exigem revisão humana e registo do resultado. |
| RN-029 | Encerrar períodos contabilísticos mensalmente e bloquear lançamentos retroactivos não autorizados. |
| RN-030 | Partidas dobradas; soma de débitos igual à de créditos por moeda. |
| RN-031 | Cidadão elegível pode solicitar assistência directamente ou por representante. |
| RN-032 | Pedidos, avaliação e recurso são gratuitos. |
| RN-033 | Não discriminar por religião, etnia, género, filiação política ou estatuto de doador. |
| RN-034 | Avaliação social humana e documentada antes da decisão. |
| RN-035 | Detectar possíveis duplicados sem fundir ou rejeitar automaticamente. |
| RN-036 | Verificação proporcional; solicitar somente dados necessários. |
| RN-037 | Ausência documental encaminha para assistência humana, não rejeição automática. |
| RN-038 | Urgências recebem triagem prioritária e encaminhamento apropriado. |
| RN-039 | Aprovação, rejeição, suspensão e encerramento possuem fundamento e autor. |
| RN-040 | Reconsideração por revisor independente, sem retaliação. |
| RN-041 | Dados de saúde são restritos; acesso justificado e auditado. |
| RN-042 | Dados de menores exigem salvaguardas reforçadas e responsável quando aplicável. |
| RN-043 | Publicação de imagem/testemunho nunca é condição para receber apoio. |
| RN-044 | Pagamento directo ao beneficiário é excepcional, justificado e autorizado. |
| RN-045 | Preferir pagamento a fornecedor verificado ou entrega de bens/serviços. |
| RN-046 | Campanha possui objectivo, finalidade e critérios de elegibilidade. |
| RN-047 | Campanha possui orçamento aprovado e fonte de financiamento. |
| RN-048 | Campanha possui responsável e unidade territorial. |
| RN-049 | Publicação exige aprovação independente. |
| RN-050 | Conteúdo verdadeiro, verificável e respeitador da dignidade. |
| RN-051 | Imagens ilustrativas devem ser identificadas; não simular casos reais. |
| RN-052 | Definir início, encerramento, meta e política de insuficiência/excedente. |
| RN-053 | Política de excedentes divulgada antes da doação e versionada. |
| RN-054 | Suspensa/encerrada não recebe novas intenções; tratar pendentes preexistentes. |
| RN-055 | Preservar relatórios históricos de campanhas. |
| RN-056 | Alterações materiais de meta, finalidade ou orçamento exigem nova revisão. |
| RN-057 | Não mover fundos restritos sem base legal e consentimento quando aplicável. |
| RN-058 | Divulgar informação financeira agregada, reconciliada e datada. |
| RN-059 | Distinguir confirmado, liquidado, reconciliado, líquido, reservado, gasto e saldo livre. |
| RN-060 | Toda métrica possui período, definição e data de corte. |
| RN-061 | Publicações possuem versão e histórico de correcções. |
| RN-062 | Não divulgar dados pessoais sensíveis; suprimir agregados de grupos pequenos. |
| RN-063 | Divulgar taxas administrativas e políticas de alocação. |
| RN-064 | Declarar conflitos de interesses e impedir participação conflituante. |
| RN-065 | Divulgar resultados de auditorias dentro dos limites legais e de privacidade. |
| RN-066 | Não exibir métricas falsas, placeholders ou contadores artificiais em produção. |
| RN-067 | Denúncias confidenciais, com acesso restrito e protecção contra retaliação. |
| RN-068 | Cancelar recorrência futura não estorna pagamentos passados; manter prova de cancelamento. |
| RN-069 | Devolução acumulada nunca excede pagamento confirmado menos devoluções anteriores. |
| RN-070 | Alterações de configurações financeiras têm vigência, autor, revisão e versão. |
| RN-071 | Proibir fraccionamento de despesas para evitar níveis de aprovação. |
| RN-072 | Notificações não expõem dados de saúde ou documentos; marketing separado de comunicações de serviço. |
| RN-073 | Decisões clínicas, rejeições definitivas e pagamentos não são delegados a IA. |
| RN-074 | Impedir publicar campanha com dados sensíveis sem revisão autorizada. |
| RN-075 | Alteração de IBAN/destinatário após aprovação exige nova verificação independente e aprovação. |
| RN-076 | Operações críticas devem suportar suspensão de emergência sem apagar evidências. |
| RN-077 | Pagamento tardio de intenção expirada deve ser investigado/reconciliado e, se devido, devolvido; nunca ignorado. |
| RN-078 | Tratar estornos/chargebacks mesmo que os recursos tenham sido utilizados; sinalizar défice e bloquear novas despesas do fundo. |
| RN-079 | Não permitir reservas ou despesas entre moedas sem mecanismo de câmbio autorizado. |
| RN-080 | As regras de elegibilidade e critérios de prioridade são versionados; revisão humana pode justificar excepção. |

## Máquinas de estados (transições permitidas)
- Intenção: CREATED → PENDING → PROCESSING → CONFIRMED; CREATED/PENDING/PROCESSING → FAILED/EXPIRED/CANCELLED conforme evidência. Evento tardio vai para fila de excepção; transição autorizada e auditada após validação do prestador.
- Liquidação (separada): UNSETTLED → SETTLED → RECONCILED; divergência → EXCEPTION → RECONCILED após revisão. Nunca regredir silenciosamente.
- Devolução: REQUESTED → APPROVED → SUBMITTED → COMPLETED; REJECTED/FAILED com motivo. Contestação: OPEN → UNDER_REVIEW → WON/LOST; perda gera compensação. Estado da contribuição derivado dos montantes acumulados, incluindo parcial/total.
- Campanha: DRAFT → UNDER_REVIEW → APPROVED → ACTIVE → FUNDED → EXECUTING → COMPLETED → CLOSED. UNDER_REVIEW → REJECTED → DRAFT. ACTIVE/FUNDED/EXECUTING → SUSPENDED → estado anterior autorizado ou CANCELLED. FUNDED não implica aceitar excedentes; política determina possibilidade. EXECUTING pode coexistir com arrecadação apenas se configuração aprovada.
- Pedido: DRAFT → SUBMITTED → TRIAGED → UNDER_ASSESSMENT → UNDER_REVIEW → APPROVED/REJECTED; UNDER_ASSESSMENT ↔ AWAITING_DOCUMENTS; APPROVED → RESERVED → IN_EXECUTION → DELIVERED → FOLLOW_UP → CLOSED. Recurso separado: OPEN → REVIEW → UPHELD/OVERTURNED; reabertura autorizada. CANCELLED somente antes de execução ou por procedimento de encerramento fundamentado.
- Despesa: DRAFT → SUBMITTED → RESERVED → UNDER_APPROVAL → APPROVED → PAYMENT_PENDING → PAID → RECONCILED → CLOSED. REJECTED/CANCELLED libertam reserva apenas se não houver pagamento pendente/incerto. PAYMENT_PENDING → EXCEPTION quando resultado incerto. Falha não autoriza reenviar automaticamente sem consulta ao banco.

## Prioridade social (proposta)
Urgência 0–30, condição socioeconómica 0–25, vulnerabilidade familiar 0–15, risco à saúde/integridade 0–15, ausência de rede de apoio 0–10, espera 0–5. Total 0–100. Crítica 80–100; alta 60–79; moderada 40–59; normal 0–39. Não é diagnóstico nem condição automática de exclusão. Emergência real tem precedência; revisão humana com justificativa. Rubricas e prazos específicos deverão ser aprovados pela equipa social.


---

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


---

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


---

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


---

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


---

# 08 — UX/UI e arquitectura de informação

Identidade proposta: verde profundo #176B4D, verde claro #E8F4ED, branco #FFFFFF, texto #17251E, acento âmbar #A96816. Design flat, limpo, sem excesso de gradientes; tipografia sans-serif legível; contraste AA verificado. Não criar logótipo definitivo sem aprovação. Mobile first, botões grandes, navegação por teclado, labels explícitas, foco visível, suporte a baixa conectividade.

## Páginas e rotas
Público: `/`, `/sobre`, `/como-funciona`, `/doar`, `/campanhas`, `/campanhas/[slug]`, `/solicitar-ajuda`, `/transparencia`, `/relatorios`, `/voluntariado`, `/parceiros`, `/contactos`, `/faq`, `/denuncias`, `/termos`, `/privacidade`, `/politica-donativos`.
Doador: `/conta`, `/conta/donativos`, `/conta/comprovativos`, `/conta/recorrencia`, `/conta/perfil`, `/conta/seguranca`, `/conta/notificacoes`.
Beneficiário: `/ajuda/pedidos`, `/ajuda/pedidos/[id]`, `/ajuda/pedidos/[id]/documentos`, `/ajuda/pedidos/[id]/recurso`.
Admin: `/admin`, `/admin/campanhas`, `/admin/casos`, `/admin/beneficiarios`, `/admin/fundos`, `/admin/orcamentos`, `/admin/despesas`, `/admin/desembolsos`, `/admin/reconciliacao`, `/admin/contabilidade`, `/admin/fornecedores`, `/admin/auditoria`, `/admin/risco`, `/admin/relatorios`, `/admin/utilizadores`, `/admin/configuracoes`, `/admin/denuncias`. P1: voluntários, parceiros, inventário e distribuição.

## Landing page
1. Header com marca ATENDE, navegação e CTA Doar 100 Kz.
2. Hero: “Pouco de cada um. Muito para quem precisa.” Texto curto, CTA Doar e Solicitar ajuda.
3. Como funciona: contribuir, reunir recursos, prestar assistência, publicar resultados.
4. Simulador (100 Kz default, pessoas e frequência; rótulo estimativa bruta).
5. Campanhas reais activas; se nenhuma, estado vazio honesto.
6. Áreas de intervenção e resultados reconciliados com data de corte.
7. Transparência, relatórios, parceiros autorizados, FAQ e rodapé institucional.

## Doação
Passo 1: montante (100, 200, 500, 1.000, outro), fundo e frequência disponível. Passo 2: método contratado, anonimato público, informação mínima necessária, termos e taxas. Passo 3: autorização no prestador; não recolher PIN. Passo 4: estado pendente/confirmado/falhado/expirado e comprovativo. Mostrar “pagamento em confirmação” quando aplicável. Sem pressionar o doador, sem recorrência pré-marcada, sem contadores falsos.

## Pedido de assistência
Formulário progressivo: tipo de apoio, identificação proporcional, contacto seguro, município, descrição e urgência, representação, documentos opcionais conforme caso, aviso de privacidade, protocolo. Não solicitar fotografia pública. Encaminhar emergência para serviços adequados. Permitir guardar rascunho seguro se autenticado, atendimento presencial e recuperação de protocolo sem revelar terceiros.

## Administração
Dashboard por função; filas com filtros, prioridade, responsável e SLA; páginas detalhe com timeline de transições e evidências protegidas; formulários com validação no cliente e servidor. Acções críticas: resumo de valor, fundo, destinatário mascarado, versão, justificação e confirmação explícita/MFA quando exigido. Não oferecer edição directa de saldo nem botão apagar transacção.

## Estados e acessibilidade
Cada página inclui loading, vazio, erro, acesso negado, sessão expirada, offline/conexão interrompida e sucesso verificável. Para operações financeiras, timeout não significa falha: informar “estado em verificação” e consultar antes de retry. Evitar dupla submissão sem depender de UI. Formulários com labels e mensagens associadas; feedback por texto além de cor. Dados de demonstração somente em ambiente não produtivo, claramente marcados. Testar 320, 375, 768, 1024 e 1440 px e navegação por teclado/leitor de ecrã.


---

# 09 — Segurança, privacidade, governação e conformidade

## Modelo de ameaça
Activos: fundos, ledger, credenciais, identidade, informação clínica, menores, documentos, evidência de entrega e confiança pública. Ameaças: fraude interna, fornecedor fictício, alteração de IBAN, dupla cobrança, webhook falsificado/repetido, enumeração/IDOR, takeover, phishing, upload malicioso, exportação indevida, ransomware, abuso de voluntariado e manipulação de indicadores.

## Controlos obrigatórios
| ID | Controlo |
|---|---|
| SEC-001 | OIDC seguro, MFA obrigatório para operações e perfis administrativos, recuperação protegida |
| SEC-002 | RBAC + recurso/território/atribuição; negar por defeito, testes negativos |
| SEC-003 | Segregação de solicitante, aprovadores e executor; alteração crítica com step-up |
| SEC-004 | TLS em trânsito e encriptação em repouso, gestão de chaves e rotação |
| SEC-005 | Cookies Secure/HttpOnly/SameSite, CSRF, CORS restritivo e sessões revogáveis |
| SEC-006 | Validação de entrada, queries parametrizadas, escaping, CSP e mitigação XSS/SSRF |
| SEC-007 | Rate limit, protecção de força bruta, CAPTCHA adaptativo acessível quando necessário |
| SEC-008 | Webhook autenticado, replay controlado, idempotência e validação monetária |
| SEC-009 | Segredos em secret manager; nunca commitar credenciais ou tokens |
| SEC-010 | Logs estruturados redigidos, trilho append-only com exportação independente e alerta de adulteração |
| SEC-011 | Upload privado, limite de tamanho, MIME real, antivírus/quarentena, URL temporário |
| SEC-012 | Dados clínicos e menores com acesso especializado, justificado e auditado |
| SEC-013 | Não registar documentos, PIN, CVV, segredos ou detalhes clínicos em logs/eventos |
| SEC-014 | Backups cifrados, PITR, teste de restauro, revisão de permissões |
| SEC-015 | CI com SAST, SCA, secret scan, SBOM, testes de autorização e análise de imagem |
| SEC-016 | Teste de intrusão independente pré-produção e correcção de achados críticos/altos |
| SEC-017 | Separação dev/staging/prod; dados sintéticos fora de produção |
| SEC-018 | Plano de incidente, suspensão controlada de novos pagamentos e preservação de evidências |
| SEC-019 | Limites e aprovação de exportação de dados; trilho de acesso e descarga |
| SEC-020 | Gestão de retenção, pedidos de acesso/correcção/eliminação conforme base legal |
| SEC-021 | Protecção de contas de serviço, IAM mínimo, rede privada e rotação de credenciais |
| SEC-022 | Política de fornecedores, verificação de destinatário e revisão de alteração bancária |
| SEC-023 | Alertas de fraude com revisão humana, sem rejeição automática de assistência |
| SEC-024 | Revisão periódica de acessos privilegiados e revogação imediata após saída |
| SEC-025 | Não divulgar células agregadas pequenas que permitam reidentificação |

Usar OWASP ASVS como referência de verificação (nível 2 como alvo geral, controlos reforçados para financeiro/PII), OWASP Top 10 e API Security Top 10. Validar versões aplicáveis na implementação. Não declarar certificação ou conformidade sem avaliação independente.

## Governação institucional proposta
Assembleia geral, conselho directivo, conselho fiscal independente, direcção executiva, áreas social, financeira, tecnológica, jurídica, auditoria, comunicação, parcerias, operações e equipas provinciais. Separação de património e conta institucional; auditoria independente; declaração de conflitos de interesses; impedimento de decisão em casos próprios ou relacionados. Política de denúncia confidencial. Despesas e contratações documentadas, aprovação por matriz e prestação de contas mensal.

## Privacidade e protecção de beneficiários
Mapear finalidades, base legal, categorias, destinatários, prazo de retenção e responsável por cada conjunto de dados. Minimizar dados; separar identidade de indicadores; não publicar detalhes de saúde, morada, contactos ou imagens de crianças identificáveis. Consentimento de comunicação/imagem separado e revogável quando aplicável; nunca condicionar assistência. Criar canal de direitos dos titulares, procedimento de incidente e avaliação de impacto. Avaliar alojamento/transfers internacionais e contratos de subcontratantes. Os prazos de retenção devem ser definidos pelo jurista/contabilista; não inventar prazos legais.

## Gates jurídicos e bancários (Angola)
Este pacote NÃO valida legislação actual nem constitui parecer jurídico. Antes de receber fundos reais, confirmar com jurista angolano e autoridades competentes: forma jurídica e registo (associação/ONG ou outra forma adequada); autorização de arrecadação pública e enquadramento de donativos; regras fiscais, contabilísticas e de recibos; AML/KYC, sanções, beneficiário efectivo, obrigações de comunicação; protecção de dados e exigências da APD, dados de saúde, menores e transferências; contratos bancários e de pagamentos; donativos internacionais; protecção de marca. Confirmar textos legais e decisões judiciais vigentes na data do lançamento. Não assumir que a integração de pagamentos autoriza captação pública.

Documentos institucionais a aprovar: estatutos, acta constitutiva, regulamento interno, política financeira e alocação, política de doações/estornos, regulamento de assistência, protecção infantil, privacidade, consentimento, conflitos de interesses, antifraude, compras/fornecedores, código de ética, denúncias, continuidade, prestação de contas, termos de utilização, contratos com bancos e prestadores. Estes são entregáveis jurídicos/operacionais pendentes, não políticas legalmente aprovadas.


---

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


---

# 11 — Roadmap, backlog e decisões pendentes

Não são prazos prometidos. Estimar capacidade após definir equipa, orçamento, disponibilidade bancária e critérios legais.

| Fase | Entrega e critério de saída |
|---|---|
| F0 | Constituição, política financeira e social, definição de responsáveis, conta institucional, contrato/viabilidade de pagamentos; decisões registadas |
| F1 | Repositório, ADRs, ambientes, CI, Keycloak, PostgreSQL, migrações, autorização e auditoria; testes básicos passam |
| F2 | Website, doação pontual, sandbox, webhook/inbox/outbox, recibos; AC-001 a AC-011 e AC-028 demonstrados |
| F3 | Ledger, fundos, reconciliação, reservas, despesas, aprovações, desembolsos, devoluções; invariantes e testes de concorrência aprovados |
| F4 | Beneficiários, triagem, avaliação, decisão, recursos, campanhas, fornecedores e entregas; testes de autorização/privacidade aprovados |
| F5 | Transparência, relatórios, reclamações, alertas, acessibilidade, observabilidade e segurança; indicadores correspondem ao ledger |
| F6 | Homologação independente, restauro, carga, integração bancária real autorizada e piloto controlado; gates G0–G6 |
| F7 | Escala nacional, recorrência suportada, parceiros, voluntariado, stock, logística, relatórios provinciais |
| F8 | Aplicação móvel, internacionalização e IA de apoio não decisório, sujeitos a nova avaliação |

## Backlog inicial
- F1-01 scaffold e build reproduzível; F1-02 migrações; F1-03 identidade/MFA/RBAC; F1-04 audit log; F1-05 CI/observabilidade.
- F2-01 UI pública; F2-02 intenções e idempotência; F2-03 provider adapter sandbox; F2-04 inbox/webhook; F2-05 recibos e estado; F2-06 simulador.
- F3-01 ledger e fiscal periods; F3-02 liquidações/extractos; F3-03 reconciliação; F3-04 fundos/restrições; F3-05 reservas concorrentes; F3-06 matriz de aprovação; F3-07 desembolso; F3-08 devoluções/disputas; F3-09 fecho mensal.
- F4-01 cadastro e pedidos; F4-02 documentos privados; F4-03 triagem e avaliação; F4-04 revisão/recurso; F4-05 campanha e termos; F4-06 fornecedor; F4-07 evidência de assistência.
- F5-01 snapshot público; F5-02 relatórios versionados; F5-03 reclamação e risco; F5-04 notificações; F5-05 hardening; F5-06 QA móvel e acessibilidade; F5-07 runbooks.

## Definition of Done por tarefa
Código executável; requisito/regra referenciado; migração quando aplicável; testes de sucesso, falha e autorização; revisão de segurança; documentação OpenAPI/ADR; nenhuma credencial; evidência de execução; limitações reportadas. Testes não executados devem estar marcados NOT RUN. Nenhum TODO crítico disfarçado como concluído.

## Decisões pendentes (não assumir)
| ID | Decisão | Responsável proposto | Bloqueio |
|---|---|---|---|
| D-01 | Forma jurídica, estatutos e nome legal | Jurídico/fundadores | Produção |
| D-02 | Banco, prestador, contrato, mínimo, taxas e liquidação | Financeiro | Dinheiro real |
| D-03 | Percentagens 85/10/5 e política de excedentes | Conselho | Alocação real |
| D-04 | Matriz de aprovação e órgãos competentes | Conselho/financeiro | Desembolsos reais |
| D-05 | Critérios sociais, prazos, documentação e áreas piloto | Equipa social | Assistência real |
| D-06 | Bases legais, APD, retenção e alojamento | Jurídico/segurança | Dados reais |
| D-07 | Stack, hosting, orçamento, equipa, domínio e marca | Direcção/tecnologia | Planeamento/produção |
| D-08 | Política de devoluções, taxas e recibos fiscais | Jurídico/contabilidade | Arrecadação real |
| D-09 | Recorrência automática ou lembretes voluntários | Banco/produto | P1 |
| D-10 | Plano de contas, critérios de reconhecimento e fecho | Contabilista | Contabilidade real |
| D-11 | Limites de anonimato/identificação e donativos internacionais | Jurídico/banco | Funcionalidades respectivas |

Fases técnicas podem avançar com dados sintéticos e prestador simulado antes das decisões institucionais, mas sem activação real. Registar decisões em ADRs/configurações versionadas; não bloquear todo desenvolvimento por dependência externa, nem confundir mock com integração real.


---

# 12 — Prompt mestre para a IA de desenvolvimento

Assume o papel de arquitecto de software sénior, analista de negócios, engenheiro full-stack, especialista em segurança e QA. Vais implementar o projecto ATENDE segundo os documentos anexos. O ATENDE é uma plataforma de solidariedade em Angola baseada em microdonativos voluntários de referência de 100 Kz. Trata dinheiro e dados de pessoas vulneráveis: integridade financeira, privacidade, segurança e auditabilidade são requisitos bloqueadores.

## Instruções
1. Lê integralmente os documentos 00–12 antes de modificar código. Se estiveres num repositório existente, inventaria a estrutura, dependências, migrações, testes e funcionalidades reais; não destruas trabalho existente. Identifica conflitos entre especificações e implementação.
2. Produz uma matriz requisito → regra → módulo → endpoint → tabela → teste; identifica decisões pendentes e riscos; cria plano incremental conforme fases. Não inventes decisões institucionais, chaves bancárias, leis, capacidade de carga ou resultados de testes.
3. Utiliza a stack proposta (Next.js/TypeScript, Spring Boot, PostgreSQL, Keycloak, Redis, RabbitMQ, S3, Docker) salvo ADR aprovado. Confirma versões estáveis compatíveis; documenta comandos exactos e variáveis de ambiente sem segredos.
4. Implementa primeiro os fundamentos e P0. Não avances para lançamento sem gates. Mantém autorização no servidor, segregação de funções, ledger de partidas dobradas, idempotência, reconciliação, bloqueio de saldo e protecção de dados. Valores monetários exactos em cêntimos. Não uses float, edição de saldo, delete de ledger, confirmação por callback de browser nem mock em produção.
5. Para pagamentos, cria interface PaymentProvider e simulador somente dev/test. Integração real depende de documentação oficial, contrato e credenciais fornecidas de forma segura. Não assumas suporte à recorrência nem inventes endpoints de EMIS/ProxyPay. Não publiques nem recebas dinheiro real sem autorização expressa e homologação.
6. Implementa UI mobile-first, português de Angola, acessibilidade, estados vazios/erro/loading, transparência com dados reconciliados e sem estatísticas fictícias. Respeita anonimato público e dignidade. Não exponhas documentos, saúde ou identidade de menores.
7. Por fase, entrega código, migrações, testes, OpenAPI actualizado, evidência de comandos executados, actualização da matriz e relatório de pendências. Executa lint, build, testes unitários, integração PostgreSQL, E2E, análise de segurança e testes negativos conforme aplicável. Se não puderes executar, escreve NOT RUN com motivo. Não declares sucesso sem evidência.
8. Não faças deploy, alterações destrutivas, operações bancárias, cobranças ou movimentações de fundos sem instrução explícita e gates cumpridos. Mantém produção desactivada por defeito. Não solicites dados pessoais reais para testes.

## Primeira resposta esperada da IA
- Resumo do produto e limites; inventário do repositório se disponível.
- Decisões e riscos pendentes, com indicação do que bloqueia produção versus desenvolvimento.
- Arquitectura e estrutura de pastas; matriz de rastreabilidade inicial; plano de fases com critérios objectivos.
- Executa F1 se o ambiente permitir e se a instrução do utilizador autorizar desenvolvimento; caso contrário, entrega plano e scaffolding proposto. Reporta ficheiros alterados, comandos, resultados e próximo passo. Não respondas apenas com promessas ou mockups.

## Formato de relatório por fase
```
FASE: F1
ESTADO: PASS / PARTIAL / FAIL / NOT RUN
REQUISITOS: IDs
FICHEIROS: caminhos reais
MIGRAÇÕES: versões
TESTES: comando + resultado + evidência
SEGURANÇA: controlos verificados
PENDÊNCIAS: decisões e blockers
HOMOLOGAÇÃO: GO/NO-GO da fase; produção permanece NO-GO até G0–G6
```
