# Proyecto Integrador 1B — Programa de Cálculo Geométrico-Vectorial y Evaluador de Impuestos

Proyecto académico desarrollado por estudiantes de **Ingeniería en Tecnologías de la Información y Comunicaciones (ITSOEH)** enfocado en el desarrollo modular en Java, validación mediante pruebas documentadas y flujo de trabajo colaborativo con Git, Pull Requests y GitHub Pages.

---

## Enlaces del Proyecto
* **Repositorio en GitHub:** [https://github.com/260110244-rgb/proyecto-1b](https://github.com/260110244-rgb/proyecto-1b)
* **Sitio Web Publicado (GitHub Pages):** [https://260110244-rgb.github.io/proyecto-1b/](https://260110244-rgb.github.io/proyecto-1b/)

---

## Módulos Desarrollados

1. **Problema 1 — Módulo Geométrico-Vectorial (`problemas/problema-1/`)**
   * Calcula incrementos cartesianos ($\Delta x = x_2 - x_1$, $\Delta y = y_2 - y_1$) y la magnitud del vector resultante ($d = \sqrt{(\Delta x)^2 + (\Delta y)^2}$) en un plano 2D.
   * Incluye código fuente (`src/Problema1.java`), guía de ejecución (`README.md`) y 10 casos de prueba (`pruebas/casos-de-prueba.md`).
2. **Problema 2 — Módulo Financiero-Lógico / Evaluador de Impuestos (`problemas/problema-2/`)**
   * Automatiza la asignación de tasas impositivas mediante lógica proposicional sobre dos variables ($p$: estudiante acreditado, $q$: equipo educativo), aplicando exención del **0%** ($p \land q$), impuesto subvencionado del **8%** ($p \oplus q$) e impuesto general del **16%** ($\neg p \land \neg q$).
   * Incluye código fuente (`src/Problema2.java`), guía de ejecución (`README.md`) y 10 casos de prueba (`pruebas/casos-de-prueba.md`).

---

## Estructura del Repositorio

```text
proyecto-1b/
├── css/
│   └── estilos.css             # Hoja de estilos del sitio web
├── img/
│   └── integrantes/            # Fotografías formales del equipo
├── problemas/
│   ├── problema-1/
│   │   ├── pruebas/
│   │   │   └── casos-de-prueba.md
│   │   ├── src/
│   │   │   └── Problema1.java
│   │   └── README.md
│   └── problema-2/
│       ├── pruebas/
│       │   └── casos-de-prueba.md
│       ├── src/
│       │   └── Problema2.java
│       └── README.md
├── index.html                  # Página principal del proyecto (GitHub Pages)
├── README.md                   # Documentación general del repositorio
└── TAREAS.md                   # Control y asignación de tareas del equipo


Nombre Completo,Matrícula,Correo Institucional,Página Personal (GitHub Pages)
Luis Fernando Cruz Ballesteros,260110244,260110244@itsoeh.edu.mx,https://260110244-rgb.github.io/Luis-F/
Oswaldo Sotuyo Mata,260110596,260110596@itsoeh.edu.mx,https://oswaldososma03.github.io/ProyectoComunista/
Luis Antonio Reyes León,260110690,260110690@itsoeh.edu.mx,https://260110690-alt.github.io/Mi-_Pagina_LuisAntonio/