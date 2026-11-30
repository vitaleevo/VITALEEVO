\getenv migrator_password ATENDE_DB_MIGRATOR_PASSWORD
\getenv runtime_password ATENDE_DB_RUNTIME_PASSWORD
\getenv keycloak_password ATENDE_KEYCLOAK_DB_PASSWORD

CREATE ROLE atende_migrator LOGIN PASSWORD :'migrator_password';
CREATE ROLE atende_runtime LOGIN PASSWORD :'runtime_password';
CREATE ROLE atende_keycloak LOGIN PASSWORD :'keycloak_password';

CREATE DATABASE atende OWNER atende_migrator;
CREATE DATABASE atende_keycloak OWNER atende_keycloak;

REVOKE CONNECT ON DATABASE atende FROM PUBLIC;
GRANT CONNECT ON DATABASE atende TO atende_runtime;
REVOKE CONNECT ON DATABASE atende_keycloak FROM PUBLIC;
