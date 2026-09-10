# 基于 Blockly 官方编辑器的示例

这里保留三个便于理解的官方示例。每个示例都包含选取的 Blockly 官方源代码、
等价的 Ecore 与 `.m2b` 输入，以及 Model2Blockly 生成的完整 editor。

| 示例 | 官方 Blockly | Model2Blockly 输入 | 生成的 editor |
| --- | --- | --- | --- |
| Graph Demo | [`official.html`](../../evaluation/official-blockly/cases/E01_graph/baseline/official.html) | [`source.ecore`](../../evaluation/official-blockly/cases/E01_graph/source.ecore)、[`source.m2b`](../../evaluation/official-blockly/cases/E01_graph/source.m2b) | [`Graph_standalone.html`](../../evaluation/official-blockly/cases/E01_graph/generated/html/Graph_standalone.html) |
| Maze | [`official.html`](../../evaluation/official-blockly/cases/E03_maze/baseline/official.html) | [`source.ecore`](../../evaluation/official-blockly/cases/E03_maze/source.ecore)、[`source.m2b`](../../evaluation/official-blockly/cases/E03_maze/source.m2b) | [`Maze_standalone.html`](../../evaluation/official-blockly/cases/E03_maze/generated/html/Maze_standalone.html) |
| Turtle | [`official.html`](../../evaluation/official-blockly/cases/E07_turtle/baseline/official.html) | [`source.ecore`](../../evaluation/official-blockly/cases/E07_turtle/source.ecore)、[`source.m2b`](../../evaluation/official-blockly/cases/E07_turtle/source.m2b) | [`Turtle_standalone.html`](../../evaluation/official-blockly/cases/E07_turtle/generated/html/Turtle_standalone.html) |

三个例子分别覆盖小型自定义编辑器、带图片字段和语句块的游戏编辑器，以及包含
分类、字段和生成器的较大型编辑器。Maze 地图、Turtle 画布等领域运行时不属于
生成的 editor。

另外 7 个 Ecore metamodel 示例位于
[`ecore-structural`](../../evaluation/ecore-structural/README.md) 目录。
