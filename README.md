# Parking DAW — Gestión de Aparcamiento (Matriz 3x5)

Práctica de **Entornos de Desarrollo** (1º DAW) desarrollada en Java para gestionar la ocupación de un aparcamiento estructurado en **3 plantas y 5 plazas por planta** (`int[3][5]`).

## Funcionalidades del programa
- **Registro de ocupación:** solicita por consola el estado de cada plaza (`0 = libre`, `1 = ocupada`) validando la entrada del usuario.
- **Visualización del estado:** muestra la cuadrícula completa del parking por plantas y plazas.
- **Control de disponibilidad:** calcula y muestra el número total de plazas libres y ocupadas.

## Estructura del repositorio
- `Parking DAW/Parking.java`: código fuente principal en Java.
- `.gitignore`: exclusión de archivos compilados (`.class`), configuraciones de IDE y documentos locales.
- `README.md`: documentación general del proyecto.

## Flujo de trabajo con Git y GitHub
- Inicialización del repositorio local en la rama `main` y configuración de `.gitignore`.
- Registro de cambios mediante *commits* atómicos siguiendo convención semántica (`chore:`, `feat:`, `docs:`).
- Uso de `git revert` para deshacer un cambio de prueba manteniendo la trazabilidad del historial.
- Etiquetado de versión estable (`v1.0`) y publicación del repositorio en GitHub.

## Autor
- **Josué** — [Repositorio en GitHub](https://github.com/Amiilon/entornos-parking-daw)