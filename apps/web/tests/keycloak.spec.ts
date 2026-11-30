import { createHash, createHmac, randomBytes } from "node:crypto";
import { expect, test, type Browser } from "@playwright/test";

const issuer = "http://localhost:8180/realms/atende-local";
const redirect = "http://127.0.0.1:3000/";
const clientId = "atende-local";
const audit = "http://127.0.0.1:8080/api/v1/admin/audit-logs";

function required(name: string) {
  const value = process.env[name];
  if (!value) throw new Error(`Falta ${name} para o teste local do Keycloak.`);
  return value;
}

function getTotp(secret: string) {
  const alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";
  const bytes: number[] = [];
  let bits = 0;
  let accumulator = 0;
  for (const character of secret.replace(/\s/g, "").toUpperCase().replace(/=+$/, "")) {
    const value = alphabet.indexOf(character);
    if (value < 0) throw new Error("Formato da semente de teste inválido.");
    accumulator = (accumulator << 5) | value;
    bits += 5;
    if (bits >= 8) {
      bits -= 8;
      bytes.push((accumulator >>> bits) & 0xff);
    }
  }
  const counter = Buffer.alloc(8);
  counter.writeBigUInt64BE(BigInt(Math.floor(Date.now() / 30_000)));
  const digest = createHmac("sha1", Buffer.from(bytes)).update(counter).digest();
  const offset = digest[digest.length - 1] & 0xf;
  return String((digest.readUInt32BE(offset) & 0x7fffffff) % 1_000_000).padStart(6, "0");
}

async function signIn(browser: Browser, acr: "1" | "2") {
  const context = await browser.newContext();
  try {
    const page = await context.newPage();
    const verifier = randomBytes(32).toString("base64url");
    const state = randomBytes(24).toString("base64url");
    const authorization = new URL(issuer + "/protocol/openid-connect/auth");
    authorization.search = new URLSearchParams({
      client_id: clientId, redirect_uri: redirect, response_type: "code",
      scope: "openid", acr_values: acr, state, code_challenge_method: "S256",
      code_challenge: createHash("sha256").update(verifier).digest("base64url"),
    }).toString();
    await page.route("http://127.0.0.1:3000/**", (route) => route.fulfill({
      status: 200, contentType: "text/plain", body: "Callback de teste local",
    }));
    await page.goto(authorization.toString());
    await page.locator("#username").fill(required("ATENDE_E2E_USERNAME"));
    await page.locator("#password").fill(required("ATENDE_E2E_USER_PASSWORD"));
    await page.locator("#kc-login").click();
    if (acr === "2") {
      const otp = page.locator("#otp");
      await otp.fill(getTotp(required("ATENDE_E2E_TOTP_BASE32")));
      await page.locator("#kc-login").click();
    }
    await page.waitForURL((url) => url.origin === new URL(redirect).origin && url.searchParams.has("code"));
    const callback = new URL(page.url());
    if (callback.searchParams.get("state") !== state) throw new Error("Estado OAuth inesperado.");
    const result = await fetch(issuer + "/protocol/openid-connect/token", {
      method: "POST",
      body: new URLSearchParams({
        client_id: clientId, grant_type: "authorization_code", redirect_uri: redirect,
        code: callback.searchParams.get("code")!, code_verifier: verifier,
      }),
    });
    expect(result.status).toBe(200);
    const tokens = await result.json() as { access_token: string; id_token: string };
    const claims = JSON.parse(Buffer.from(tokens.access_token.split(".")[1], "base64url").toString()) as { acr: string };
    expect(claims.acr).toBe(acr);
    return tokens;
  } finally {
    await context.close();
  }
}

test("exige MFA do Keycloak para consultar a auditoria", async ({ browser, request }) => {
  const passwordOnly = await signIn(browser, "1");
  const denied = await request.get(audit, { headers: { Authorization: "Bearer " + passwordOnly.access_token } });
  expect(denied.status()).toBe(403);

  const mfa = await signIn(browser, "2");
  const allowed = await request.get(audit, { headers: { Authorization: "Bearer " + mfa.access_token } });
  expect(allowed.status()).toBe(200);
  expect(allowed.headers()["cache-control"]).toBe("no-store");
  const idToken = await request.get(audit, { headers: { Authorization: "Bearer " + mfa.id_token } });
  expect(idToken.status()).toBe(401);
});
