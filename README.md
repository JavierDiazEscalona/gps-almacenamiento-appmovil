# FoodRuta - Prototipo de Aplicación Móvil

## Descripción del proyecto

FoodRuta es un prototipo no funcional de aplicación móvil Android orientado a una empresa de distribución de alimentos. El proyecto representa visualmente una solución para apoyar la compra de productos, la gestión de pedidos con despacho, el cálculo de costos de envío y el monitoreo de temperatura del camión para proteger la cadena de frío.

Este repositorio corresponde a una actividad académica de la asignatura Taller de Aplicaciones Móviles, Semana 7. La documentación organiza el caso de negocio, el modelo Canvas, el prototipo visual y las decisiones de diseño asociadas a la propuesta.

FoodRuta debe entenderse como una propuesta visual y documentativa. No es una aplicación operativa: no registra usuarios reales, no procesa compras, no consulta bases de datos de productos, no ejecuta cálculos reales de despacho y no se conecta a sensores físicos de temperatura.

## Caso abordado

El caso se centra en una empresa de distribución de alimentos que necesita representar una experiencia móvil para sus clientes y para el proceso de despacho. La app permite visualizar inicio de sesión con Google/Gmail, catálogo de productos, detalle de producto, carrito, cálculo automático de despacho, estado del pedido y monitoreo de temperatura del camión.

La propuesta considera especialmente la cadena de frío, ya que algunos productos alimenticios requieren condiciones controladas durante el traslado.

## Reglas de negocio del despacho

Las reglas de negocio representadas en el prototipo son las siguientes:

| Condición de compra | Regla de despacho |
| --- | --- |
| Compras sobre $50.000 | Despacho gratis dentro de un radio de 20 km |
| Compras entre $25.000 y $49.999 | Cobro de $150 por kilómetro recorrido |
| Compras menores a $25.000 | Cobro de $300 por kilómetro recorrido |

Estas reglas forman parte del flujo visual y de la documentación del prototipo. No se ejecutan mediante lógica funcional dentro de una aplicación real.

## Funcionalidades representadas

- Inicio de sesión con Google/Gmail.
- Pantalla de inicio o menú principal.
- Catálogo de productos.
- Detalle de producto con descripción, precio, cantidad y referencia a cadena de frío.
- Carrito de compras con productos seleccionados y resumen del pedido.
- Cálculo visual del despacho según monto de compra y distancia.
- Estado del despacho y seguimiento del avance de entrega.
- Monitoreo de temperatura del camión y alerta de cadena de frío.

## Documentación del proyecto

- [Modelo Canvas](docs/modelo-canvas.md)
- [Prototipo no funcional](docs/prototipo.md)
- [Decisiones de diseño](docs/design.md)

## Capturas del prototipo

Las capturas del prototipo se organizan en `docs/capturas/` con la siguiente nomenclatura:

| Archivo | Pantalla |
| --- | --- |
| `01-login.png` | Inicio de sesión |
| `02-inicio.png` | Inicio / menú principal |
| `03-catalogo.png` | Catálogo de productos |
| `04-detalle-producto.png` | Detalle de producto |
| `05-carrito.png` | Carrito de compras |
| `06-calculo-despacho.png` | Cálculo de despacho |
| `07-estado-despacho.png` | Estado del despacho |
| `08-monitoreo-temperatura.png` | Monitoreo de temperatura |

## Estructura del repositorio

```text
Semana_6/
├── README.md
├── docs/
│   ├── modelo-canvas.md
│   ├── prototipo.md
│   ├── design.md
│   └── capturas/
│       ├── 01-login.png
│       ├── 02-inicio.png
│       ├── 03-catalogo.png
│       ├── 04-detalle-producto.png
│       ├── 05-carrito.png
│       ├── 06-calculo-despacho.png
│       ├── 07-estado-despacho.png
│       └── 08-monitoreo-temperatura.png
├── app/
│   └── src/
│       ├── main/
│       ├── test/
│       └── androidTest/
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

## Tecnologías y herramientas usadas

Para la documentación y prototipado de FoodRuta se consideran las siguientes herramientas:

- Stitch para generación inicial del prototipo visual.
- Figma para respaldo u organización del diseño.
- GitHub para documentación y control del repositorio.
- Markdown para documentación académica.

El repositorio también conserva una base Android/Kotlin de trabajo académico, útil como contexto técnico del proyecto:

- Lenguaje: Kotlin.
- Plataforma: Android.
- IDE: Android Studio.
- Build tool: Gradle.
- Firebase Authentication y Firebase Realtime Database como referencias técnicas presentes en el proyecto base.
- Servicios de ubicación mediante Google Play Services como antecedente técnico del repositorio.

## Requisitos para abrir el proyecto Android

Aunque FoodRuta se documenta como prototipo no funcional, el repositorio puede abrirse como proyecto Android. Para ello se requiere:

- Android Studio instalado.
- Java Development Kit compatible con el proyecto.
- Gradle o el wrapper incluido en el repositorio.
- Dispositivo Android o emulador si se desea revisar la base técnica existente.
- Configuración de Firebase solo si se trabaja sobre las funcionalidades técnicas heredadas del proyecto base.

## Instalación y revisión local

1. Clonar el repositorio.
2. Abrir la carpeta raíz del proyecto en Android Studio.
3. Sincronizar Gradle desde el IDE.
4. Revisar la documentación Markdown desde `README.md` y la carpeta `docs/`.
5. Revisar las capturas del prototipo en `docs/capturas/`.

La ejecución en Android Studio corresponde al proyecto técnico existente en el repositorio. Las pantallas de FoodRuta documentadas para Semana 7 no deben interpretarse como una implementación funcional completa.

## Equipo de trabajo

| Rol | Nombre |
| --- | --- |
| Desarrolladores | Katerine Rivera y Javier Díaz |
| Profesor | Marcelo Zepeda |

## Notas adicionales

- El prototipo FoodRuta tiene finalidad académica y documentativa.
- Las reglas de despacho se presentan para representar el caso, no como cálculo ejecutado por la aplicación.
- El monitoreo de temperatura se muestra como funcionalidad esperada, pero no existe conexión con sensores reales.
- Las referencias a Firebase, ubicación y Android/Kotlin corresponden al contexto técnico del repositorio y a la base de trabajo existente.
- En una implementación real, sería necesario definir políticas de privacidad, reglas de seguridad, manejo de datos personales y validaciones de negocio.

---

Última actualización: 3 de mayo de 2026.
