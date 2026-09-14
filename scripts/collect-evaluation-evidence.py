"""Preserve historical evidence and audit current Ecore structure without regenerating editors."""
from pathlib import Path
import subprocess, json, hashlib, xml.etree.ElementTree as ET
from datetime import datetime, timezone

ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / 'evaluation/evidence'
REV = subprocess.check_output(['git', 'rev-parse', '408d02c'], cwd=ROOT, text=True).strip()
SNAP = OUT / 'snapshot-408d02c'
CASES = ['E01_graph', 'E03_maze', 'E07_turtle']
paths = subprocess.check_output(['git', 'ls-tree', '-r', '--name-only', REV, 'evaluation'], cwd=ROOT, text=True).splitlines()
selected = []
for p in paths:
    if p.startswith('evaluation/official-blockly/'):
        rest = p.split('evaluation/official-blockly/')[1]
        if not rest.startswith('cases/'):
            selected.append(p)
        elif rest.split('/')[1] in CASES and not any(x in p for x in ['/generated/', '/generated-ecore/', '/screenshots/', '/assets/']):
            selected.append(p)
    elif p.endswith('original-evaluation-record.json') or (p.startswith('evaluation/ecore-structural/') and p.endswith('generation-log.txt')):
        selected.append(p)
files = []
for p in selected:
    raw = subprocess.check_output(['git', 'show', f'{REV}:{p}'], cwd=ROOT)
    dest = SNAP / p
    dest.parent.mkdir(parents=True, exist_ok=True)
    dest.write_bytes(raw)
    current = ROOT / p
    sha = hashlib.sha256(raw).hexdigest()
    state = 'Ausente actualmente / 当前已移除'
    if current.is_file():
        state = 'Igual / 相同' if hashlib.sha256(current.read_bytes()).hexdigest() == sha else 'Diferente / 不同'
    files.append([p, str(dest.relative_to(ROOT)), len(raw), sha, state])

XSI = '{http://www.w3.org/2001/XMLSchema-instance}type'
detail = []
source_files = []
for folder in sorted((ROOT / 'evaluation/ecore-structural/cases').iterdir()):
    if not folder.is_dir(): continue
    ecores = list(folder.glob('*.ecore'))
    xmis = list((folder / 'generated/intermediate').glob('*.xmi'))
    if not ecores or not xmis: continue
    ep, xp = ecores[0], xmis[0]
    src, dst = ET.parse(ep).getroot(), ET.parse(xp).getroot()
    classes = [e for e in src.iter('eClassifiers') if e.get(XSI, '').endswith('EClass')]
    byname = {c.get('name'): c for c in classes}
    blocks = {b.get('typeName'): b for b in dst.iter('blockTypes')}
    def ancestors(c, seen=None):
        seen = set() if seen is None else seen
        for ref in c.get('eSuperTypes', '').split():
            name = ref.split('/')[-1]
            if name in byname and name not in seen:
                seen.add(name)
                ancestors(byname[name], seen)
        return seen
    for c in classes:
        name = c.get('name')
        abstract = c.get('abstract') == 'true' or c.get('interface') == 'true'
        included = 0 if abstract else 1
        b = blocks.get(name)
        matched = 1 if included and b is not None and b.get('abstract') != 'true' else 0
        detail.append([folder.name, 'Clase', name, name, included, matched,
                       'Excluido / 排除' if abstract else ('Presente / 存在' if matched else 'No localizado / 未找到'),
                       'Abstracta/interfaz: no instanciable' if abstract else 'Tipo concreto presente en EditorSpec; no prueba semántica',
                       str(ep.relative_to(ROOT)), 'EClass:' + name, str(xp.relative_to(ROOT)), name if b is not None else ''])
        for f in c.findall('eStructuralFeatures'):
            isattr = f.get(XSI, '').endswith('EAttribute')
            typ = 'Atributo' if isattr else ('Contencion' if f.get('containment') == 'true' else 'Referencia')
            flags = [k for k in ['derived', 'transient', 'volatile'] if f.get(k) == 'true']
            if f.get('changeable') == 'false': flags.append('changeable=false')
            tag = 'fields' if isattr else ('statementInputs' if typ == 'Contencion' else 'referenceFields')
            candidates = [n for n, cls in byname.items() if n == name or name in ancestors(cls)]
            destinations = [n + '.' + f.get('name') for n in candidates if n in blocks and any(e.get('name') == f.get('name') for e in blocks[n].findall(tag))]
            inc, found = int(not flags), int(bool(destinations) and not flags)
            detail.append([folder.name, typ, name, f.get('name'), inc, found,
                           'Excluido / 排除' if flags else ('Presente / 存在' if found else 'No localizado / 未找到'),
                           ', '.join(flags) if flags else 'Presencia por nombre y clase de elemento; declaración contada una vez, sin duplicar herencia',
                           str(ep.relative_to(ROOT)), 'EClass:' + name + '/feature:' + f.get('name'), str(xp.relative_to(ROOT)), ', '.join(destinations)])
    for p in [ep, xp]:
        raw = p.read_bytes()
        dest = OUT / 'current-structural' / p.relative_to(ROOT)
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_bytes(raw)
        source_files.append([str(p.relative_to(ROOT)), str(dest.relative_to(ROOT)), len(raw), hashlib.sha256(raw).hexdigest(), 'Instantánea actual / 当前快照'])

thesis = {'MindMap':[2,4,2,2], 'wizards':[8,11,4,3], 'SecurityPolicy':[7,7,7,5], 'StateMachines':[8,8,5,2], 'LogicCircuit':[8,1,5,4], 'simplebpmn':[12,1,1,2], 'umldiagram':[17,7,15,25]}
data = {'historicalCommit':REV, 'workingCommit':subprocess.check_output(['git','rev-parse','HEAD'],cwd=ROOT,text=True).strip(),
        'capturedAt':datetime.now(timezone.utc).isoformat(), 'cases':CASES, 'files':files + source_files,
        'structural':detail, 'thesisStructural':thesis}
OUT.mkdir(parents=True,exist_ok=True)
(OUT / 'evidence-data.json').write_text(json.dumps(data,ensure_ascii=False,indent=2))
print(json.dumps({'archivedFiles':len(files),'structuralRows':len(detail),'counts':{c:{t:[sum(r[4] for r in detail if r[0]==c and r[1]==t),sum(r[5] for r in detail if r[0]==c and r[1]==t)] for t in ['Clase','Atributo','Contencion','Referencia']} for c in thesis}},ensure_ascii=False,indent=2))
