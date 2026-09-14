import { FileBlob, PresentationFile } from "@oai/artifact-tool";
const p = await PresentationFile.importPptx(await FileBlob.load("/Users/wxy/model2blockly/output/model2blockly_defensa_con_m2b.pptx"));
for (let i = 0; i < p.slides.items.length; i++) {
  const s = p.slides.getItem(i);
  const title = s.shapes.items.map(x => x.text?.text).find(Boolean);
  const nums = s.shapes.items.filter(x => /^\d{1,2}$/.test((x.text?.text ?? "").trim())).map(x => ({text:x.text.text, frame:x.frame}));
  console.log(i+1, title, JSON.stringify(nums));
}
