package ao.atende;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JOSEObjectType;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.gen.RSAKeyGenerator;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

final class EmissorDeTokensDeTeste {

    private static final String ID_CHAVE = "atende-test";
    private static final String DESTINATARIO = "atende-api";
    private static final String CAMINHO_EMISSOR = "/test";
    private static final String CAMINHO_CHAVES = "/keys";

    private final RSAKey chave = gerarChave();
    private final HttpServer servidor = iniciarServidor();

    String emissor() {
        return "http://127.0.0.1:" + servidor.getAddress().getPort() + CAMINHO_EMISSOR;
    }

    String urlChaves() {
        return emissor() + CAMINHO_CHAVES;
    }

    String emitir(UUID titular, String nivel) throws JOSEException {
        return emitir(titular, nivel, DESTINATARIO, emissor(), chave, 120);
    }

    String emitir(UUID titular, String nivel, String destinatario, String emissor, long validadeEmSegundos)
            throws JOSEException {
        return emitir(titular, nivel, destinatario, emissor, chave, validadeEmSegundos);
    }

    // Mantém o identificador da chave para isolar a validação da assinatura.
    String emitirComOutraChave(UUID titular, String nivel) throws JOSEException {
        return emitir(titular, nivel, DESTINATARIO, emissor(), gerarChave(), 120);
    }

    void encerrar() {
        servidor.stop(0);
    }

    private static String emitir(UUID titular, String nivel, String destinatario, String emissor,
                                  RSAKey chaveAssinatura, long validadeEmSegundos) throws JOSEException {
        var agora = Instant.now();
        var cabecalho = new JWSHeader.Builder(JWSAlgorithm.RS256).keyID(chaveAssinatura.getKeyID())
                .type(JOSEObjectType.JWT).build();
        var declaracoes = new JWTClaimsSet.Builder().subject(titular.toString()).issuer(emissor).audience(destinatario)
                .issueTime(Date.from(agora.minusSeconds(300)))
                .expirationTime(Date.from(agora.plusSeconds(validadeEmSegundos)))
                .claim("typ", "Bearer").claim("acr", nivel).build();

        var token = new SignedJWT(cabecalho, declaracoes);
        token.sign(new RSASSASigner(chaveAssinatura));
        return token.serialize();
    }

    private static RSAKey gerarChave() {
        try {
            return new RSAKeyGenerator(2048).keyID(ID_CHAVE).generate();
        } catch (JOSEException erro) {
            throw new IllegalStateException(erro);
        }
    }

    private HttpServer iniciarServidor() {
        try {
            var servidorLocal = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            var chavesPublicas = new JWKSet(chave.toPublicJWK()).toString().getBytes(StandardCharsets.UTF_8);
            servidorLocal.createContext(CAMINHO_EMISSOR + CAMINHO_CHAVES, pedido -> {
                pedido.getResponseHeaders().set("Content-Type", "application/json");
                pedido.sendResponseHeaders(200, chavesPublicas.length);
                try (var resposta = pedido.getResponseBody()) {
                    resposta.write(chavesPublicas);
                }
            });
            servidorLocal.start();
            return servidorLocal;
        } catch (IOException erro) {
            throw new IllegalStateException(erro);
        }
    }
}
