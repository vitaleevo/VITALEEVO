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
