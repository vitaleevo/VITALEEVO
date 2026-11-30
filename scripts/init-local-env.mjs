import { randomBytes } from "node:crypto";
import { readFileSync, writeFileSync } from "node:fs";

const root = new URL("../", import.meta.url);
const variables = new Set([
  "ATENDE_DB_ADMIN_PASSWORD", "ATENDE_DB_MIGRATOR_PASSWORD", "ATENDE_DB_RUNTIME_PASSWORD",
  "ATENDE_KEYCLOAK_DB_PASSWORD", "KC_BOOTSTRAP_ADMIN_PASSWORD",
]);
const example = readFileSync(new URL(".env.example", root), "utf8");
const environment = example.replace(/^([A-Z_]+)=$/gm, (entry, name) =>
  variables.has(name) ? `${name}=${randomBytes(24).toString("base64url")}` : entry);
try {
  writeFileSync(new URL(".env", root), environment, { encoding: "utf8", flag: "wx", mode: 0o600 });
  console.log("Configuração local criada em .env.");
} catch (error) {
  if (error.code !== "EEXIST") throw error;
  console.log("Configuração local existente em .env.");
}
