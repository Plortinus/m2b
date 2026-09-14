import fs from "node:fs/promises";
import path from "node:path";
import crypto from "node:crypto";
import { pathToFileURL } from "node:url";
import { FileBlob, PresentationFile } from "@oai/artifact-tool";

const SKILL_DIR = "/Users/wxy/.codex/plugins/cache/openai-primary-runtime/presentations/26.905.11957/skills/presentations";
const workspaceDir = "/Users/wxy/model2blockly";
const sourcePath = path.join(workspaceDir, "model2blockly_defensa_eval_oral_corto_source.pptx");
const buildDir = path.join(workspaceDir, ".codex-pptx-build");
const stagingDir = path.join(workspaceDir, ".codex-finalizer");
const outputDir = path.join(workspaceDir, "output");
const finalPath = path.join(outputDir, "model2blockly_defensa_con_m2b_v2.pptx");
const candidatePath = path.join(stagingDir, "candidate-con-m2b-v2.pptx");

await fs.mkdir(buildDir, { recursive: true });
await fs.mkdir(stagingDir, { recursive: true });
await fs.mkdir(outputDir, { recursive: true });

const presentation = await PresentationFile.importPptx(await FileBlob.load(sourcePath));
const architectureSlide = presentation.slides.getItem(7);
const transformationSlide = presentation.slides.getItem(8);
const slide = transformationSlide.duplicate();
slide.moveTo(8);

// Keep the copied light-slide frame, heading styles, and footer. Remove only
// the transformation-specific content, then repurpose the copied headings.
const copiedShapes = [...slide.shapes.items];
copiedShapes[4].text = "LENGUAJE .M2B";
copiedShapes[5].text = "Un lenguaje textual para describir el dominio";
copiedShapes[9].text = "9";
for (const shape of copiedShapes.slice(10)) shape.delete();

function addShape({ geometry = "textbox", left, top, width, height, fill = "none", line = { fill: "none", width: 0 }, radius, name }) {
  return slide.shapes.add({
    geometry,
    name,
    position: { left, top, width, height },
    fill,
    line,
    ...(radius !== undefined ? { borderRadius: radius } : {}),
  });
}

function addText(text, { left, top, width, height, fontSize = 28, color = "#102A43", bold = false, align = "left", valign = "middle", fill = "none", line = { fill: "none", width: 0 }, insets = { top: 0, right: 0, bottom: 0, left: 0 }, radius, typeface = "Helvetica Neue", name }) {
  const shape = addShape({ geometry: "textbox", left, top, width, height, fill, line, radius, name });
  shape.text = text;
  shape.text.style = {
    typeface,
    fontSize,
    color,
    bold,
    alignment: align,
    verticalAlignment: valign,
    autoFit: "none",
    wrap: "square",
    insets,
  };
  return shape;
}

// Code example.
addText("EJEMPLO", { left: 78, top: 164, width: 420, height: 30, fontSize: 24, color: "#60758A", bold: true });
addShape({ geometry: "roundRect", left: 74, top: 202, width: 532, height: 324, fill: "#FFFFFF", line: { style: "solid", fill: "#1464A0", width: 1.5 }, radius: 10 });
addShape({ geometry: "rect", left: 74, top: 202, width: 8, height: 324, fill: "#13A8D3", radius: 4 });
addText(
  "domain SimpleApp\n\nclass App {\n  attribute name : string\n  contains Page pages [1..5]\n}\n\nclass Page {\n  attribute title : string\n}",
  { left: 102, top: 220, width: 476, height: 286, fontSize: 24, color: "#102A43", valign: "top", typeface: "Arial", insets: { top: 5, right: 4, bottom: 4, left: 4 } },
);

// Two concise explanatory blocks.
addText("DOS FUNCIONES", { left: 660, top: 164, width: 500, height: 30, fontSize: 24, color: "#60758A", bold: true });
addShape({ geometry: "roundRect", left: 656, top: 202, width: 550, height: 138, fill: "#FFFFFF", line: { style: "solid", fill: "#1464A0", width: 1.5 }, radius: 10 });
addText("DESCRIBE EL DOMINIO", { left: 686, top: 220, width: 490, height: 30, fontSize: 23, color: "#1464A0", bold: true });
addText("Clases, atributos, relaciones y cardinalidades", { left: 686, top: 254, width: 490, height: 62, fontSize: 28, color: "#102A43", bold: true, valign: "top" });

addShape({ geometry: "roundRect", left: 656, top: 364, width: 550, height: 162, fill: "#DFF3F8", line: { style: "solid", fill: "#13A8D3", width: 1.5 }, radius: 10 });
addText("CONFIGURA EL EDITOR", { left: 686, top: 384, width: 490, height: 30, fontSize: 23, color: "#0F8EB8", bold: true });
addText("Categorías, colores, etiquetas y reglas de validación", { left: 686, top: 420, width: 490, height: 78, fontSize: 28, color: "#102A43", bold: true, valign: "top" });

