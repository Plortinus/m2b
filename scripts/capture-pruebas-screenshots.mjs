#!/usr/bin/env node
/**
 * Capture distinct thesis screenshots for pruebas editors (chapter 6).
 *
 * - *_overview.png  : clipped editor chrome (toolbox + workspace + inspector)
 * - *_toolbox.png   : clipped toolbox + open domain flyout (not a full-page clone)
 * - *_issues.png    : clipped inspector Issues panel when sample has issues
 *
 * Usage:
 *   node scripts/capture-pruebas-screenshots.mjs
 *
 * Requires: node scripts/eval-pruebas-ecores.mjs (generated HTML under .cache/pruebas-eval/out/)
 */
import { createServer } from 'node:http';
import {
  createReadStream, existsSync, mkdirSync, readFileSync, readdirSync, rmSync, statSync, writeFileSync,
} from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { createRequire } from 'node:module';

const require = createRequire(import.meta.url);
const { chromium } = require('playwright');

const repoRoot = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const outRoot = path.join(repoRoot, '.cache', 'pruebas-eval', 'out');
const shotDir = path.join(repoRoot, 'pruebas', 'screenshots');
mkdirSync(shotDir, { recursive: true });

const cases = [
  // Curated demo JSON under pruebas/samples/ — show Ecore relations in screenshots.
  // Does not modify any .ecore; default Load Sample is often too flat for thesis figures.
  {
    dir: 'MindMap',
    file: 'MindMap_standalone.html',
    id: 'mindmap',
    toolboxCategory: 'Concept',
    sampleJson: path.join(repoRoot, 'pruebas', 'samples', 'mindmap_demo.json'),
  },
  {
    dir: 'wizards',
    file: 'Wizards_standalone.html',
    id: 'wizards',
    sampleJson: path.join(repoRoot, 'pruebas', 'samples', 'wizards_demo.json'),
  },
  {
    dir: 'SecurityPolicy',
    file: 'SecurityPolicy_standalone.html',
    id: 'securitypolicy',
    sampleJson: path.join(repoRoot, 'pruebas', 'samples', 'securitypolicy_demo.json'),
  },
  {
    dir: 'StateMachines',
    file: 'HierarchicalStateMachine_standalone.html',
    id: 'statemachines',
    sampleJson: path.join(repoRoot, 'pruebas', 'samples', 'statemachines_demo.json'),
  },
  {
    dir: 'LogicCircuit',
    file: 'LogicCircuit_standalone.html',
    id: 'logiccircuit',
    sampleJson: path.join(repoRoot, 'pruebas', 'samples', 'logiccircuit_demo.json'),
    issuesSampleJson: path.join(repoRoot, 'pruebas', 'samples', 'logiccircuit_issues_demo.json'),
  },
  {
    dir: 'simplebpmn',
    file: 'SimpleBPMN_standalone.html',
    id: 'simplebpmn',
    toolboxCategory: 'FlowObject',
    sampleJson: path.join(repoRoot, 'pruebas', 'samples', 'simplebpmn_demo.json'),
  },
  {
    dir: 'umldiagram',
    file: 'Umldiagram_standalone.html',
    id: 'umldiagram',
    toolboxCategory: 'Other',
    sampleJson: path.join(repoRoot, 'pruebas', 'samples', 'umldiagram_demo.json'),
  },
];

const SKIP_TOOLBOX_LABELS = new Set([
  'Logic', 'Loops', 'Math', 'Text', 'Lists', 'Variables', 'Functions',
]);

function startServer() {
  const server = createServer((req, res) => {
    const rel = decodeURIComponent((req.url || '/').split('?')[0]).replace(/^\/+/, '');
    const file = path.join(repoRoot, rel);
    if (!file.startsWith(repoRoot) || !existsSync(file) || !statSync(file).isFile()) {
      res.writeHead(404).end('not found');
      return;
    }
    const ext = path.extname(file);
    const type = {
      '.html': 'text/html',
      '.js': 'text/javascript',
      '.json': 'application/json',
      '.css': 'text/css',
      '.png': 'image/png',
      '.svg': 'image/svg+xml',
    }[ext] || 'application/octet-stream';
    res.writeHead(200, { 'Content-Type': type });
    createReadStream(file).pipe(res);
  });
  return new Promise((resolve) => {
    server.listen(0, '127.0.0.1', () => resolve(server));
  });
}

