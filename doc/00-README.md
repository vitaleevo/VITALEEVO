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