// Reinforce the connection with the architecture slide.
addShape({ geometry: "roundRect", left: 126, top: 560, width: 1028, height: 64, fill: "#E4F3ED", line: { style: "solid", fill: "#198F6B", width: 1.5 }, radius: 10 });
addText("Ecore y .m2b se transforman en el mismo modelo EditorSpec", { left: 150, top: 572, width: 980, height: 40, fontSize: 27, color: "#198F6B", bold: true, align: "center" });

slide.speakerNotes.textFrame.setText(
  "Antes de continuar, voy a explicar brevemente qué es .m2b.\n\n" +
  "Es un pequeño lenguaje textual creado en este trabajo como alternativa a Ecore. Permite describir las clases del dominio, sus atributos, sus relaciones y sus cardinalidades. También permite personalizar el editor, por ejemplo, con categorías, colores y etiquetas.\n\n" +
  "En este ejemplo, una aplicación contiene entre una y cinco páginas. Después, esta descripción se transforma en el mismo modelo EditorSpec que acabamos de ver."
);

architectureSlide.speakerNotes.textFrame.setText(
  "Model2Blockly admite dos entradas: Ecore y .m2b.\n\n" +
  "Las dos entradas se convierten en un modelo común, EditorSpec. Ahí se guarda toda la información que necesita el generador: qué bloques hay, qué campos tienen, cómo se conectan, cómo se organizan en categorías y qué reglas deben cumplir.\n\n" +
  "La ventaja es que, una vez tenemos EditorSpec, usamos el mismo generador para las dos rutas. Antes de ver las reglas de transformación, voy a explicar brevemente qué es .m2b."
);

// Renumber the original slides that follow the insertion. Resolve textboxes
// through inspect anchors so imported PowerPoint text is updated reliably.
const numberSnapshot = await presentation.inspect({
  kind: "textbox",
  include: "id,slide,text,bbox",
  maxChars: 50000,
});
for (const line of numberSnapshot.ndjson.split("\n")) {
  if (!line.trim()) continue;
  const record = JSON.parse(line);
  const bbox = record.bbox ?? [];
  if (record.slide >= 10 && /^\d{1,2}$/.test((record.text ?? "").trim()) && bbox[0] >= 1150 && bbox[1] >= 650) {
    presentation.resolve(record.id).text = String(record.slide);
  }
}

// Verification artifacts for the new slide and its neighbors.
for (const n of [8, 9, 10]) {
  const current = presentation.slides.getItem(n - 1);
  const png = await current.export({ format: "png", scale: 1.5 });
  await fs.writeFile(path.join(buildDir, `after-slide-${n}.png`), new Uint8Array(await png.arrayBuffer()));
  const layout = await current.export({ format: "layout" });
  await fs.writeFile(path.join(buildDir, `after-slide-${n}.layout.json`), await layout.text());
}

const snapshot = await presentation.inspect({
  kind: "deck,slide,textbox,shape,notes,layout",
  maxChars: 50000,
});
await fs.writeFile(path.join(buildDir, "after-inspect.ndjson"), snapshot.ndjson);

await (await PresentationFile.exportPptx(presentation)).save(candidatePath);

const { finalizePresentation } = await import(pathToFileURL(
  path.join(SKILL_DIR, "container_tools/artifact_tool_utils.mjs"),
).href);
const sourceBytes = await fs.readFile(sourcePath);
const sourceSha256 = crypto.createHash("sha256").update(sourceBytes).digest("hex");

const result = await finalizePresentation({
  workspaceDir,
  candidatePath,
  finalPath,
  pythonExecutable: "/Users/wxy/.cache/codex-runtimes/codex-primary-runtime/dependencies/python/bin/python3",
  integrityValidatorPath: path.join(SKILL_DIR, "container_tools/inspect_presentation_package_integrity.py"),
  layoutValidatorPath: path.join(SKILL_DIR, "container_tools/inspect_presentation_layout_geometry.py"),
  layoutArgs: [
    "--expected-slide-size-emu", "12192000,6858000",
    "--validate-bullet-geometry",
    "--validate-heading-fit",
  ],
  explicitTotalSlideCount: 19,
  requiredNativeTableOwnerSlides: [],
  requiredNativeChartOwnerSlides: [],
  fontPolicy: {
    basis: "reference",
    families: ["Arial", "Helvetica Neue"],
    referencePath: sourcePath,
    referenceSha256: sourceSha256,
  },
  verifyArtifactToolImport: true,
  receiptPath: path.join(stagingDir, "model2blockly_defensa_con_m2b_v2.validation.json"),
});

console.log(JSON.stringify({ finalPath, result }, null, 2));
