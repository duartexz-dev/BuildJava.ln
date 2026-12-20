import test from "node:test";
import assert from "node:assert/strict";
import { existsSync, readFileSync, readdirSync } from "node:fs";
import { fileURLToPath } from "node:url";
import path from "node:path";

const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), "..");

function collectJavaFiles(directory) {
  return readdirSync(directory, { withFileTypes: true }).flatMap((entry) => {
    const fullPath = path.join(directory, entry.name);
    if (entry.isDirectory()) return collectJavaFiles(fullPath);
    return entry.isFile() && entry.name.endsWith(".java") ? [fullPath] : [];
  });
}

test("Java sources do not retain the Portuguese identifiers and prompts audited in this pass", () => {
  const forbidden = [
    /\bestoque\b/i,
    /\bQuantidadeDe0\b/,
    /\bnumberDesejed\b/,
    /\bQtdNumbers\b/,
    /\bqtd\b/i,
    /\brespost\b/i,
    /\bMolho\b/,
    /\bBorda\b/,
    /\bMussarela\b/,
    /\bFrango\b/,
    /\bPedidos\b/,
    /inválid/i,
    /índice/i,
    /Quantos estoques zerados/i,
    /Quantos stocks zerados/i,
    /Qual Quantidade tu deseja procurar/i,
    /Quantos caracteris/i
  ];
  const files = collectJavaFiles(path.join(root, "projects"));
  assert.ok(files.length > 0);

  for (const file of files) {
    const source = readFileSync(file, "utf8");
    for (const pattern of forbidden) {
      assert.doesNotMatch(source, pattern, path.relative(root, file) + " contains " + pattern);
    }
  }
});

test("MarketInventory is linked consistently from the catalogue, README, and guide", () => {
  const sourcePath = "projects/Beginner/MarketInventory.java";
  const guidePath = "projects/md/MarketInventory.md";
  const source = readFileSync(path.join(root, sourcePath), "utf8");
  const catalogue = JSON.parse(readFileSync(path.join(root, "data/projects.json"), "utf8"));
  const project = catalogue.find((item) => item.id === "MarketInventory");
  const readme = readFileSync(path.join(root, "README.md"), "utf8");
  const guide = readFileSync(path.join(root, guidePath), "utf8");

  assert.ok(existsSync(path.join(root, sourcePath)));
  assert.ok(existsSync(path.join(root, guidePath)));
  assert.match(source, /public class MarketInventory/);
  assert.equal(project?.javaPath, sourcePath);
  assert.equal(project?.markdownPath, guidePath);
  assert.ok(readme.includes("[MarketInventory](./" + sourcePath + ")"));
  assert.ok(guide.includes("[`MarketInventory.java`](../Beginner/MarketInventory.java)"));
  assert.equal(existsSync(path.join(root, "projects/Beginner/MarketEstoque.java")), false);
  assert.equal(existsSync(path.join(root, "projects/md/MarketEstoque.md")), false);
});

test("JavaSage allows only the minimal English translations required by repository policy", () => {
  const agent = readFileSync(path.join(root, ".github/agents/JavaSage.agent.md"), "utf8");
  assert.match(agent, /All Java source files must use natural English/);
  assert.match(agent, /minimal translations of identifiers and user-facing text/);
  assert.doesNotMatch(agent, /Only comment text may change in Java files/);
});
