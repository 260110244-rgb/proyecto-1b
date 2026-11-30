# Revisión final del proyecto integrador

**Fecha de revisión:** 30 de noviembre de 2026  
**Repositorio:** [260110244-rgb/proyecto-1b](https://github.com/260110244-rgb/proyecto-1b)  
**Rama revisada:** `revision/final`  
**Resultado:** **Pendiente de aprobación**

La revisión se realizó con base en los criterios de entrega de `docs/guia-actividad.docx`. Se verificó el estado disponible en la rama indicada; la revisión no sustituye la aprobación por otra persona ni la integración final de los cambios en `main`.

## Lista de verificación

| Criterio | Estado | Evidencia y observaciones |
|---|---|---|
| Entregables principales presentes | Cumple parcialmente | Existen `README.md`, `index.html`, `TAREAS.md`, la guía, los dos programas y sus documentos de problema y prueba, además de `presentacion/Proyecto_Integrador.pdf`. |
| Compilación y ejecución de los programas | Cumple parcialmente | Ambos archivos Java compilaron con `javac`. Se ejecutó una muestra por programa: el problema 1 calculó Δx = 3, Δy = 4 y distancia = 5; el problema 2, con monto 1000 y entradas p=1, q=0, calculó impuesto 80 y total 1080. Esto no sustituye la ejecución documentada de los veinte casos. |
| Diez casos manuales por problema | Pendiente | Hay diez filas en cada archivo, pero no se incluyen todos los datos que pide la guía: entradas completas, cálculo manual, salida obtenida y comparación explícita. En los casos del problema 2 no se registran los valores de p y q. |
| Correspondencia entre problema 2, código y pruebas | Pendiente | `Problema2.java` elige la tasa a partir de las proposiciones p y q. En cambio, el README del problema 2 y su tabla de pruebas describen tasas por rangos de monto (500 y 2000). Aclarar cuál es el enunciado correcto y hacer coincidir especificación, programa y los diez casos. |
| Página web, fotografías y enlaces internos | Pendiente | La página muestra “Pendiente de completar en T12” en resultados y conclusión. La ruta `img/integrantes/oswaldo.jpeg` no coincide en mayúsculas/minúsculas con el archivo versionado `img/integrantes/Oswaldo.jpeg`; puede fallar al publicar en GitHub Pages. |
| Datos de integrantes y páginas personales | Pendiente | En `index.html`, dos correos tienen `mailto:` con matrículas de ejemplo y dos enlaces personales usan dominios de ejemplo (`usuario2.github.io` y `usuario3.github.io`). El enlace de Luis tampoco coincide con la URL visible en la celda. Confirmar y corregir las direcciones reales. |
| Publicación del sitio | Pendiente | `TAREAS.md` indica que la URL de GitHub Pages está pendiente; no se puede validar la publicación final. |
| Documentación de los problemas | Pendiente | Los README de ambos problemas terminan después del comando `cd` y dejan sin cerrar el bloque de código. Faltan los comandos completos de compilación/ejecución y el ejemplo explicado que solicita la guía. |
| Comentario inicial en los archivos Java | Pendiente | Los archivos fuente no comienzan con el comentario de propósito, entradas y salidas requerido por la guía. |
| Presentación de doce minutos | Cumple parcialmente | El PDF existe. En `TAREAS.md`, la distribución de turnos aún asigna “Nombre” en vez de identificar a las personas; no se puede confirmar el ensayo ni la participación de todos. |
| Registro de tareas y evidencia | Pendiente | `TAREAS.md` conserva tareas T12–T16 como pendientes, responsables y revisores genéricos en varias filas, y el enlace del sitio sigue pendiente. Actualizar responsables, revisores, estados y PR con evidencia verificable. |
| Integración de la entrega en `main` | Pendiente | La revisión se encuentra en la rama `revision/final`. La integración de esta revisión y de cualquier corrección requiere el Pull Request correspondiente y su aprobación. |

## Correcciones necesarias antes de aprobar

1. Completar en `index.html` el análisis de resultados y la conclusión sustentados en las pruebas; publicar el sitio y registrar su URL.
2. Corregir los datos de integrantes, enlaces personales, correos y la ruta de la fotografía para que coincidan con los archivos y páginas reales.
3. Resolver la diferencia entre las reglas por proposiciones de `Problema2.java` y las reglas por rangos descritas en su documentación y pruebas.
4. Completar los dos README de problema y documentar los veinte casos con entradas, cálculo previo, resultado esperado, resultado obtenido y coincidencia; volver a ejecutar los casos contra la solución acordada.
5. Añadir a cada archivo Java el comentario inicial solicitado y completar en `TAREAS.md` responsables, revisores, enlaces de PR, estados y turnos de exposición.
6. Una vez corregido lo anterior, repetir esta verificación, registrar el resultado de la revisión por otra persona y asegurar que la entrega final quede integrada en `main`.

**Conclusión:** no se recomienda marcar la entrega final como integrada hasta resolver los puntos pendientes y verificar la versión publicada y la evidencia en `main`.