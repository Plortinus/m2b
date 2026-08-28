#!/usr/bin/env node
/**
 * Batch-evaluate professor Ecores under pruebas/:
 * generate Blockly editors and summarize success / failure / artifacts.
 */
import { execFileSync } from 'child_process';
import {
  copyFileSync,
  existsSync,
  mkdirSync,
  readdirSync,
  readFileSync,
  statSync,
  writeFileSync,
} from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';

const repoRoot = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const projectDir = path.join(repoRoot, 'io.github.plortinus.model2blockly');
const pruebasDir = path.join(repoRoot, 'pruebas');
const workDir = path.join(repoRoot, '.cache', 'pruebas-eval');
const eclipsePlugins = process.env.ECLIPSE_PLUGINS
  || '/Applications/Eclipse.app/Contents/Eclipse/plugins';

function collectFiles(root, predicate) {
  if (!existsSync(root)) return [];
  const result = [];
  const walk = (dir) => {
    for (const name of readdirSync(dir)) {
      const full = path.join(dir, name);
      const st = statSync(full);
      if (st.isDirectory()) walk(full);
      else if (predicate(full)) result.push(full);
    }
  };
  walk(root);
  return result;
}

function findJavaHome(pluginsRoot) {
  const entries = readdirSync(pluginsRoot)
    .filter((n) => n.startsWith('org.eclipse.justj.openjdk.hotspot.jre.full'))
    .sort();
  for (const entry of entries) {
    const jre = path.join(pluginsRoot, entry, 'jre');
    if (existsSync(path.join(jre, 'bin', 'java'))) return jre;
  }
  throw new Error(`No JustJ JRE found under ${pluginsRoot}`);
}

const javaHome = findJavaHome(eclipsePlugins);
const java = path.join(javaHome, 'bin', 'java');
const javac = path.join(javaHome, 'bin', 'javac');

function compileProject(outputDir) {
  mkdirSync(outputDir, { recursive: true });
  const roots = ['src', 'src-gen', 'emf-gen', 'xtend-gen']
    .map((name) => path.join(projectDir, name));
  const sources = roots
    .flatMap((root) => collectFiles(root, (file) => file.endsWith('.java')))
    .sort();
  if (sources.length === 0) throw new Error('No Java sources found.');

  console.log(`Compiling ${sources.length} Java sources ...`);
  execFileSync(javac, [
    '-cp', path.join(eclipsePlugins, '*'),
    '-d', outputDir,
    ...sources,
  ], { cwd: repoRoot, stdio: 'inherit' });

  const generatedResourcesRoot = path.join(projectDir, 'src-gen');
  for (const resource of collectFiles(generatedResourcesRoot, (f) => !f.endsWith('.java'))) {
    const target = path.join(outputDir, path.relative(generatedResourcesRoot, resource));
    mkdirSync(path.dirname(target), { recursive: true });
    copyFileSync(resource, target);
  }
}

