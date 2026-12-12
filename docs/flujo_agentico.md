# Flujo Agéntico de Desarrollo

## Objetivo y Entradas del Flujo

- **Objetivo:** Implementar en Java 17 el patrón Decorator para ampliar una atención de solicitud con servicios opcionales combinables, sin subclases por combinación.
- **Entradas:** Caso de uso y criterios de aceptación de Decorator; proyecto personal: sistema de atención y seguimiento de solicitudes.

## Pasos, Agentes, Herramientas y Artefactos Generados

| Paso | Rol / Agente | Herramienta | Archivos generados |
|---|---|---|---|
| 1. Análisis del dominio | Analista | Asistente IA (Claude) | Servicios opcionales combinables sobre una atención base, con descripción y costo observables |
| 2. Diseño | Arquitecto | Asistente IA (Claude) | Interfaz `Atencion`, decorador base abstracto y cuatro decoradores, uno de ellos sensible al orden (descuento) |
| 3. Modelado UML | Modelador UML | Generador SVG | `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg` |
| 4. Implementación | Implementador | JDK (javac / java) | 8 archivos en `src/main/java/mx/solicitudes/` |
| 5. Verificación y QA | Agente de Pruebas | JVM | `PruebasDecorator.java`, `docs/salida_ejecucion.txt`, `docs/salida_pruebas.txt` |
| 6. Documentación | Documentador | Markdown + Python (PDF) | `README.md`, `docs/flujo_agentico.md`, `docs/infografia_patron.pdf` |

## Validación Humana del Flujo de Trabajo Asistido

- [ ] Compilé con javac en JDK 17+ y ejecuté Aplicacion y PruebasDecorator sin errores.
- [ ] Verifiqué los costos y descripciones combinados, el efecto del orden y las validaciones de los decoradores.
- [ ] Revisé que los UML (solo .svg en docs/uml/) coinciden con el código.
- [ ] Revisé que la infografía cubre definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.
