import test from "node:test";
import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), "..");
const javaSage = readFileSync(path.join(root, ".github", "agents", "JavaSage.agent.md"), "utf8");

test("JavaSage makes English mandatory for Java source and educational content", () => {
  assert.match(javaSage, /English is mandatory/i);
  assert.match(javaSage, /All Java source files must use natural English/i);
  assert.match(javaSage, /Java study guides and educational materials must use natural English/i);
  assert.match(javaSage, /search the selected project scope for remaining Portuguese/i);
});

test("JavaSage does not offer an English translation opt-in or opt-out", () => {
  assert.doesNotMatch(javaSage, /optional translation mode|translation is optional|with or without English translation/i);
  assert.doesNotMatch(javaSage, /if translation mode is enabled|if translation is disabled|deseja ativar a tradução/i);
});
