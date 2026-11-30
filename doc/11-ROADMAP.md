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