function padClip(box, pad, vw, vh) {
  if (!box) return null;
  const x = Math.max(0, Math.floor(box.x - pad));
  const y = Math.max(0, Math.floor(box.y - pad));
  const right = Math.min(vw, Math.ceil(box.x + box.width + pad));
  const bottom = Math.min(vh, Math.ceil(box.y + box.height + pad));
  return {
    x,
    y,
    width: Math.max(1, right - x),
    height: Math.max(1, bottom - y),
  };
}

function unionBoxes(boxes) {
  const valid = boxes.filter(Boolean);
  if (!valid.length) return null;
  let x1 = Infinity;
  let y1 = Infinity;
  let x2 = -Infinity;
  let y2 = -Infinity;
  for (const b of valid) {
    x1 = Math.min(x1, b.x);
    y1 = Math.min(y1, b.y);
    x2 = Math.max(x2, b.x + b.width);
    y2 = Math.max(y2, b.y + b.height);
  }
  return { x: x1, y: y1, width: x2 - x1, height: y2 - y1 };
}

async function boxOf(page, selector) {
  const loc = page.locator(selector).first();
  if (await loc.count() === 0) return null;
  return loc.boundingBox();
}

/** Keep Blockly text readable in thesis figures (avoid zoomToFit → tiny blocks). */
async function fitWorkspaceReadable(page, options = {}) {
  const minScale = options.minScale ?? 1.0;
  const preferredScale = options.scale ?? null;
  await page.evaluate(({ minScale: minS, preferredScale: pref }) => {
    const ws = window.workspace;
    if (!ws) return;
    try {
      if (typeof Blockly?.svgResize === 'function') Blockly.svgResize(ws);
      if (typeof pref === 'number' && typeof ws.setScale === 'function') {
        ws.setScale(pref);
      } else if (typeof ws.zoomToFit === 'function') {
        ws.zoomToFit();
        const s = typeof ws.getScale === 'function' ? ws.getScale() : (ws.scale ?? 1);
        if (typeof ws.setScale === 'function' && s < minS) ws.setScale(minS);
      } else if (typeof ws.setScale === 'function') {
        ws.setScale(minS);
      }
      const tops = ws.getTopBlocks?.(false) || [];
      if (tops[0] && typeof ws.centerOnBlock === 'function') {
        ws.centerOnBlock(tops[0].id);
      }
      if (typeof Blockly?.svgResize === 'function') Blockly.svgResize(ws);
    } catch (_) { /* ignore */ }
  }, { minScale, preferredScale });
  await page.waitForTimeout(200);
}

async function importModel(page, jsonPath, options = {}) {
  const model = JSON.parse(readFileSync(jsonPath, 'utf8'));
  await page.evaluate((m) => { window.importModelJSON(m); }, model);
  await page.waitForFunction(() => {
    const text = document.getElementById('jsonView')?.textContent || '';
    return text.includes('"_type"');
  }, null, { timeout: 15000 });
  await page.waitForTimeout(300);
  await fitWorkspaceReadable(page, {
    scale: options.scale ?? null,
    minScale: options.minScale ?? 1.0,
  });
}

