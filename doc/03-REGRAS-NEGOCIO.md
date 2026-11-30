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
