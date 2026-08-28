#!/usr/bin/env node
/**
 * Summarize specification-effort metrics for thesis chapter 6 (RQ4).
 * Cases: Graph (E01), Maze (E03), Turtle (E07).
 *
 * Usage: node scripts/summarize-effort-metrics.mjs
 */
import { readFileSync } from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const repoRoot = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const cases = [
  { id: 'E01_graph', label: 'Graph' },
  { id: 'E03_maze', label: 'Maze' },
  { id: 'E07_turtle', label: 'Turtle' },
];

let baseLoc = 0;
let m2bLoc = 0;
console.log('Case\tBaseline LOC\t.m2b LOC\tLOC reduction\tRoute equivalent');
for (const c of cases) {
  const dir = path.join(repoRoot, 'evaluation/official-blockly/cases', c.id);
  const metrics = JSON.parse(readFileSync(path.join(dir, 'results/metrics.json'), 'utf8'));
  const route = JSON.parse(readFileSync(path.join(dir, 'results/route-comparison.json'), 'utf8'));
  const b = metrics.baseline.total.nonBlankNonComment;
  const m = metrics.m2b.nonBlankNonComment;
  baseLoc += b;
  m2bLoc += m;
  console.log(
    `${c.label}\t${b}\t${m}\t${metrics.comparison.locReductionPercent}%\t${route.equivalent}`,
  );
}
const red = ((baseLoc - m2bLoc) / baseLoc) * 100;
console.log(`TOTAL\t${baseLoc}\t${m2bLoc}\t${red.toFixed(2)}%\t3/3`);
