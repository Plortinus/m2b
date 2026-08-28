#!/usr/bin/env node

// Captures OE5 (executable editor) screenshots from example 03.
// Usage: node scripts/capture-oe5-executable-screenshots.mjs

import { createServer } from 'node:http';
import { readFileSync, mkdirSync, existsSync } from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { chromium } from 'playwright';

const repoRoot = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const exampleRoot = path.join(
  repoRoot, 'examples', 'feature_pairs', '03_links_and_flags', 'generated', 'ecore');
const htmlRoot = path.join(exampleRoot, 'html');
const outDir = path.join(
  repoRoot, 'examples', 'feature_pairs', '03_links_and_flags', 'screenshots');
mkdirSync(outDir, { recursive: true });

const mime = {
  '.html': 'text/html', '.js': 'text/javascript', '.json': 'application/json',
  '.css': 'text/css', '.png': 'image/png', '.svg': 'image/svg+xml',
};

function serveRoot(root) {
  return createServer((request, response) => {
    const url = new URL(request.url || '/', 'http://127.0.0.1');
    const file = path.join(root, decodeURIComponent(url.pathname).replace(/^\/+/, '') || 'index.html');
    if (!existsSync(file) || !file.startsWith(root)) {
      response.writeHead(404).end('not found');
      return;
    }
    response.writeHead(200, { 'Content-Type': mime[path.extname(file)] || 'application/octet-stream' });
    response.end(readFileSync(file));
  });
}

const editorServer = serveRoot(htmlRoot);
await new Promise((resolve) => editorServer.listen(0, '127.0.0.1', resolve));
const editorPort = editorServer.address().port;

const reportServer = serveRoot(exampleRoot);
await new Promise((resolve) => reportServer.listen(0, '127.0.0.1', resolve));
const reportPort = reportServer.address().port;

const browser = await chromium.launch();
const page = await browser.newPage({
  viewport: { width: 1600, height: 960 },
  deviceScaleFactor: 2,
});
page.on('pageerror', (error) => console.error('[pageerror]', error.message));

async function shot(file, clip = null) {
  const options = { path: path.join(outDir, file) };
  if (clip) options.clip = clip;
  await page.screenshot(options);
  console.log(`saved ${file}`);
}

// 1. Standalone editor after Load Sample
await page.goto(`http://127.0.0.1:${editorPort}/LinkedApp_standalone.html`, {
  waitUntil: 'load',
  timeout: 30000,
});
await page.waitForFunction(() => window.workspace && window.Blockly, null, { timeout: 15000 });
await page.getByRole('button', { name: 'Load Sample', exact: true }).click();
await page.waitForTimeout(600);
await page.evaluate(() => {
  if (typeof window.switchTab === 'function') window.switchTab('model');
});
await page.waitForTimeout(200);
await shot('oe5_load_sample.png');

// 2. Code tab with generated textual code
await page.evaluate(() => {
  if (typeof window.switchTab === 'function') window.switchTab('code');
  if (typeof window.refreshCode === 'function') window.refreshCode();
  if (typeof window.updateCodePanel === 'function') window.updateCodePanel();
});
await page.waitForTimeout(400);
const codeText = await page.evaluate(() => {
  const el = document.querySelector('#codeOutput, #codePanel, pre.code, #panelBody');
  return (el && el.textContent) || document.body.innerText;
});
if (!String(codeText).includes("app('Welcome App'")) {
  // Force regenerate from workspace if panel is empty
  await page.evaluate(() => {
    if (typeof window.generateDomainCode === 'function' && window.workspace) {
      const code = window.generateDomainCode(window.workspace);
      const target = document.querySelector('#codeOutput') || document.querySelector('#codePanel');
      if (target) target.textContent = code;
    }
  });
  await page.waitForTimeout(200);
}
await shot('oe5_code_tab.png');

// 3. JSON tab with domain model
await page.evaluate(() => {
  // Developer tabs may be gated; force-show JSON tab content.
  document.querySelectorAll('[data-developer-only="true"]').forEach((node) => {
    node.style.display = '';
    node.hidden = false;
  });
  if (typeof window.switchTab === 'function') window.switchTab('json');
  if (typeof window.refreshJSON === 'function') window.refreshJSON();
  if (typeof window.updateJSONPanel === 'function') window.updateJSONPanel();
  if (typeof window.getModelJSON === 'function' && window.workspace) {
    const json = window.getModelJSON(window.workspace);
    const target = document.querySelector('#jsonOutput') || document.querySelector('#jsonPanel');
    if (target) {
      target.textContent = typeof json === 'string' ? json : JSON.stringify(json, null, 2);
    }
  }
});
await page.waitForTimeout(300);
await shot('oe5_json_tab.png');

// 4. Generation report
await page.setViewportSize({ width: 1200, height: 1400 });
await page.goto(`http://127.0.0.1:${reportPort}/generation_report.html`, {
  waitUntil: 'load',
  timeout: 30000,
});
await page.waitForTimeout(300);
await shot('oe5_generation_report.png', { x: 0, y: 0, width: 1200, height: 1100 });

await browser.close();
editorServer.close();
reportServer.close();
console.log('OE5 screenshots done.');