async function loadEditor(page, baseUrl, item) {
  const htmlRel = path.relative(
    repoRoot,
    path.join(outRoot, item.dir, 'html', item.file),
  ).split(path.sep).map(encodeURIComponent).join('/');
  const url = `${baseUrl}/${htmlRel}`;
  console.log('→', item.id);
  await page.goto(url, { waitUntil: 'load', timeout: 60000 });
  await page.waitForFunction(
    () => Boolean(window.Blockly) && Boolean(window.workspace) && typeof window.importModelJSON === 'function',
    null,
    { timeout: 45000 },
  );

  if (item.sampleJson && existsSync(item.sampleJson)) {
    await importModel(page, item.sampleJson, {
      scale: item.scale,
      minScale: item.minScale,
    });
    console.log('  sample', path.relative(repoRoot, item.sampleJson));
  } else {
    await page.getByText('Load Sample', { exact: true }).click();
    await page.waitForFunction(() => {
      const text = document.getElementById('jsonView')?.textContent || '';
      return text.includes('"_type"');
    }, null, { timeout: 15000 });
    await page.waitForTimeout(400);
    await fitWorkspaceReadable(page, { minScale: item.minScale ?? 1.0 });
  }
}

/** Screen box of workspace blocks (exclude flyout / toolbox / inspector). */
async function workspaceBlocksBox(page) {
  return page.evaluate(() => {
    let minX = Infinity;
    let minY = Infinity;
    let maxX = -Infinity;
    let maxY = -Infinity;
    let count = 0;
    for (const el of document.querySelectorAll('.blocklyDraggable')) {
      if (el.closest('.blocklyFlyout') || el.closest('.blocklyToolbox')) continue;
      const r = el.getBoundingClientRect();
      if (r.width < 8 || r.height < 8) continue;
      count += 1;
      minX = Math.min(minX, r.left);
      minY = Math.min(minY, r.top);
      maxX = Math.max(maxX, r.right);
      maxY = Math.max(maxY, r.bottom);
    }
    if (!count) return null;
    return { x: minX, y: minY, width: maxX - minX, height: maxY - minY, count };
  });
}

async function captureOverview(page, item) {
  await fitWorkspaceReadable(page, {
    scale: item.scale,
    minScale: item.minScale ?? 1.0,
  });

  const vw = page.viewportSize().width;
  const vh = page.viewportSize().height;
  // Tight crop: toolbox width + block bounds (omit inspector & empty canvas).
  const toolbox = await boxOf(page, '.blocklyToolbox, .blocklyToolboxDiv');
  const blocks = await workspaceBlocksBox(page);
  const workspace = await boxOf(page, '.blocklyMainBackground, .blocklySvg, #blocklyDiv');
  const main = await boxOf(page, 'main, .app, #app, body');

  let union = null;
  if (blocks) {
    const left = toolbox ? Math.min(toolbox.x, blocks.x) : blocks.x;
    const top = toolbox ? Math.min(toolbox.y, blocks.y) : blocks.y;
    const right = Math.max(toolbox ? toolbox.x + toolbox.width : 0, blocks.x + blocks.width);
    // Do not stretch to full toolbox height — that left huge empty space in PDF figures.
    const bottom = blocks.y + blocks.height;
    const toolboxBottom = toolbox
      ? Math.min(toolbox.y + toolbox.height, bottom + 48)
      : bottom;
    union = {
      x: left,
      y: top,
      width: right - left,
      height: Math.max(bottom, toolboxBottom) - top,
    };
  } else {
    union = unionBoxes([toolbox, workspace]) || main;
  }

  const clip = padClip(union, 12, vw, vh);
  const out = path.join(shotDir, `${item.id}_overview.png`);
  await page.screenshot({ path: out, clip, fullPage: false });
  console.log(
    '  overview',
    path.relative(repoRoot, out),
    'blocks=', blocks?.count ?? 0,
    'scale≈1',
    clip,
  );
}

async function captureIssues(page, item) {
  if (item.issuesSampleJson && existsSync(item.issuesSampleJson)) {
    await importModel(page, item.issuesSampleJson);
    console.log('  issues-sample', path.relative(repoRoot, item.issuesSampleJson));
  }

  const issuesText = await page.evaluate(() =>
    (document.getElementById('issuesView')?.textContent || '').trim());
  if (!issuesText || issuesText === 'No validation issues') return false;

  await page.evaluate(() => {
    if (typeof window.switchTab === 'function') window.switchTab('issues');
  });
  await page.waitForTimeout(250);

  const vw = page.viewportSize().width;
  const vh = page.viewportSize().height;
  // Clip to inspector / issues list, not whole window.
  const panel = await boxOf(page, '#issuesView, .inspector-panel, #inspector, .inspector, aside');
  const clip = padClip(panel, 6, vw, vh);
  const out = path.join(shotDir, `${item.id}_issues.png`);
  if (clip) await page.screenshot({ path: out, clip, fullPage: false });
  else await page.screenshot({ path: out, fullPage: false });
  console.log('  issues', path.relative(repoRoot, out));
  return true;
}

