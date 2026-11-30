\set ON_ERROR_STOP on

BEGIN;
INSERT INTO atende.users (oidc_subject)
VALUES (:'oidc_subject'::uuid)
ON CONFLICT (oidc_subject) DO NOTHING;

INSERT INTO atende.user_roles (user_id, role_code, territory_code)
SELECT id, 'AUDITOR', NULL FROM atende.users WHERE oidc_subject = :'oidc_subject'::uuid
ON CONFLICT (user_id, role_code, territory_code) DO NOTHING;
COMMIT;
