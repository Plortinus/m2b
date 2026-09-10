# Evaluation examples

这里仅保留论文和演示时需要直接查看的输入与生成结果，不包含评估框架、
中间统计数据或重复截图。

## 7 个 metamodel 示例

[`ecore-structural/`](ecore-structural/README.md) 中每个案例只包含：

- 原始 `.ecore`；
- Model2Blockly 的完整 `generated/` 输出。

## 3 个 Blockly 官方示例

[`official-blockly/`](official-blockly/README.md) 保留 Graph、Maze 和 Turtle。
每个案例只包含：

- `baseline/upstream/`：从 Blockly 官方项目截取的源代码；
- `baseline/official.html`：由这些官方源代码组装的可运行 Blockly 页面；
- `source.ecore` 与 `source.m2b`：两种 Model2Blockly 输入；
- `generated/`：Model2Blockly 生成的可运行 editor；
- 案例运行所需的静态资源（仅 Maze）。

更完整的产品演示位于 [`examples/`](../examples/README.md) 和
[`docs/`](../docs/README.md)。