/**
 * Open a domain toolbox flyout via Flyout.show(contents).
 * Nested/collapsible toolboxes often leave setSelectedItem with no visible SVG flyout.
 */
async function openDomainFlyout(page, preferredName) {
  return page.evaluate(({ preferredName: prefer, skip }) => {
    const ws = window.workspace;
    const toolbox = ws?.getToolbox?.();
    if (!toolbox?.getToolboxItems) return null;
    const fly = toolbox.getFlyout?.() || ws.getFlyout?.();
    if (!fly?.show) return null;

    function contentCount(it) {
      try {
        const c = it.getContents?.();
        return Array.isArray(c) ? c.length : 0;
      } catch (_) {
        return 0;
      }
    }

    function flatten(items) {
      const out = [];
      for (const it of items || []) {
        out.push(it);
        if (typeof it.getChildToolboxItems === 'function') {
          out.push(...flatten(it.getChildToolboxItems()));
        }
      }
      return out;
    }

    const all = flatten(toolbox.getToolboxItems());
    const domain = all.filter((it) => {
      const n = it.getName?.();
      return n && !skip.includes(n) && contentCount(it) > 0;
    });
    let target = prefer
      ? domain.find((it) => it.getName?.() === prefer)
      : null;
    if (!target) {
      target = [...domain].sort((a, b) => contentCount(b) - contentCount(a))[0];
    }
    if (!target) return null;

    // Park sample blocks off-canvas so they do not bleed into the crop.
    for (const b of ws.getTopBlocks(false)) {
      try { b.moveBy(2500, 0); } catch (_) { /* ignore */ }
    }
    try { toolbox.setSelectedItem(target); } catch (_) { /* ignore */ }
    fly.show(target.getContents());
    if (typeof Blockly?.svgResize === 'function') Blockly.svgResize(ws);
    return {
      name: target.getName?.() || prefer || 'domain',
      blocks: contentCount(target),
    };
  }, { preferredName, skip: [...SKIP_TOOLBOX_LABELS] });
}

async function waitForFlyoutBlocks(page, minBlocks = 1) {
  try {
    await page.waitForFunction((min) => {
      for (const el of document.querySelectorAll('.blocklyFlyout')) {
        if (el.classList.contains('blocklyTrashcanFlyout')) continue;
        const style = getComputedStyle(el);
        const box = el.getBoundingClientRect();
        if (style.display === 'none' || style.visibility === 'hidden') continue;
        if (box.width < 40 || box.height < 40) continue;
        if (el.querySelectorAll('.blocklyDraggable').length >= min) return true;
      }
      return false;
    }, minBlocks, { timeout: 8000 });
    return true;
  } catch (_) {
    return false;
  }
}

