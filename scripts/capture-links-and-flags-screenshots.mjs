#!/usr/bin/env node

// Screenshots for thesis example 03 (links / flags / thin annotation boundary).
// Usage: node scripts/capture-links-and-flags-screenshots.mjs

import { createServer } from 'node:http';
import { readFileSync, mkdirSync, existsSync } from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { chromium } from 'playwright';

const repoRoot = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const htmlRoot = path.join(
  repoRoot, 'examples', 'feature_pairs', '03_links_and_flags', 'generated', 'ecore', 'html');
const outDir = path.join(
  repoRoot, 'examples', 'feature_pairs', '03_links_and_flags', 'screenshots');
mkdirSync(outDir, { recursive: true });

const mime = {
  '.html': 'text/html', '.js': 'text/javascript', '.json': 'application/json',
  '.css': 'text/css', '.png': 'image/png', '.svg': 'image/svg+xml',
};

const server = createServer((request, response) => {
  const url = new URL(request.url || '/', 'http://127.0.0.1');
  const file = path.join(htmlRoot, decodeURIComponent(url.pathname).replace(/^\/+/, ''));
  if (!existsSync(file) || !file.startsWith(htmlRoot)) {
    response.writeHead(404).end('not found');
    return;
  }
  response.writeHead(200, { 'Content-Type': mime[path.extname(file)] || 'application/octet-stream' });
  response.end(readFileSync(file));
});
await new Promise((resolve) => server.listen(0, '127.0.0.1', resolve));
const baseUrl = `http://127.0.0.1:${server.address().port}/LinkedApp_standalone.html`;

const browser = await chromium.launch();
const page = await browser.newPage({
  viewport: { width: 1280, height: 840 },
  deviceScaleFactor: 2,
});

function toClip(box, pad = 14) {
  if (!box) return null;
  const vw = page.viewportSize().width;
  const vh = page.viewportSize().height;
  const x = Math.max(0, Math.floor(box.left - pad));
  const y = Math.max(0, Math.floor(box.top - pad));
  return {
    x, y,
    width: Math.min(vw - x, Math.ceil(box.right - box.left + pad * 2)),
    height: Math.min(vh - y, Math.ceil(box.bottom - box.top + pad * 2)),
  };
}

async function openSample() {
  await page.goto(baseUrl, { waitUntil: 'load', timeout: 30000 });
  await page.waitForFunction(() => window.workspace && window.Blockly, null, { timeout: 15000 });
  await page.getByText('Load Sample', { exact: true }).click();
  await page.waitForTimeout(700);
  await page.evaluate(() => {
    if (typeof window.switchTab === 'function') window.switchTab('model');
  });
}

async function ensureIssues() {
  const issuesTab = page.locator('[data-tab="issues"]');
  if (!(await issuesTab.isVisible())) {
    await page.locator('#developerModeButton').click();
    await page.waitForTimeout(200);
  }
  await issuesTab.click();
  await page.waitForTimeout(300);
}

// ── Overview ──
await openSample();
await page.screenshot({ path: path.join(outDir, 'editor_overview.png') });
console.log('saved editor_overview.png');

// ── App without runtimeNonce; keywords field ──
await openSample();
await page.evaluate(() => {
  const ws = window.workspace;
  const app = ws.getAllBlocks(false).find((b) => b.type === 'App');
  ws.setScale(1.35);
  ws.centerOnBlock(app.id);
});
await page.waitForTimeout(350);
{
  const box = await page.evaluate(() => {
    const app = window.workspace.getAllBlocks(false).find((b) => b.type === 'App');
    // Unplug pages so App header is compact
    if (typeof app.unplug === 'function') { /* keep attached */ }
    const r = app.getSvgRoot().getBoundingClientRect();
    return { left: r.left, top: r.top, right: Math.min(r.right, r.left + 480), bottom: r.top + 160 };
  });
  await page.screenshot({
    path: path.join(outDir, 'app_keywords_no_transient.png'),
    clip: toClip(box, 16),
  });
  console.log('saved app_keywords_no_transient.png');
}

// ── Unique keywords duplicate ──
await openSample();
await page.evaluate(() => {
  const ws = window.workspace;
  const app = ws.getAllBlocks(false).find((b) => b.type === 'App');
  app.setFieldValue('demo,welcome,demo', 'keywords');
  if (typeof updateOutput === 'function') updateOutput();
  if (typeof applyValidationWarnings === 'function') applyValidationWarnings(ws);
});
await page.waitForTimeout(400);
await ensureIssues();
await page.waitForFunction(() => {
  const t = (document.getElementById('issuesView').textContent || '').toUpperCase();
  return t.includes('UNIQUE') || t.includes('KEYWORDS');
}, null, { timeout: 8000 }).catch(() => {});
{
  const box = await page.evaluate(() => {
    const issues = document.getElementById('issuesView');
    const r = issues.getBoundingClientRect();
    return {
      left: r.left, top: r.top,
      right: r.right, bottom: Math.min(r.bottom, r.top + 240),
    };
  });
  await page.screenshot({
    path: path.join(outDir, 'keywords_unique.png'),
    clip: toClip(box, 12),
  });
  console.log('saved keywords_unique.png');
}

