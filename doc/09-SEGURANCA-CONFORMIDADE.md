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
