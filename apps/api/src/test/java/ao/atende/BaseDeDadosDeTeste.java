package ao.atende;

import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.MountableFile;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.UUID;

record BaseDeDadosDeTeste(String url, String senhaExecucao, String senhaMigracao, PostgreSQLContainer contentor) {

    static BaseDeDadosDeTeste iniciar() {
        String urlExterna = System.getenv("ATENDE_IT_DB_URL");
        if (urlExterna != null) {
            if (!urlExterna.matches("jdbc:postgresql://127\\.0\\.0\\.1:[0-9]+/atende")) {
                throw new IllegalArgumentException("Os testes externos exigem uma base descartável no host local.");
            }
            return new BaseDeDadosDeTeste(urlExterna, lerVariavelObrigatoria("ATENDE_IT_RUNTIME_PASSWORD"),
                    lerVariavelObrigatoria("ATENDE_IT_MIGRATOR_PASSWORD"), null);
        }

        String senhaAdmin = UUID.randomUUID().toString();
        String senhaExecucao = UUID.randomUUID().toString();
        String senhaMigracao = UUID.randomUUID().toString();
        var postgres = new PostgreSQLContainer("postgres:17.12-bookworm")
                .withDatabaseName("postgres").withUsername("postgres").withPassword(senhaAdmin)
                .withEnv("ATENDE_DB_MIGRATOR_PASSWORD", senhaMigracao)
                .withEnv("ATENDE_DB_RUNTIME_PASSWORD", senhaExecucao)
                .withEnv("ATENDE_KEYCLOAK_DB_PASSWORD", UUID.randomUUID().toString())
                .withCopyFileToContainer(MountableFile.forHostPath(
                        Path.of("../../infra/docker/init-postgres.sql").toAbsolutePath().normalize()),
                        "/docker-entrypoint-initdb.d/10-atende.sql");
        postgres.start();
        String url = postgres.getJdbcUrl().replace("/postgres?", "/atende?").replaceAll("/postgres$", "/atende");
        return new BaseDeDadosDeTeste(url, senhaExecucao, senhaMigracao, postgres);
    }

    Connection abrirComoMigrador() throws SQLException {
        return DriverManager.getConnection(url, "atende_migrator", senhaMigracao);
    }

    Connection abrirComoExecutor() throws SQLException {
        return DriverManager.getConnection(url, "atende_runtime", senhaExecucao);
    }

    void encerrar() {
        if (contentor != null) {
            contentor.stop();
        }
    }

    private static String lerVariavelObrigatoria(String variavel) {
        String valor = System.getenv(variavel);
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Falta " + variavel + " para a base de testes.");
        }
        return valor;
    }
}
