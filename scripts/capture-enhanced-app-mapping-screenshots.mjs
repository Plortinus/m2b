#!/usr/bin/env node

// Captures tightly cropped screenshots for thesis example 02 mapping points (2)–(4).
// Usage: node scripts/capture-enhanced-app-mapping-screenshots.mjs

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

function toClip(box, pad = 14) {
  if (!box) return null;
  const vw = page.viewportSize().width;
  const vh = page.viewportSize().height;
  const x = Math.max(0, box.left - pad);
  const y = Math.max(0, box.top - pad);
  return {
    x,
    y,
    width: Math.min(vw - x, (box.right - box.left) + pad * 2),
    height: Math.min(vh - y, (box.bottom - box.top) + pad * 2),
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

/** Screen box of a block excluding next/previous statement siblings. */
async function isolatedBlockBox(type, scale = 1.5) {
  return page.evaluate(({ type, scale }) => {
    const ws = window.workspace;
    const block = ws.getAllBlocks(false).find((b) => b.type === type);
    if (!block) throw new Error('missing ' + type);

    // Unplug from parent + statement siblings so this block stands alone.
    // unplug() moves the block (and its contained children) out of the stack.
    if (typeof block.unplug === 'function') {
      block.unplug(true);
    } else {
      if (block.nextConnection && block.nextConnection.isConnected()) {
        block.nextConnection.disconnect();
      }
      if (block.previousConnection && block.previousConnection.isConnected()) {
        block.previousConnection.disconnect();
      }
      if (block.outputConnection && block.outputConnection.isConnected()) {
        block.outputConnection.disconnect();
      }
    }
    // Park other top blocks away so they don't enter the clip
    for (const other of ws.getAllBlocks(false)) {
      if (other === block || other.getParent()) continue;
      if (other.getRootBlock && other.getRootBlock() === block) continue;
      try {
        other.moveBy(2200, 0);
      } catch (_) { /* nested / immovable */ }
    }

    ws.setScale(scale);
    ws.centerOnBlock(block.id);

    const r = block.getSvgRoot().getBoundingClientRect();
    return { left: r.left, top: r.top, right: r.right, bottom: r.bottom };
  }, { type, scale });
}

async function shot(file, box, pad = 16) {
  await page.waitForTimeout(250);
  // Remeasure after center settles
  const clip = toClip(box, pad);
  if (!clip || clip.width < 40 || clip.height < 40) {
    throw new Error('bad clip for ' + file + ': ' + JSON.stringify(clip));
  }
  await page.screenshot({ path: path.join(outDir, file), clip });
  console.log('saved', file, clip);
}

// ── 2. Container.children only ──
await openSample();
{
  const box = await isolatedBlockBox('Container', 1.55);
  // Remeasure
  const box2 = await page.evaluate(() => {
    const b = window.workspace.getAllBlocks(false).find((x) => x.type === 'Container');
    const r = b.getSvgRoot().getBoundingClientRect();
    return { left: r.left, top: r.top, right: r.right, bottom: r.bottom };
  });
  await shot('container_children.png', box2, 18);
}

// ── 3a. Button.onClick ──
await openSample();
{
  await isolatedBlockBox('Button', 1.55);
  const box2 = await page.evaluate(() => {
    const b = window.workspace.getAllBlocks(false).find((x) => x.type === 'Button');
    const r = b.getSvgRoot().getBoundingClientRect();
    return { left: r.left, top: r.top, right: r.right, bottom: r.bottom };
  });
  await shot('button_onclick.png', box2, 16);
}

// ── 3b. Actions flyout ──
await openSample();
await page.evaluate(() => {
  const ws = window.workspace;
  ws.setScale(1.0);
  // Hide top-level clutter so flyout is readable
  for (const b of ws.getTopBlocks(false)) {
    try { b.moveBy(2500, 0); } catch (_) { /* ignore */ }
  }
});
await page.waitForTimeout(200);
await page.locator('.blocklyToolboxCategory').filter({ hasText: /^Actions$/ }).click({ force: true });
await page.waitForTimeout(500);
{
  const box = await page.evaluate(() => {
    const flyoutBlocks = document.querySelectorAll(
      '.blocklyFlyout .blocklyDraggable, .blocklyFlyoutBackground ~ * .blocklyDraggable');
    const labels = [...document.querySelectorAll('.blocklyTreeLabel')];
    const actionsLabel = labels.find((el) => (el.textContent || '').trim() === 'Actions');
    const rects = [];
    if (actionsLabel) {
      const row = actionsLabel.closest('.blocklyTreeRow') || actionsLabel;
      rects.push(row.getBoundingClientRect());
    }
    if (flyoutBlocks.length) {
      for (const el of flyoutBlocks) rects.push(el.getBoundingClientRect());
    } else {
      const flyout = document.querySelector('.blocklyFlyout');
      if (flyout) rects.push(flyout.getBoundingClientRect());
    }
    if (!rects.length) throw new Error('no actions flyout');
    return {
      left: Math.min(...rects.map((r) => r.left)),
      top: Math.min(...rects.map((r) => r.top)),
      right: Math.max(...rects.map((r) => r.right)),
      bottom: Math.max(...rects.map((r) => r.bottom)),
    };
  });
  await shot('actions_toolbox_2x.png', box, 20);
}

// ── 4. Navigate target dropdown ──
await openSample();
await page.evaluate(() => {
  const ws = window.workspace;
  const pages = ws.getAllBlocks(false).filter((b) => b.type === 'Page');
  const first = pages[0];
  if (pages.length < 2 && first) {
    const second = ws.newBlock('Page');
    second.initSvg();
    second.render();
    second.setFieldValue('details', 'id');
    second.setFieldValue('Details', 'title');
    // Keep second page in model but off to the side
    second.moveBy(1800, 0);
  }
  if (typeof updateOutput === 'function') updateOutput();
});
await page.waitForTimeout(300);
await isolatedBlockBox('NavigateAction', 1.7);
await page.evaluate(() => {
  const nav = window.workspace.getAllBlocks(false).find((b) => b.type === 'NavigateAction');
  const field = nav.getField('target');
  if (field && typeof field.showEditor === 'function') field.showEditor();
});
await page.waitForTimeout(450);
{
  const box = await page.evaluate(() => {
    const nav = window.workspace.getAllBlocks(false).find((b) => b.type === 'NavigateAction');
    const r = nav.getSvgRoot().getBoundingClientRect();
    const menu = document.querySelector('.blocklyDropDownDiv');
    const rects = [r];
    if (menu) {
      const m = menu.getBoundingClientRect();
      if (m.width > 8 && m.height > 8) rects.push(m);
    }
    return {
      left: Math.min(...rects.map((x) => x.left)),
      top: Math.min(...rects.map((x) => x.top)),
      right: Math.max(...rects.map((x) => x.right)),
      bottom: Math.max(...rects.map((x) => x.bottom)),
    };
  });
  await shot('navigate_target_dropdown.png', box, 12);
}

await browser.close();
server.close();
console.log('done');
