import { execFileSync } from "node:child_process";
import { existsSync, readFileSync } from "node:fs";
import { extname, join } from "node:path";
import { fileURLToPath } from "node:url";

const limite = 250;
const raiz = fileURLToPath(new URL("../", import.meta.url));
const extensoes = new Set([
  ".java", ".js", ".jsx", ".ts", ".tsx", ".mjs", ".cjs", ".css", ".scss", ".sql", ".sh", ".ps1", ".cmd", ".py", ".html",
]);
const ficheirosGerados = new Set(["mvnw.cmd", "next-env.d.ts"]);
const caminhos = execFileSync("git", ["ls-files", "-z", "--cached", "--others", "--exclude-standard"], {
  cwd: raiz,
  encoding: "utf8",
}).split("\0");

function contarLinhas(conteudo) {
  if (conteudo === "") return 0;
  const linhas = conteudo.split(/\r\n|\n|\r/);
  return linhas.at(-1) === "" ? linhas.length - 1 : linhas.length;
}

let verificados = 0;
for (const relativo of new Set(caminhos)) {
  if (!extensoes.has(extname(relativo)) || ficheirosGerados.has(relativo)) continue;
  const ficheiro = join(raiz, relativo);
  if (!existsSync(ficheiro)) continue;

  verificados += 1;
  const total = contarLinhas(readFileSync(ficheiro, "utf8"));
  if (total > limite) {
    console.error(`${relativo}: ${total} linhas (limite: ${limite}).`);
    process.exitCode = 1;
  }
}

if (!process.exitCode) {
  console.log(`${verificados} ficheiros de código respeitam o limite de ${limite} linhas.`);
}