// ── Opposite next/previous ──
await openSample();
await page.evaluate(() => {
  const ws = window.workspace;
  const pages = ws.getAllBlocks(false).filter((b) => b.type === 'Page');
  let home = pages[0];
  let details = pages[1];
  if (!details) {
    details = ws.newBlock('Page');
    details.initSvg();
    details.render();
    details.setFieldValue('details', 'id');
    details.setFieldValue('Details', 'title');
    if (home.nextConnection && details.previousConnection) {
      home.nextConnection.connect(details.previousConnection);
    }
  } else {
    details.setFieldValue('details', 'id');
    details.setFieldValue('Details', 'title');
  }
  home.setFieldValue('home', 'id');
  if (typeof updateOutput === 'function') updateOutput();
  if (typeof updateReferenceDropdowns === 'function') updateReferenceDropdowns(ws);
  // Reference fields store target Blockly block ids
  if (typeof setReferenceFieldValues === 'function') {
    setReferenceFieldValues(home, 'next', [details.id]);
  } else {
    home.setFieldValue(details.id, 'next');
  }
  if (typeof synchronizeOppositeReferences === 'function') {
    synchronizeOppositeReferences(ws, { blockId: home.id, name: 'next' });
  }
  if (typeof updateReferenceDropdowns === 'function') updateReferenceDropdowns(ws);
  // Park component stacks so Page headers (next/previous) dominate the crop
  for (const p of [home, details]) {
    const comps = p.getInput('components');
    const child = comps && comps.connection && comps.connection.targetBlock();
    if (child) {
      child.unplug(true);
      try { child.moveBy(2200, 0); } catch (_) {}
    }
  }
  ws.setScale(1.4);
  ws.centerOnBlock(home.id);
});
await page.waitForTimeout(500);
{
  const box = await page.evaluate(() => {
    const pages = window.workspace.getAllBlocks(false).filter((b) => b.type === 'Page');
    const rects = pages.slice(0, 2).map((b) => {
      const r = b.getSvgRoot().getBoundingClientRect();
      // Header through previous row only
      return { left: r.left, top: r.top, right: r.right, bottom: r.top + 175 };
    });
    return {
      left: Math.min(...rects.map((r) => r.left)),
      top: Math.min(...rects.map((r) => r.top)),
      right: Math.max(...rects.map((r) => r.right)),
      bottom: Math.max(...rects.map((r) => r.bottom)),
    };
  });
  await page.screenshot({
    path: path.join(outDir, 'page_opposite.png'),
    clip: toClip(box, 18),
  });
  console.log('saved page_opposite.png');
}

// ── Boundary: Button enabledWhen value + shadow ──
await openSample();
await page.evaluate(() => {
  const ws = window.workspace;
  const button = ws.getAllBlocks(false).find((b) => b.type === 'Button');
  if (typeof button.unplug === 'function') button.unplug(true);
  for (const other of ws.getTopBlocks(false)) {
    if (other !== button && other.getRootBlock() !== button) {
      try { other.moveBy(2200, 0); } catch (_) {}
    }
  }
  ws.setScale(1.55);
  ws.centerOnBlock(button.id);
});
await page.waitForTimeout(350);
{
  const box = await page.evaluate(() => {
    const b = window.workspace.getAllBlocks(false).find((x) => x.type === 'Button');
    const r = b.getSvgRoot().getBoundingClientRect();
    return { left: r.left, top: r.top, right: r.right, bottom: r.bottom };
  });
  await page.screenshot({
    path: path.join(outDir, 'button_value_boundary.png'),
    clip: toClip(box, 16),
  });
  console.log('saved button_value_boundary.png');
}

// ── OE5-style tabs ──
await openSample();
await page.evaluate(() => {
  if (typeof window.switchTab === 'function') window.switchTab('code');
});
await page.waitForTimeout(400);
await page.screenshot({ path: path.join(outDir, 'oe5_code_tab.png') });
await page.evaluate(() => {
  if (typeof window.switchTab === 'function') window.switchTab('model');
});
await page.waitForTimeout(200);
const dev = page.locator('#developerModeButton');
if (await dev.isVisible()) await dev.click();
await page.waitForTimeout(200);
const jsonTab = page.locator('[data-tab="json"], [data-tab="model"]');
// Prefer JSON if present
const jsonBtn = page.getByText('JSON', { exact: true });
if (await jsonBtn.count()) {
  await jsonBtn.first().click();
  await page.waitForTimeout(300);
}
await page.screenshot({ path: path.join(outDir, 'oe5_json_tab.png') });
await page.screenshot({ path: path.join(outDir, 'oe5_load_sample.png') });
console.log('saved oe5_* screenshots');

await browser.close();
server.close();
console.log('done');
