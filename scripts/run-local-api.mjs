import { spawn } from "node:child_process";
import { fileURLToPath } from "node:url";

const root = new URL("../", import.meta.url);
const api = fileURLToPath(new URL("apps/api/target/atende-api-0.1.0-SNAPSHOT.jar", root));
const processApi = spawn("java", ["-jar", api], { stdio: "inherit" });
processApi.on("error", (error) => {
  console.error(error.message);
  process.exitCode = 1;
});
processApi.on("exit", (code) => {
  process.exitCode = code ?? 1;
});
