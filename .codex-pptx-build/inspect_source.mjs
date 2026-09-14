import fs from "node:fs/promises";
import { FileBlob, PresentationFile } from "@oai/artifact-tool";

const sourcePath = "/Users/wxy/model2blockly/model2blockly_defensa_eval_oral_corto_source.pptx";
const outDir = "/Users/wxy/model2blockly/.codex-pptx-build/source-previews";
await fs.mkdir(outDir, { recursive: true });

const presentation = await PresentationFile.importPptx(await FileBlob.load(sourcePath));
const snapshot = await presentation.inspect({
  kind: "deck,slide,textbox,shape,image,table,chart,notes,layout",
  maxChars: 50000,
});
await fs.writeFile(`${outDir}/inspect.ndjson`, snapshot.ndjson);

for (const n of [7, 8, 9, 10]) {
  const slide = presentation.slides.getItem(n - 1);
  const png = await slide.export({ format: "png", scale: 1.5 });
  await fs.writeFile(`${outDir}/slide-${n}.png`, new Uint8Array(await png.arrayBuffer()));
  const layout = await slide.export({ format: "layout" });
  await fs.writeFile(`${outDir}/slide-${n}.layout.json`, await layout.text());
}

console.log(JSON.stringify({ slides: presentation.slides.items.length, masters: presentation.masters.items.length, layouts: presentation.layouts.items.length }));
