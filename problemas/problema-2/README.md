# Problema 2: Evaluador de Impuestos

## Descripción del Problema
Este módulo calcula el impuesto correspondiente y el monto total a pagar a partir de un subtotal o ingreso ingresado por el usuario, aplicando una escala progresiva de tasas impositivas (`0%`, `8%` y `16%`) mediante estructuras condicionales.

### Reglas de Cálculo Aplicadas
| Rango del Monto Base | Tasa Aplicada | Fórmula de Impuesto | Total a Pagar |
| :--- | :---: | :---: | :---: |
| Montos menores o iguales al límite exento | **0%** | $\text{Impuesto} = \text{Monto} \times 0.00$ | $\text{Monto} + \text{Impuesto}$ |
| Montos en rango intermedio / frontera | **8%** | $\text{Impuesto} = \text{Monto} \times 0.08$ | $\text{Monto} + \text{Impuesto}$ |
| Montos superiores al límite intermedio | **16%** | $\text{Impuesto} = \text{Monto} \times 0.16$ | $\text{Monto} + \text{Impuesto}$ |

---

## Estructura de Archivos
* `src/Problema2.java`: Código fuente principal en Java.
* `pruebas/`: Carpeta reservada para los casos de prueba documentados en T11.

---

## Instrucciones de Compilación y Ejecución
Desde una terminal ubicada en la raíz del repositorio (`proyecto-1b`), ejecuta los siguientes comandos:

1. **Entrar al directorio del código fuente:**
   ```bash
   cd problemas/problema-2/src