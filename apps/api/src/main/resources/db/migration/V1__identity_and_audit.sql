CREATE TABLE atende.users (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    oidc_subject uuid NOT NULL UNIQUE,
    enabled boolean NOT NULL DEFAULT true,
    created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE atende.roles (
    code text PRIMARY KEY CHECK (code ~ '^[A-Z][A-Z_]{1,39}$')
);

CREATE TABLE atende.territories (
    code text PRIMARY KEY,
    title text NOT NULL
);

CREATE TABLE atende.user_roles (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id uuid NOT NULL REFERENCES atende.users(id),
    role_code text NOT NULL REFERENCES atende.roles(code),
    territory_code text REFERENCES atende.territories(code),
    granted_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE NULLS NOT DISTINCT (user_id, role_code, territory_code)
);

INSERT INTO atende.roles (code) VALUES ('AUDITOR');

CREATE TABLE atende.audit_logs (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    actor_id uuid REFERENCES atende.users(id),
    action text NOT NULL CHECK (action ~ '^[A-Z][A-Z_]{1,63}$'),
    resource_type text NOT NULL CHECK (resource_type ~ '^[A-Z][A-Z_]{1,39}$'),
    resource_id uuid,
    occurred_at timestamptz NOT NULL DEFAULT statement_timestamp(),
    correlation_id uuid NOT NULL,
    outcome text NOT NULL CHECK (outcome IN ('ALLOWED', 'DENIED'))
);

CREATE INDEX audit_logs_timeline ON atende.audit_logs (occurred_at DESC, id DESC);
CREATE INDEX audit_logs_correlation ON atende.audit_logs (correlation_id);

CREATE FUNCTION atende.reject_audit_rewrite() RETURNS trigger LANGUAGE plpgsql AS $$
BEGIN
    RAISE EXCEPTION 'Os registos de auditoria são imutáveis.' USING ERRCODE = '55000';
END;
$$;

CREATE TRIGGER audit_logs_immutable
BEFORE UPDATE OR DELETE OR TRUNCATE ON atende.audit_logs
FOR EACH STATEMENT EXECUTE FUNCTION atende.reject_audit_rewrite();

REVOKE ALL ON SCHEMA atende FROM PUBLIC;
GRANT USAGE ON SCHEMA atende TO atende_runtime;
GRANT SELECT ON atende.users, atende.user_roles, atende.audit_logs TO atende_runtime;
GRANT INSERT (actor_id, action, resource_type, resource_id, correlation_id, outcome)
    ON atende.audit_logs TO atende_runtime;