async function captureToolbox(page, item) {
  const opened = await openDomainFlyout(page, item.toolboxCategory || null);
  if (!opened) {
    console.log('  toolbox SKIP (no domain category)');
    return false;
  }
  await page.waitForTimeout(400);
  const ready = await waitForFlyoutBlocks(page, 1);
  if (!ready) {
    console.log('  toolbox SKIP (flyout not visible)', opened);
    return false;
  }
  await page.waitForTimeout(250);

  const vw = page.viewportSize().width;
  const vh = page.viewportSize().height;
  const clipBox = await page.evaluate(() => {
    const toolboxEl = document.querySelector('.blocklyToolbox, .blocklyToolboxDiv');
    const toolbox = toolboxEl?.getBoundingClientRect();
    let flyout = null;
    let blockBottom = 0;
    let blockRight = 0;
    let blockTop = Infinity;
    let blockCount = 0;
    for (const svg of document.querySelectorAll('.blocklyFlyout')) {
      if (svg.classList.contains('blocklyTrashcanFlyout')) continue;
      const r = svg.getBoundingClientRect();
      const style = getComputedStyle(svg);
      if (style.display === 'none' || style.visibility === 'hidden') continue;
      if (r.width < 40) continue;
      if (!flyout || r.width > flyout.width) flyout = r;
      for (const b of svg.querySelectorAll('.blocklyDraggable')) {
        const br = b.getBoundingClientRect();
        if (br.width < 8 || br.height < 8) continue;
        blockCount += 1;
        blockBottom = Math.max(blockBottom, br.bottom);
        blockRight = Math.max(blockRight, br.right);
        blockTop = Math.min(blockTop, br.top);
      }
    }
    if (!toolbox || !flyout || blockCount < 1) return null;
    const x = Math.max(0, toolbox.x - 8);
    const y = Math.max(0, Math.min(toolbox.y, flyout.y, Number.isFinite(blockTop) ? blockTop : flyout.y) - 8);
    const right = Math.min(window.innerWidth, Math.max(flyout.right, blockRight) + 16);
    const bottom = Math.min(window.innerHeight, Math.max(blockBottom + 24, y + 80));
    return {
      x,
      y,
      width: right - x,
      height: bottom - y,
      blockCount,
      flyoutWidth: flyout.width,
    };
  });

  if (!clipBox || clipBox.width < 100 || clipBox.blockCount < 1) {
    console.log('  toolbox SKIP (clip too small)', opened, clipBox);
    return false;
  }
  const clip = padClip(clipBox, 0, vw, vh);
  const out = path.join(shotDir, `${item.id}_toolbox.png`);
  await page.screenshot({ path: out, clip, fullPage: false });
  console.log(
    '  toolbox',
    path.relative(repoRoot, out),
    'category=', opened.name,
    'declared=', opened.blocks,
    'visible=', clipBox.blockCount,
    clip,
  );
  return true;
}

async function main() {
  for (const item of cases) {
    const html = path.join(outRoot, item.dir, 'html', item.file);
    if (!existsSync(html)) {
      throw new Error(`Missing generated editor: ${html}\nRun: node scripts/eval-pruebas-ecores.mjs`);
    }
  }

  // Remove old duplicate toolbox clones before regenerating.
  for (const name of readdirSync(shotDir)) {
    if (name.endsWith('.png')) rmSync(path.join(shotDir, name));
  }

  const server = await startServer();
  const baseUrl = `http://127.0.0.1:${server.address().port}`;
  const browser = await chromium.launch({ headless: true });
  const page = await browser.newPage({
    // Taller viewport so minScale≈1.0 trees fit without crushing text.
    viewport: { width: 1600, height: 1200 },
    deviceScaleFactor: 2,
  });

  const manifest = [];
  try {
    for (const item of cases) {
      await loadEditor(page, baseUrl, item);
      await captureOverview(page, item);
      const hasIssues = await captureIssues(page, item);
      let hasToolbox = false;
      if (item.toolboxCategory) {
        await page.evaluate(() => {
          if (typeof window.switchTab === 'function') window.switchTab('model');
        });
        await page.waitForTimeout(150);
        hasToolbox = await captureToolbox(page, item);
      }
      manifest.push({
        id: item.id,
        overview: `${item.id}_overview.png`,
        issues: hasIssues ? `${item.id}_issues.png` : null,
        toolbox: hasToolbox ? `${item.id}_toolbox.png` : null,
      });
    }
  } finally {
    await browser.close();
    await new Promise((resolve) => server.close(resolve));
  }

  writeFileSync(path.join(shotDir, 'manifest.json'), `${JSON.stringify(manifest, null, 2)}\n`);
  console.log('\nWrote', path.relative(repoRoot, path.join(shotDir, 'manifest.json')));
  console.log(readdirSync(shotDir).filter((n) => n.endsWith('.png')).sort().join('\n'));
}

main().catch((err) => {
  console.error(err);
  process.exit(1);
});
