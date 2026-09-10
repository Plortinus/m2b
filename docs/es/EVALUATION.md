# Ejemplos basados en editores Blockly oficiales

Tres ejemplos compactos permiten comparar fácilmente editores Blockly
existentes con el resultado de Model2Blockly. Cada ejemplo conserva los
fragmentos seleccionados del código oficial, entradas Ecore y `.m2b`
equivalentes y el editor generado completo.

| Ejemplo | Blockly oficial | Entradas Model2Blockly | Editor generado |
| --- | --- | --- | --- |
| Graph Demo | [`official.html`](../../evaluation/official-blockly/cases/E01_graph/baseline/official.html) | [`source.ecore`](../../evaluation/official-blockly/cases/E01_graph/source.ecore), [`source.m2b`](../../evaluation/official-blockly/cases/E01_graph/source.m2b) | [`Graph_standalone.html`](../../evaluation/official-blockly/cases/E01_graph/generated/html/Graph_standalone.html) |
| Maze | [`official.html`](../../evaluation/official-blockly/cases/E03_maze/baseline/official.html) | [`source.ecore`](../../evaluation/official-blockly/cases/E03_maze/source.ecore), [`source.m2b`](../../evaluation/official-blockly/cases/E03_maze/source.m2b) | [`Maze_standalone.html`](../../evaluation/official-blockly/cases/E03_maze/generated/html/Maze_standalone.html) |
| Turtle | [`official.html`](../../evaluation/official-blockly/cases/E07_turtle/baseline/official.html) | [`source.ecore`](../../evaluation/official-blockly/cases/E07_turtle/source.ecore), [`source.m2b`](../../evaluation/official-blockly/cases/E07_turtle/source.m2b) | [`Turtle_standalone.html`](../../evaluation/official-blockly/cases/E07_turtle/generated/html/Turtle_standalone.html) |

Los ejemplos cubren un editor personalizado pequeño, un editor de juego con
campos de imagen y bloques de sentencia, y un editor mayor con categorías,
campos y generadores. Los runtimes de dominio, como el mapa de Maze y el lienzo
de Turtle, no forman parte del editor generado.

Hay otros siete ejemplos de metamodelos Ecore en el directorio
[`ecore-structural`](../../evaluation/ecore-structural/README.md).