function summarizeEcore(ecorePath) {
  const text = readFileSync(ecorePath, 'utf8');
  const classes = [...text.matchAll(/<eClassifiers[^>]*xsi:type="ecore:EClass"[^>]*name="([^"]+)"/g)]
    .map((m) => m[1]);
  const abstracts = [...text.matchAll(/<eClassifiers[^>]*xsi:type="ecore:EClass"[^>]*name="([^"]+)"[^>]*abstract="true"/g)]
    .map((m) => m[1]);
  // also abstract before name
  const abstracts2 = [...text.matchAll(/<eClassifiers[^>]*abstract="true"[^>]*name="([^"]+)"/g)]
    .map((m) => m[1]);
  const abstractSet = new Set([...abstracts, ...abstracts2]);
  const packages = [...text.matchAll(/<eSubpackages[^>]*name="([^"]+)"/g)].map((m) => m[1]);
  const containments = (text.match(/containment="true"/g) || []).length;
  const opposites = (text.match(/eOpposite="/g) || []).length;
  const derived = (text.match(/derived="true"/g) || []).length;
  const transient = (text.match(/transient="true"/g) || []).length;
  const ocl = (text.match(/http:\/\/www\.eclipse\.org\/emf\/2002\/Ecore\/OCL/g) || []).length
    + (text.match(/OCL/g) || []).length;
  const gmf = (text.match(/gmf\./g) || []).length;
  return {
    classes: classes.length,
    abstractClasses: abstractSet.size,
    subpackages: packages.length,
    containments,
    opposites,
    derived,
    transient,
    hasOclHints: ocl > 0,
    hasGmfHints: gmf > 0,
    classNames: classes.slice(0, 12),
  };
}

function countBlocks(htmlDir) {
  const blocksJs = collectFiles(htmlDir, (f) => f.endsWith('_blocks.js'));
  if (blocksJs.length === 0) return { blockTypes: 0, types: [], file: null };
  const text = readFileSync(blocksJs[0], 'utf8');
  const withMessage = [...text.matchAll(/"type"\s*:\s*"([^"]+)"[\s\S]{0,120}?"message0"/g)]
    .map((m) => m[1]);
  const unique = [...new Set(withMessage)];
  return { blockTypes: unique.length, types: unique, file: path.basename(blocksJs[0]) };
}

function main() {
  mkdirSync(workDir, { recursive: true });
  const classesDir = path.join(workDir, 'classes');
  compileProject(classesDir);
  const cp = [classesDir, path.join(eclipsePlugins, '*')].join(path.delimiter);

  const ecores = readdirSync(pruebasDir)
    .filter((n) => n.endsWith('.ecore'))
    .sort();

  const results = [];
  for (const name of ecores) {
    const ecorePath = path.join(pruebasDir, name);
    const base = name.replace(/\.ecore$/, '');
    const outDir = path.join(workDir, 'out', base);
    mkdirSync(outDir, { recursive: true });
    const logPath = path.join(workDir, 'out', `${base}.log`);
    const meta = summarizeEcore(ecorePath);
    console.log(`\n==== ${base} ====`);
    let status = 'GEN_OK';
    let errorTail = '';
    let logText = '';
    let warned = [];
    try {
      const stdout = execFileSync(java, [
        '-cp', cp,
        'io.github.plortinus.model2blockly.standalone.EcoreToBlocklyMain',
        ecorePath,
        outDir,
      ], { cwd: repoRoot, encoding: 'utf8', stdio: ['ignore', 'pipe', 'pipe'] });
      logText = stdout || '';
      writeFileSync(logPath, logText);
      warned = [...logText.matchAll(/^WARNING: (.+)$/gm)].map((m) => m[1]);
    } catch (err) {
      status = 'GEN_FAIL';
      logText = `${err.stdout || ''}\n${err.stderr || ''}\n${err.message || ''}`;
      writeFileSync(logPath, logText);
      errorTail = logText.slice(-1200);
      console.log('GEN_FAIL');
      console.log(errorTail);
    }

    const htmlDir = path.join(outDir, 'html');
    const standalone = collectFiles(htmlDir, (f) => f.endsWith('_standalone.html'));
    const blocks = existsSync(htmlDir) ? countBlocks(htmlDir) : { blockTypes: 0, types: [], file: null };
    const logBlocks = Number((logText.match(/(\d+) concrete block types/) || [])[1] || 0);
    const artifact = {
      name: base,
      ecore: name,
      status,
      ...meta,
      blockTypes: blocks.blockTypes || logBlocks,
      blockTypeNames: blocks.types || [],
      logConcreteBlocks: logBlocks,
      warnings: warned,
      standalone: standalone[0] ? path.relative(repoRoot, standalone[0]) : null,
      errorTail: status === 'GEN_FAIL' ? errorTail : undefined,
    };
    results.push(artifact);
    if (status === 'GEN_OK') {
      console.log(
        `GEN_OK blocks=${artifact.blockTypes} classes=${meta.classes} `
        + `containments=${meta.containments}`
        + (warned.length ? ` warnings=${warned.length}` : ''),
      );
    }
  }

  const okDirs = results
    .filter((r) => r.status === 'GEN_OK')
    .map((r) => path.join(workDir, 'out', r.name));
  if (okDirs.length > 0) {
    console.log(`\nRunning browser smoke on ${okDirs.length} editors ...`);
    try {
      execFileSync(process.execPath, [
        path.join(repoRoot, 'scripts', 'smoke-test-generated.mjs'),
        '--generic',
        '--allow-issues',
        ...okDirs,
      ], { cwd: repoRoot, stdio: 'inherit' });
    } catch (err) {
      console.log('SMOKE_FAIL (see above)');
    }
  }

  const reportPath = path.join(workDir, 'report.json');
  writeFileSync(reportPath, JSON.stringify(results, null, 2));
  console.log(`\nWrote ${reportPath}`);

  console.log('\n## Summary');
  for (const r of results) {
    console.log(
      `- ${r.name}: ${r.status} | classes=${r.classes} abs=${r.abstractClasses} `
      + `contain=${r.containments} opp=${r.opposites} blocks=${r.blockTypes}`
      + (r.warnings?.length ? ` warn=${r.warnings.length}` : '')
      + (r.hasOclHints ? ' [OCL]' : '')
      + (r.hasGmfHints ? ' [GMF]' : '')
      + (r.subpackages ? ` pkgs=${r.subpackages}` : ''),
    );
  }
}

main();
