# Decorator: Servicios de Atención

- **Autor:** Eduardo Angel Nicolas Pelcastre
- **Asignatura:** Patrones de Diseño / Ingeniería de Software
- **Patrón evaluado:** Decorator (Decorador)
- **Caso de uso:** Agregar servicios opcionales (urgente, SMS, copia certificada, descuento) a una atención sin una subclase por combinación
- **Fecha:** Diciembre de 2026

## Problema y Caso de Uso

Una atención de solicitud básica puede ampliarse con servicios opcionales: atención urgente, seguimiento por SMS, copia certificada o un descuento. Crear una subclase por cada combinación (`AtencionUrgenteConSms`, `AtencionUrgenteConSmsYCopia`...) haría crecer las clases de forma explosiva.

**Caso de uso implementado:** `AtencionBasica` y los decoradores (`AtencionUrgente`, `ConSeguimientoSms`, `ConCopiaCertificada`, `ConDescuento`) comparten la interfaz `Atencion`. Cada decorador envuelve otra `Atencion`, delega y agrega una responsabilidad definida (descripción y costo).

La demostración combina decoradores dinámicamente, en distinto orden, y muestra que el orden puede cambiar el resultado observable.

## Patrón Aplicado: Decorator

- **Patrón aplicado:** Decorator. Agrega responsabilidades a un objeto de forma dinámica, sin modificar su clase base ni crear subclases por combinación.
- **Interfaz común:** `Atencion` (`descripcion()` y `costo()`) la implementan el componente concreto y todos los decoradores.
- **Decorador base:** `DecoradorAtencion` guarda la atención envuelta y delega por defecto.
- **Cuatro decoradores combinables:** urgente (+30), SMS (+10), copia certificada (+25) y descuento porcentual.
- **Composición en tiempo de ejecución:** `new ConSeguimientoSms(new AtencionUrgente(new AtencionBasica()))`.

### Roles del patrón

| Rol | Clase |
|---|---|
| Componente | `Atencion` |
| Componente concreto | `AtencionBasica` |
| Decorador base | `DecoradorAtencion` |
| Decoradores concretos | `AtencionUrgente`, `ConSeguimientoSms`, `ConCopiaCertificada`, `ConDescuento` |
| Cliente | `Aplicacion` |

### Ventajas y limitaciones

- **Ventaja:** Evita una subclase por cada combinación.
- **Ventaja:** Las responsabilidades se agregan y se combinan en ejecución.
- **Ventaja:** La clase base no se modifica (abierto/cerrado).
- **Ventaja:** Cada decorador tiene una responsabilidad única.
- **Limitación:** Muchos objetos pequeños y envoltorios anidados.
- **Limitación:** Seguir el flujo de una llamada exige recorrer la cadena.
- **Limitación:** El orden de los decoradores puede cambiar el resultado.
- **Limitación:** Identificar un decorador concreto dentro de la cadena es incómodo.

## Cómo se Evita Crear una Subclase por Combinación

Con 4 servicios opcionales independientes existen 2^4 = 16 combinaciones posibles (y más si importa el orden). Con herencia habría que escribir hasta 16 subclases; con Decorator bastan **1 componente + 1 decorador base + 4 decoradores**, y el cliente compone la cadena que necesite.

| Enfoque | Clases necesarias | Si se agrega un servicio nuevo |
|---|---|---|
| Subclase por combinación | Hasta 16 (crece como 2^n) | Se duplican las combinaciones |
| Decorator | 6 (crece como n) | Una clase más |

## El Orden de los Decoradores Importa

| Composición | Descripción | Costo |
|---|---|---|
| Descuento 10% y luego urgente | Atención básica + Descuento 10% + Urgente | $75.00 (50 x 0.9 + 30) |
| Urgente y luego descuento 10% | Atención básica + Urgente + Descuento 10% | $72.00 ((50 + 30) x 0.9) |
| SMS sobre copia certificada | Atención básica + Copia certificada + Seguimiento SMS | $85.00 |
| Copia certificada sobre SMS | Atención básica + Seguimiento SMS + Copia certificada | $85.00 (solo cambia la descripción) |

## Cuándo los Envoltorios Pueden Dificultar el Seguimiento del Flujo

- **Cadenas profundas:** una llamada a `costo()` atraviesa todos los envoltorios; al depurar hay que seguir la cadena capa por capa.
- **Dependencia del orden:** como muestra el descuento, el mismo conjunto de decoradores da resultados distintos según el orden y el cliente debe conocerlo.
- **Identidad y tipo:** un decorador no es el objeto original; comparaciones por tipo o identidad (`instanceof`, `==`) dejan de reflejar al componente real.
- **Muchos objetos pequeños:** el diseño se llena de clases parecidas; conviene documentar bien las combinaciones válidas.

## Cumplimiento de los Criterios de Aceptación

| Criterio de aceptación | Dónde se cumple |
|---|---|
| El componente concreto y los decoradores comparten una interfaz común | `Atencion`; prueba `probarInterfazComun` |
| Cada decorador envuelve otro componente, delega y agrega una responsabilidad definida | `DecoradorAtencion` y sus subclases |
| El cliente combina al menos dos decoradores en distinto orden y muestra el resultado observable | Pasos 2 a 4 de `Aplicacion` (descripción y costo) |
| README: cómo se evitan subclases por combinación y cuándo los envoltorios dificultan el flujo | Secciones de este documento |

## Estructura de Carpetas del Repositorio

```
Decorator-ServiciosDeAtencion/
├── docs/
│   ├── uml/
│   │   ├── diagrama_clases.svg
│   │   └── diagrama_secuencia.svg
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   ├── salida_ejecucion.txt
│   └── salida_pruebas.txt
├── src/
│   ├── main/
│   │   └── java/
│   │       └── mx/
│   │           └── solicitudes/
│   │               ├── Aplicacion.java
│   │               ├── Atencion.java
│   │               ├── AtencionBasica.java
│   │               ├── AtencionUrgente.java
│   │               ├── ConCopiaCertificada.java
│   │               ├── ConDescuento.java
│   │               ├── ConSeguimientoSms.java
│   │               └── DecoradorAtencion.java
│   └── test/
│       └── java/
│           └── mx/
│               └── solicitudes/
│                   └── PruebasDecorator.java
├── .gitignore
├── Documentacion_Decorator-ServiciosDeAtencion.pdf
├── ejecutar.sh
└── README.md
```

## Requisitos e Instrucciones de Ejecución

- **Requisitos:** Java JDK 17 o superior y una terminal de comandos (bash, zsh, PowerShell o CMD). No se usan librerías externas.
- También puede ejecutarse todo con `./ejecutar.sh` (Linux/macOS/Git Bash).

```
# 1. Crear carpeta de salida y compilar clases principales
mkdir -p salida
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java

# 2. Ejecutar la demostración
java -cp salida mx.solicitudes.Aplicacion

# 3. Compilar y ejecutar pruebas
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java src/test/java/mx/solicitudes/PruebasDecorator.java
java -cp salida mx.solicitudes.PruebasDecorator
```

En Windows (PowerShell), si los acentos se ven mal, ejecute `java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp salida mx.solicitudes.Aplicacion`. La evidencia de una ejecución real está en `docs/salida_ejecucion.txt` y `docs/salida_pruebas.txt`.
