import { readFileSync } from "node:fs";

const root = new URL("../", import.meta.url);
const read = (path) => readFileSync(new URL(path, root), "utf8");
const sources = [
  "02-REQUISITOS", "03-REGRAS-NEGOCIO", "04-FINANCEIRO-PAGAMENTOS",
  "05-ARQUITECTURA", "09-SEGURANCA-CONFORMIDADE", "10-TESTES-HOMOLOGACAO",
];
const expected = new Set(sources.flatMap((name) => Array.from(read(`doc/${name}.md`)
  .matchAll(/^(?:\|\s*((?:RF|RN|RNF|SEC|AC)-\d{3})\s*\||\s*(FIN-\d{3}):)/gm),
  ([, row, financial]) => row ?? financial)));
const matrix = read("docs/rastreabilidade.md");
const rows = Array.from(matrix.matchAll(/^\|\s*((?:RF|RN|RNF|FIN|SEC|AC)-\d{3})\s*\|/gm),
  ([, id]) => id);
const actual = new Set(rows);
const missing = [...expected].filter((id) => !actual.has(id));
const unexpected = [...actual].filter((id) => !expected.has(id));
const duplicates = rows.filter((id, index) => rows.indexOf(id) !== index);
if (missing.length || unexpected.length || duplicates.length) {
  console.error({ missing, unexpected, duplicates });
  process.exitCode = 1;
} else {
  console.log(`${actual.size} identificadores únicos da especificação constam na matriz.`);
}
