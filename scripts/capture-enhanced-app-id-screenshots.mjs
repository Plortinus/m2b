#!/usr/bin/env node

// Captures tightly cropped Page.id (iD) screenshots for thesis example 02.
// Usage: node scripts/capture-enhanced-app-id-screenshots.mjs

import { createServer } from 'node:http';
import { readFileSync, mkdirSync, existsSync } from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { chromium } from 'playwright';

const repoRoot = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const htmlRoot = path.join(
  repoRoot, 'examples', 'feature_pairs', '02_enhanced_app', 'generated', 'ecore', 'html');
const outDir = path.join(
  repoRoot, 'examples', 'feature_pairs', '02_enhanced_app', 'screenshots');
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
const baseUrl = `http://127.0.0.1:${server.address().port}/InteractiveApp_standalone.html`;

const browser = await chromium.launch();
const page = await browser.newPage({
  viewport: { width: 1200, height: 800 },
  deviceScaleFactor: 2,
});

function toClip(box, pad = 12) {
  if (!box) return null;
  const vw = page.viewportSize().width;
  const vh = page.viewportSize().height;
  const x = Math.max(0, Math.floor(box.left - pad));
  const y = Math.max(0, Math.floor(box.top - pad));
  return {
    x,
    y,
    width: Math.min(vw - x, Math.ceil(box.right - box.left + pad * 2)),
    height: Math.min(vh - y, Math.ceil(box.bottom - box.top + pad * 2)),
  };
}

async function openEditor() {
  await page.goto(baseUrl, { waitUntil: 'load', timeout: 30000 });
  await page.waitForFunction(() => window.workspace && window.Blockly, null, { timeout: 15000 });
  await page.waitForTimeout(400);
}

async function ensureIssuesTab() {
  const issuesTab = page.locator('[data-tab="issues"]');
  if (!(await issuesTab.isVisible())) {
    await page.locator('#developerModeButton').click();
    await page.waitForTimeout(200);
  }
  await issuesTab.click();
  await page.waitForTimeout(300);
}

// ── 1. Compact standalone Page showing id field ──
await openEditor();
await page.evaluate(() => {
  if (typeof window.switchTab === 'function') window.switchTab('model');
  const ws = window.workspace;
  // Clear workspace and place a single small Page
  ws.clear();
  const p = ws.newBlock('Page');
  p.initSvg();
  p.render();
  p.setFieldValue('home', 'id');
  p.setFieldValue('Home', 'title');
  p.moveBy(80, 60);
  ws.setScale(1.7);
  ws.centerOnBlock(p.id);
});
await page.waitForTimeout(400);
{
  const box = await page.evaluate(() => {
    const p = window.workspace.getAllBlocks(false).find((b) => b.type === 'Page');
    const root = p.getSvgRoot().getBoundingClientRect();
    const id = p.getField('id').getSvgRoot().getBoundingClientRect();
    const title = p.getField('title').getSvgRoot().getBoundingClientRect();
    // Keep Page header through title row (id is the focus)
    return {
      left: root.left,
      top: root.top,
      right: Math.max(id.right, title.right) + 20,
      bottom: title.bottom + 8,
    };
  });
  if (box.top < 0 || box.bottom < 40) {
    throw new Error('page_id_field still off-screen: ' + JSON.stringify(box));
  }
  const clip = toClip(box, 14);
  await page.screenshot({ path: path.join(outDir, 'page_id_field.png'), clip });
  console.log('saved page_id_field.png', clip);
}

// ── 2. Duplicate id → Issues UNIQUE ──
await openEditor();
await page.getByText('Load Sample', { exact: true }).click();
await page.waitForTimeout(700);
await page.evaluate(() => {
  const ws = window.workspace;
  const pages = ws.getAllBlocks(false).filter((b) => b.type === 'Page');
  const first = pages[0];
  first.setFieldValue('home', 'id');
  let second = pages[1];
  if (!second) {
    second = ws.newBlock('Page');
    second.initSvg();
    second.render();
    if (first.nextConnection && second.previousConnection) {
      first.nextConnection.connect(second.previousConnection);
    }
  }
  second.setFieldValue('home', 'id');
  second.setFieldValue('Details', 'title');
  if (typeof updateOutput === 'function') updateOutput();
  if (typeof applyValidationWarnings === 'function') applyValidationWarnings(ws);
});
await page.waitForTimeout(500);
await ensureIssuesTab();
await page.waitForFunction(() => {
  const text = (document.getElementById('issuesView').textContent || '').toUpperCase();
  return text.includes('UNIQUE') && text.includes('PAGE');
}, null, { timeout: 10000 });
{
  const box = await page.evaluate(() => {
    const issues = document.getElementById('issuesView');
    const rects = [];
    // Title line
    for (const el of issues.querySelectorAll('*')) {
      const t = (el.textContent || '').trim();
      if (/^\d+\s+validation issues?$/i.test(t) && el.children.length === 0) {
        rects.push(el.getBoundingClientRect());
      }
    }
    // UNIQUE cards: elements whose own text is short and contains UNIQUE
    for (const el of issues.querySelectorAll('div')) {
      const t = (el.textContent || '').replace(/\s+/g, ' ').trim();
      if (/UNIQUE/i.test(t) && t.length < 40) {
        rects.push(el.getBoundingClientRect());
      }
    }
    if (!rects.length) {
      const r = issues.getBoundingClientRect();
      return { left: r.left, top: r.top, right: r.right, bottom: Math.min(r.bottom, r.top + 200) };
    }
    return {
      left: Math.min(...rects.map((r) => r.left)),
      top: Math.min(...rects.map((r) => r.top)),
      right: Math.max(...rects.map((r) => r.right)),
      bottom: Math.max(...rects.map((r) => r.bottom)),
    };
  });
  const clip = toClip(box, 16);
  await page.screenshot({ path: path.join(outDir, 'page_id_duplicate.png'), clip });
  console.log('saved page_id_duplicate.png', clip);
}

await browser.close();
server.close();
console.log('done');
