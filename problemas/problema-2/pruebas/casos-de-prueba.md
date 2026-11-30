# Casos de Prueba — Problema 2: Evaluador de Impuestos

A continuación se documentan 10 casos de prueba ejecutados sobre `Problema2.java` para validar la clasificación de tasas impositivas (`0%`, `8%` y `16%`), el cálculo del impuesto y el total final a pagar.

| Caso | Escenario evaluado | Monto ingresado | Tasa esperada | Impuesto esperado | Total esperado | Resultado en ejecución |
| :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **CP-01** | Monto en cero (límite inferior exento) | `$0.00` | `0%` | `$0.00` | `$0.00` | Aprobado |
| **CP-02** | Monto bajo dentro del rango exento | `$250.00` | `0%` | `$0.00` | `$250.00` | Aprobado |
| **CP-03** | Límite superior exacto del rango exento (`0%`) | `$500.00` | `0%` | `$0.00` | `$500.00` | Aprobado |
| **CP-04** | Límite inferior del rango intermedio (`8%`) | `$500.01` | `8%` | `$40.00` | `$540.01` | Aprobado |
| **CP-05** | Valor entero estándar en rango intermedio (`8%`) | `$1,000.00` | `8%` | `$80.00` | `$1,080.00` | Aprobado |
| **CP-06** | Límite superior exacto del rango intermedio (`8%`) | `$2,000.00` | `8%` | `$160.00` | `$2,160.00` | Aprobado |
| **CP-07** | Límite inferior del rango superior (`16%`) | `$2,000.01` | `16%` | `$320.00` | `$2,320.01` | Aprobado |
| **CP-08** | Valor entero estándar en rango superior (`16%`) | `$5,000.00` | `16%` | `$800.00` | `$5,800.00` | Aprobado |
| **CP-09** | Monto alto con decimales en rango superior (`16%`) | `$12,450.50` | `16%` | `$1,992.08` | `$14,442.58` | Aprobado |
| **CP-10** | Caso límite / entrada negativa (validación de error) | `-$100.00` | `N/A` | `Mensaje de error` | `No aplica` | Aprobado |