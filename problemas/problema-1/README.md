# Problema 1: Módulo Geométrico-Vectorial

## Descripción del Problema
Este módulo calcula el desplazamiento horizontal ($\Delta x$), el desplazamiento vertical ($\Delta y$) y la magnitud del vector resultante (distancia euclidiana en un plano cartesiano 2D) a partir de dos puntos ingresados por el usuario: un punto inicial $P_1(x_1, y_1)$ y un punto final $P_2(x_2, y_2)$.

### Fórmulas Aplicadas
* **Incremento en X:** $\Delta x = x_2 - x_1$
* **Incremento en Y:** $\Delta y = y_2 - y_1$
* **Magnitud del vector (distancia):** $d = \sqrt{(\Delta x)^2 + (\Delta y)^2}$

---

## Estructura de Archivos
* `src/Problema1.java`: Código fuente principal en Java.
* `pruebas/`: Carpeta reservada para los casos de prueba documentados en T08.

---

## Instrucciones de Compilación y Ejecución
Desde una terminal ubicada en la raíz del repositorio (`proyecto-1b`), ejecuta los siguientes comandos:

1. **Entrar al directorio del código fuente:**
   ```bash
   cd problemas/problema-1/src