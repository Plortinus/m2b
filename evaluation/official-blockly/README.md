# Official Blockly examples

这里保留三个具有代表性的 Blockly 官方示例，用于对照官方源代码与
Model2Blockly 的 Ecore、文本 DSL 和生成 editor：

- [Graph Demo](cases/E01_graph/)
- [Maze](cases/E03_maze/)
- [Turtle](cases/E07_turtle/)

每个目录中的 `baseline/upstream/` 是官方源代码快照，
`baseline/official.html` 是官方对照页面，`source.ecore` 和 `source.m2b`
是两种输入，`generated/` 是 Model2Blockly 的完整生成结果。

直接双击每个案例的 `baseline/official.html` 即可打开；页面通过 CDN 加载
Blockly，因此首次查看需要联网。每个官方页面右上角都可在新标签页打开相应的
Model2Blockly 生成版。
