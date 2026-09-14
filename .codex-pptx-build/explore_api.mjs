import { FileBlob, PresentationFile } from "@oai/artifact-tool";
const sourcePath = "/Users/wxy/model2blockly/model2blockly_defensa_eval_oral_corto_source.pptx";
const p = await PresentationFile.importPptx(await FileBlob.load(sourcePath));
const s = p.slides.getItem(8);
console.log("slide keys", Object.keys(s));
console.log("shape count", s.shapes.items.length);
for (const [i, sh] of s.shapes.items.entries()) {
  const keys = Object.keys(sh);
  let txt = null;
  try { txt = sh.text?.text ?? sh.text ?? null; } catch {}
  console.log(i, keys, sh.name, sh.geometry, sh.frame, typeof txt === "string" ? txt : String(txt));
}
