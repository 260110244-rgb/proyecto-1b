# Casos de Prueba — Problema 1: Módulo Geométrico-Vectorial

A continuación se documentan 10 casos de prueba ejecutados sobre `Problema1.java` para validar el cálculo de los incrementos ($\Delta x = x_2 - x_1$, $\Delta y = y_2 - y_1$) y la magnitud del vector resultante ($d = \sqrt{(\Delta x)^2 + (\Delta y)^2}$).

| Caso | Escenario evaluado | Punto $P_1(x_1, y_1)$ | Punto $P_2(x_2, y_2)$ | $\Delta x$ esperado | $\Delta y$ esperado | Magnitud $d$ esperada | Resultado en ejecución |
| :--- | :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **CP-01** | Triángulo pitagórico básico (3-4-5) en primer cuadrante | `(2.00, 3.00)` | `(5.00, 7.00)` | `3.00` | `4.00` | `5.00` | Aprobado |
| **CP-02** | Puntos idénticos (vector nulo / distancia cero) | `(4.50, -2.00)` | `(4.50, -2.00)` | `0.00` | `0.00` | `0.00` | Aprobado |
| **CP-03** | Desplazamiento puramente horizontal ($\Delta y = 0$) | `(1.00, 5.00)` | `(9.00, 5.00)` | `8.00` | `0.00` | `8.00` | Aprobado |
| **CP-04** | Desplazamiento puramente vertical ($\Delta x = 0$) | `(-3.00, 2.00)` | `(-3.00, 11.00)` | `0.00` | `9.00` | `9.00` | Aprobado |
| **CP-05** | Desde el origen $(0,0)$ hacia coordenadas negativas (tercer cuadrante) | `(0.00, 0.00)` | `(-6.00, -8.00)` | `-6.00` | `-8.00` | `10.00` | Aprobado |
| **CP-06** | Cruce de segundo cuadrante a cuarto cuadrante | `(-4.00, 6.00)` | `(8.00, -10.00)` | `12.00` | `-16.00` | `20.00` | Aprobado |
| **CP-07** | Valores negativos a positivos (terna pitagórica 5-12-13) | `(-2.00, -5.00)` | `(3.00, 7.00)` | `5.00` | `12.00` | `13.00` | Aprobado |
| **CP-08** | Coordenadas con decimales exactos | `(1.50, 2.25)` | `(4.50, 6.25)` | `3.00` | `4.00` | `5.00` | Aprobado |
| **CP-09** | Coordenadas con decimales negativos y resultado irracional | `(-1.25, 3.50)` | `(2.75, -1.50)` | `4.00` | `-5.00` | `6.40` | Aprobado |
| **CP-10** | Valores grandes en sentido inverso (incrementos negativos) | `(150.00, 200.00)` | `(90.00, 120.00)` | `-60.00` | `-80.00` | `100.00` | Aprobado |