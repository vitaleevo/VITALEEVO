#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "${BASH_SOURCE[0]}")/.."

projeto="atende-ci-${GITHUB_RUN_ID:-$$}-${GITHUB_RUN_ATTEMPT:-1}"
composicao=(docker compose --project-name "$projeto" --env-file .env -f infra/docker/compose.yml)

encerrar_servicos() {
    local estado=$?
    if (( estado != 0 )); then
        "${composicao[@]}" logs --no-color --tail=60 >&2 || true
    fi
    "${composicao[@]}" down --volumes
    return "$estado"
}
trap encerrar_servicos EXIT

"${composicao[@]}" up --detach --wait --wait-timeout 180

utilizador=$("${composicao[@]}" exec -T postgres sh -ec '
    PGPASSWORD="$ATENDE_DB_RUNTIME_PASSWORD"         psql -h 127.0.0.1 -U atende_runtime -d atende -Atc "SELECT current_user"
')
test "$utilizador" = atende_runtime
echo "PostgreSQL aceitou a credencial de execução do ATENDE."

emissor=http://localhost:8180/realms/atende-local
curl --fail --silent --show-error --retry 90 --retry-delay 3 --retry-max-time 300 \
    --retry-all-errors "$emissor/.well-known/openid-configuration" |
    node -e '
        const fs = require("node:fs");
        const descoberta = JSON.parse(fs.readFileSync(0, "utf8"));
        const emissor = process.argv[1];
        if (descoberta.issuer !== emissor ||
            descoberta.jwks_uri !== emissor + "/protocol/openid-connect/certs") {
            throw new Error("Configuração OIDC incompatível com o realm esperado.");
        }
    ' "$emissor"

curl --fail --silent --show-error "$emissor/protocol/openid-connect/certs" |
    node -e '
        const fs = require("node:fs");
        const { keys: chaves } = JSON.parse(fs.readFileSync(0, "utf8"));
        if (!chaves?.some((chave) => chave.alg === "RS256" && chave.use === "sig")) {
            throw new Error("A chave de assinatura RS256 do realm está indisponível.");
        }
    '

echo "Keycloak publicou o emissor e a chave RS256 do realm atende-local."
