package ao.atende;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import tools.jackson.databind.json.JsonMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.Duration;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FoundationIT {

    private static final String AUDIT = "/api/v1/admin/audit-logs";
    private static final JsonMapper JSON = JsonMapper.builder().build();
    private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
    private static final BaseDeDadosDeTeste BASE_DE_DADOS = BaseDeDadosDeTeste.iniciar();
    private static final EmissorDeTokensDeTeste EMISSOR = new EmissorDeTokensDeTeste();

    @LocalServerPort
    int port;

    @DynamicPropertySource
    static void configure(DynamicPropertyRegistry properties) {
        properties.add("spring.datasource.url", BASE_DE_DADOS::url);
        properties.add("spring.datasource.password", BASE_DE_DADOS::senhaExecucao);
        properties.add("spring.flyway.url", BASE_DE_DADOS::url);
        properties.add("spring.flyway.password", BASE_DE_DADOS::senhaMigracao);
        properties.add("spring.security.oauth2.resourceserver.jwt.issuer-uri", EMISSOR::emissor);
        properties.add("spring.security.oauth2.resourceserver.jwt.jwk-set-uri", EMISSOR::urlChaves);
    }

    @AfterAll
    static void stop() {
        EMISSOR.encerrar();
        BASE_DE_DADOS.encerrar();
    }

    @Test
    void exposesOnlySanitizedHealthProbes() throws Exception {
        for (String name : new String[]{"liveness", "readiness"}) {
            var res = get("/actuator/health/" + name, null);
            assertThat(res.statusCode()).isEqualTo(200);
            assertThat(JSON.readTree(res.body()).get("status").asString()).isEqualTo("UP");
            assertThat(res.body()).doesNotContain("components", "PostgreSQL");
        }
        assertThat(get("/actuator/health", null).statusCode()).isEqualTo(401);
    }

    @Test
    void rejectsMissingOrInvalidBearerCredentials() throws Exception {
        UUID subject = UUID.randomUUID();
        var absent = get(AUDIT, null);
        assertThat(absent.statusCode()).isEqualTo(401);
        assertThat(absent.headers().firstValue("www-authenticate")).hasValue("Bearer");
        assertThat(absent.headers().firstValue("content-type")).hasValue("application/problem+json");
        assertThat(JSON.readTree(absent.body()).get("code").asString()).isEqualTo("AUTHENTICATION_REQUIRED");
        assertThat(JSON.readTree(absent.body()).get("traceId").asString()).isEqualTo(correlation(absent).toString());

        for (String token : new String[]{
                EMISSOR.emitir(subject, "2", "other-api", EMISSOR.emissor(), 120),
                EMISSOR.emitir(subject, "2", "atende-api", EMISSOR.emissor() + "/wrong", 120),
                EMISSOR.emitirComOutraChave(subject, "2"),
                EMISSOR.emitir(subject, "2", "atende-api", EMISSOR.emissor(), -240)}) {
            assertThat(get(AUDIT, token).statusCode()).isEqualTo(401);
        }
    }

    @Test
    void requiresMfaAndGlobalGrantAndRevokesAccessWithExistingToken() throws Exception {
        UUID auditor = provision(true, null);
        UUID scoped = provision(true, "F1-TEST");
        UUID ordinary = provision(false, null);
        var denied = get(AUDIT, EMISSOR.emitir(auditor, "1"));
        assertThat(denied.statusCode()).isEqualTo(403);
        assertAudit(correlation(denied), "DENIED");
        assertThat(get(AUDIT, EMISSOR.emitir(scoped, "2")).statusCode()).isEqualTo(403);
        assertThat(get(AUDIT, EMISSOR.emitir(ordinary, "2")).statusCode()).isEqualTo(403);
        assertThat(get(AUDIT, EMISSOR.emitir(UUID.randomUUID(), "2")).statusCode()).isEqualTo(403);

        var valid = EMISSOR.emitir(auditor, "2");
        assertThat(get("/api/v1/donations", valid).statusCode()).isEqualTo(403);
        var allowed = get(AUDIT, valid);
        assertThat(allowed.statusCode()).isEqualTo(200);
        assertAudit(correlation(allowed), "ALLOWED");

        try (Connection db = BASE_DE_DADOS.abrirComoMigrador();
             var update = db.prepareStatement("UPDATE atende.users SET enabled = false WHERE oidc_subject = ?")) {
            update.setObject(1, auditor);
            assertThat(update.executeUpdate()).isEqualTo(1);
        }
        assertThat(get(AUDIT, valid).statusCode()).isEqualTo(403);
    }

    @Test
    void paginatesAuditWithStableKeysAndRejectsInvalidParameters() throws Exception {
        var valid = EMISSOR.emitir(provision(true, null), "2");
        get(AUDIT, valid);
        get(AUDIT, valid);

        var first = JSON.readTree(get(AUDIT + "?limit=1", valid).body());
        var second = JSON.readTree(get(AUDIT + "?limit=1&cursor=" + first.get("nextCursor").asString(), valid).body());
        assertThat(first.get("items").size()).isEqualTo(1);
        assertThat(second.get("items").size()).isEqualTo(1);
        assertThat(second.get("items").get(0).get("id").asString())
                .isNotEqualTo(first.get("items").get(0).get("id").asString());

        assertThat(get(AUDIT + "?cursor=invalid", valid).statusCode()).isEqualTo(400);
        assertThat(get(AUDIT + "?limit=101", valid).statusCode()).isEqualTo(400);
    }

    @Test
    void enforcesImmutableAuditAndLeastPrivilegeInPostgres() throws Exception {
        try (Connection db = BASE_DE_DADOS.abrirComoExecutor(); var sql = db.createStatement()) {
            for (String command : new String[]{
                    "UPDATE atende.users SET enabled = true",
                    "UPDATE atende.audit_logs SET outcome = 'ALLOWED'",
                    "DELETE FROM atende.audit_logs",
                    "TRUNCATE atende.audit_logs",
                    "CREATE TABLE atende.forbidden (id int)",
                    "INSERT INTO atende.audit_logs (id) VALUES (gen_random_uuid())"}) {
                assertThatThrownBy(() -> sql.execute(command)).isInstanceOfSatisfying(SQLException.class,
                        ex -> assertThat(ex.getSQLState()).isEqualTo("42501"));
            }
        }
        try (Connection db = BASE_DE_DADOS.abrirComoMigrador(); var sql = db.createStatement()) {
            for (String command : new String[]{
                    "UPDATE atende.audit_logs SET outcome = 'ALLOWED'",
                    "DELETE FROM atende.audit_logs",
                    "TRUNCATE atende.audit_logs"}) {
                assertThatThrownBy(() -> sql.execute(command)).isInstanceOfSatisfying(SQLException.class,
                        ex -> assertThat(ex.getSQLState()).isEqualTo("55000"));
            }
        }
    }

    private HttpResponse<String> get(String path, String token) throws Exception {
        var request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + path))
                .timeout(Duration.ofSeconds(8));
        if (token != null) {
            request.header("Authorization", "Bearer " + token);
        }
        return HTTP.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }

    private static UUID correlation(HttpResponse<?> response) {
        return UUID.fromString(response.headers().firstValue("X-Correlation-ID").orElseThrow());
    }

    private static UUID provision(boolean grant, String territory) throws SQLException {
        UUID subject = UUID.randomUUID();
        try (Connection db = BASE_DE_DADOS.abrirComoMigrador();
             var insert = db.prepareStatement("INSERT INTO atende.users (oidc_subject) VALUES (?) RETURNING id")) {
            insert.setObject(1, subject);
            try (var records = insert.executeQuery()) {
                records.next();
                if (grant) {
                    try (var scope = db.prepareStatement("""
                            INSERT INTO atende.territories (code, title) VALUES (?, 'Fixture') ON CONFLICT DO NOTHING
                            """);
                         var role = db.prepareStatement("""
                            INSERT INTO atende.user_roles (user_id, role_code, territory_code) VALUES (?, 'AUDITOR', ?)
                            """)) {
                        if (territory != null) {
                            scope.setString(1, territory);
                            scope.executeUpdate();
                        }
                        role.setObject(1, records.getObject("id", UUID.class));
                        role.setString(2, territory);
                        role.executeUpdate();
                    }
                }
            }
        }
        return subject;
    }

    private static void assertAudit(UUID correlationId, String outcome) throws SQLException {
        try (Connection db = BASE_DE_DADOS.abrirComoExecutor();
             var query = db.prepareStatement("""
                     SELECT outcome FROM atende.audit_logs WHERE correlation_id = ? AND action = 'AUDIT_LOG_READ'
                     """)) {
            query.setObject(1, correlationId);
            try (var rows = query.executeQuery()) {
                assertThat(rows.next()).isTrue();
                assertThat(rows.getString("outcome")).isEqualTo(outcome);
                assertThat(rows.next()).isFalse();
            }
        }
    }
}
