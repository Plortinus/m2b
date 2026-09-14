# Evidencias de evaluación / 评估证据

Esta carpeta conserva los registros que sustentan los resultados de la memoria y una revisión posterior de sus recuentos. La recuperación de los registros no constituye una nueva ejecución de los experimentos en navegador.

本目录保留论文统计的原始记录，以及后续重新计数和静态复核结果。恢复历史记录不等于重新执行浏览器实验。

## Libro de consulta / 查看表格

El archivo `outputs/01a09c63-6ecb-71b3-9543-d8ae2f396061/evaluacion_evidencias_es_zh.xlsx`, desde la raíz del proyecto, contiene:

- **Resumen**: líneas de código, paridad por capa, comparación de rutas y cobertura estructural. Los resultados se calculan con fórmulas a partir del detalle.
- **Fuentes_LOC**: 20 registros de fragmentos oficiales y fuentes `.m2b`, inclusión, líneas, bytes, ubicación original, commit y SHA256.
- **Paridad**: 731 propiedades comparadas, con valores esperados y obtenidos, estado, motivo y localizador JSON. 655 corresponden al editor y 76 a generadores.
- **Rutas**: seis secciones presentes comparadas por caso y una fila adicional sobre `loadability`, que aparece en el informe histórico pero no como campo independiente de los descriptores.
- **Ecore**: 195 clases/features declaradas. 183 se incluyen y se localizan en EditorSpec; 12 se excluyen por reglas explícitas. La búsqueda comprueba presencia por nombre y categoría, no toda la semántica.
- **Archivos**: ubicación, copia preservada, tamaño, SHA256 y comparación con el archivo actual.
- **Metodo**: criterios, límites y explicación en español y chino.

## Procedencia y verificación / 来源与复核

- `snapshot-408d02c/`: copias sin modificar de registros recuperados del commit `408d02ca43495e73e02416c3c721988a8026ff14`. Incluye las fuentes y resultados de Graph, Maze y Turtle, así como protocolo, manifest, código de evaluación y registros estructurales históricos.
- `current-structural/`: copias de los siete Ecore y sus EditorSpec actuales al recoger la evidencia. Están identificadas por SHA256 en `evidence-data.json`.
- `evidence-data.json`: fecha de recuperación, commits, inventario de archivos y comprobación estructural detallada.
- `recheck-results.json`: nuevo recuento de fuentes históricas con las funciones originales, agregación de estados de comparación y revisión de los descriptores archivados.

Los resultados verificados son 1176 LOC oficiales frente a 291 LOC `.m2b`, y paridad del editor de 77/91, 111/137 y 349/427. La capa de generadores se mantiene separada. Las siete comparaciones estructurales coinciden con la tabla 6.2 de la memoria.

论文表 6.6 的匹配率对应 **editor** 层，不能与 **generators** 层混用。`partial` 和 `unsupported` 不从分母删除；`excluded` 不进入适用项分母。恢复的原始 protocol 和 aggregate 涉及十个历史案例，本工作簿只汇总论文选定的三个案例。

## Límites de los registros / 证据限制

No se han vuelto a generar los editores ni a ejecutar las pruebas de navegador. La paridad conserva las clasificaciones originales; se han verificado su agregación y coherencia, no se ha revalidado cada juicio contra un navegador actual.

El registro antiguo `original-evaluation-record.json` contiene un listado de nombres anómalo para MindMap (`Map`, `input_statement`). Se conserva íntegro por trazabilidad, pero no se usa para calcular la cobertura actual. La hoja Ecore se obtiene de los archivos Ecore y EditorSpec.

这些证据支持统计的可追溯性，不能把“源码更短”升级为“已证明更省时间”，也不能把“元素均存在”升级为“完整语义等价”。

Para reconstruir todo el experimento histórico, utilice un checkout independiente del commit indicado y sus instrucciones originales. Los scripts históricos de diez casos no se deben ejecutar directamente sobre este paquete parcial de tres casos.
