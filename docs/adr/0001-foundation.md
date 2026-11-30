# ADR 0001 — Fundação local do monólito modular

**Estado** — Adoptada para F1. D-07 e G0 continuam sujeitos à aprovação institucional.

O repositório mantém o frontend Next.js com TypeScript e o backend Java 25 com Spring Boot 4.1.3. A aplicação e o Keycloak 26.8.2 usam bases independentes no PostgreSQL 17.12. O Flyway executa migrações com uma credencial distinta da credencial de execução. O PostgreSQL será a fonte de verdade para os invariantes de saldo e de contabilidade quando os módulos financeiros forem introduzidos. [Spring Boot](https://docs.spring.io/spring-boot/4.1/system-requirements.html) · [Next.js](https://nextjs.org/docs/app/getting-started/installation) · [Keycloak](https://www.keycloak.org/downloads) · [PostgreSQL](https://www.postgresql.org/support/versioning/)

## Identidade e auditoria

O Keycloak local usa Authorization Code com PKCE, assinatura RS256 e uma escala em que 1 representa senha e 2 representa senha com TOTP. O acesso à auditoria combina o nível 2 do token, o emissor e destinatário esperados, um utilizador local activo e a função global AUDITOR. O vínculo territorial está modelado. O significado dos âmbitos futuros fica no módulo proprietário do recurso, com recusa por defeito. A gestão e revisão independente de mudanças de privilégios serão ligadas aos fluxos administrativos a partir dos seus casos de uso.

O acesso autenticado ao trilho gera um evento de auditoria de leitura permitida ou recusada com identificador de correlação. A auditoria guarda identificadores internos, finalidade técnica e resultado. A credencial de execução pode consultar e acrescentar registos através do serviço. Alterações a registos existentes são rejeitadas por PostgreSQL. O privilégio de alteração do esquema pertence à credencial de migração. Exportação independente, retenção aprovada e detecção externa de adulteração permanecem pendentes.

## Ambientes e capacidade

A API da F1 admite os perfis local e test. Os serviços locais escutam em loopback. O Compose local inicia PostgreSQL e Keycloak. Redis, RabbitMQ, armazenamento compatível com S3 e o envio de mensagens entram à medida que os módulos consumidores são introduzidos. Ambientes com TLS, gestão segregada de segredos e armazenamento de auditoria independente dependem do alojamento a aprovar.

A paginação de auditoria usa cursor e índice composto. O estado de identidade vive em PostgreSQL e o backend HTTP pode ser replicado depois de configurados o alojamento e o balanceamento. A especificação prevê validação inicial com 100 mil contas, um milhão de pagamentos e 50 pedidos por segundo. A meta de cinco milhões de contas requer dados representativos, ensaios de concorrência e medições de latência, recuperação e contenção na base de dados. [Metas e critérios](../../doc/05-ARQUITECTURA.md)
