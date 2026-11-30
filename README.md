# ATENDE

Fundação tecnológica da plataforma de solidariedade proposta para Angola. A F1 prepara identidade, autorização, auditoria, PostgreSQL e verificação contínua. Consulte a [análise](docs/analise-e-fases.md), a [matriz de rastreabilidade](docs/rastreabilidade.md), a [decisão de arquitectura](docs/adr/0001-foundation.md) e o [registo da fase](docs/evidencias/f1.md).

## Estrutura

| Directório | Conteúdo |
|---|---|
| [doc](doc/00-README.md) | Especificação oficial proposta, capítulos 00–12 |
| [apps/api](apps/api/pom.xml) | Java 25, Spring Boot, Flyway, identidade, auditoria e testes PostgreSQL |
| [apps/web](apps/web/package.json) | Next.js, TypeScript, Tailwind e testes Playwright |
| [infra](infra/docker/compose.yml) | PostgreSQL e Keycloak locais, com bases e credenciais distintas |
| [docs](docs/analise-e-fases.md) | Análise, ADR, matriz, OpenAPI e evidências |

## Executar localmente

Instale Git, Java 25, Node.js 26.13.1 e Docker com Compose v2. O Maven Wrapper fixa o Maven 3.9.16. Execute a partir da raiz.

```sh
node scripts/init-local-env.mjs
docker compose --env-file .env -f infra/docker/compose.yml up -d
```

Compile o backend com `mvnw.cmd` no PowerShell ou `bash ./mvnw` no Linux. No PowerShell, execute os seguintes comandos.

```powershell
.\mvnw.cmd -B -ntp -f apps/api/pom.xml package
node --env-file=.env scripts/run-local-api.mjs
```

Inicie o frontend noutro terminal.

```sh
npm --prefix apps/web ci
npm --prefix apps/web run dev
```

- Website local em [127.0.0.1:3000](http://127.0.0.1:3000).
- API pronta quando a [sonda readiness](http://127.0.0.1:8080/actuator/health/readiness) devolve `UP`.
- Administração [Keycloak](http://localhost:8180/admin/) com as credenciais de desenvolvimento geradas em `.env`.
- A API e o Compose desta fase usam apenas dados sintéticos locais. O backend valida o perfil de execução antes de arrancar. Parar a infraestrutura com `docker compose --env-file .env -f infra/docker/compose.yml stop` conserva as bases locais.

Ao alterar a porta do Keycloak local, actualize também `ATENDE_OIDC_ISSUER` e `ATENDE_OIDC_JWKS`. Ao alterar a porta da base, actualize `ATENDE_DB_URL`. As palavras-passe geradas são usadas na inicialização do volume PostgreSQL e do administrador temporário do Keycloak.

## Verificar

```powershell
.\mvnw.cmd -B -ntp -f apps/api/pom.xml verify
npm --prefix apps/web run lint -- --max-warnings=0
npm --prefix apps/web run build
npm --prefix apps/web run typecheck
npm --prefix apps/web exec -- playwright install chromium
npm --prefix apps/web run test:e2e
npm --prefix apps/web audit --audit-level=high
node scripts/verificar-tamanho-codigo.mjs
node scripts/check-traceability.mjs
npx --yes @redocly/cli@2.84.0 lint
```

`verify` executa testes unitários e de integração com Testcontainers. Quando houver uma instância PostgreSQL **descartável** na máquina e sem Docker, aplique a inicialização de [infra/docker/init-postgres.sql](infra/docker/init-postgres.sql) e configure `ATENDE_IT_DB_URL`, `ATENDE_IT_RUNTIME_PASSWORD` e `ATENDE_IT_MIGRATOR_PASSWORD`. A URL de testes admite unicamente `jdbc:postgresql://127.0.0.1:<porta>/atende`.

### Testar o login real com MFA

Crie no realm `atende-local` um utilizador sintético com palavra-passe permanente e TOTP configurado. O cliente `atende-local` usa Authorization Code com PKCE e callback local. Obtenha o UUID do utilizador no Keycloak e aplique o [script de concessão local](infra/docker/provision-local-auditor.sql) com a credencial de migração, depois de a API aplicar V1. No PowerShell, com o Compose local:

```powershell
Get-Content -Raw infra/docker/provision-local-auditor.sql |
  docker compose --env-file .env -f infra/docker/compose.yml exec -T postgres psql -U atende_migrator -d atende -v "oidc_subject=<UUID>"
```

Com o Keycloak e a API nos endereços de referência, pare o servidor de desenvolvimento do frontend e mantenha a compilação web disponível. Para ligar o teste adicional, coloque no ambiente `ATENDE_E2E_KEYCLOAK=1`, `ATENDE_E2E_USERNAME`, `ATENDE_E2E_USER_PASSWORD` e `ATENDE_E2E_TOTP_BASE32`. Use somente credenciais temporárias de teste e mantenha-as fora do Git. Execute `npm --prefix apps/web run test:e2e -- --project=keycloak`.

O contrato dos endpoints entregues está no [OpenAPI da fundação](docs/openapi/foundation.yml). Os gates e as decisões institucionais constam do [roadmap oficial](doc/11-ROADMAP.md).
