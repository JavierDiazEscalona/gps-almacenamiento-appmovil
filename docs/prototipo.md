# Prototipo no funcional - FoodRuta

## Objetivo del prototipo

El objetivo del prototipo es representar visualmente una aplicación móvil Android para una distribuidora de alimentos. La propuesta muestra el recorrido principal de un usuario, desde el inicio de sesión hasta el seguimiento del despacho y el monitoreo de temperatura del camión.

## Alcance

El alcance del prototipo es exclusivamente visual y académico. Las pantallas permiten comunicar la estructura general de la app, las funcionalidades esperadas y las reglas de negocio asociadas al despacho, sin implementar procesos reales de autenticación, compra, cálculo, seguimiento o conexión con sensores.

## Pantallas del prototipo

| Nº | Pantalla | Objetivo | Imagen |
| --- | --- | --- | --- |
| 1 | Inicio de sesión | Representa acceso mediante cuenta Google/Gmail | ![Inicio de sesión](capturas/01-login.png) |
| 2 | Inicio / menú principal | Presenta accesos principales, categorías, ofertas y pedidos recientes | ![Inicio](capturas/02-inicio.png) |
| 3 | Catálogo de productos | Muestra productos disponibles mediante tarjetas | ![Catálogo](capturas/03-catalogo.png) |
| 4 | Detalle de producto | Muestra descripción, precio, cantidad y cadena de frío | ![Detalle de producto](capturas/04-detalle-producto.png) |
| 5 | Carrito de compras | Muestra productos seleccionados y resumen de compra | ![Carrito](capturas/05-carrito.png) |
| 6 | Cálculo de despacho | Representa reglas de negocio de envío y total a pagar | ![Cálculo de despacho](capturas/06-calculo-despacho.png) |
| 7 | Estado del despacho | Muestra seguimiento del pedido y avance de entrega | ![Estado del despacho](capturas/07-estado-despacho.png) |
| 8 | Monitoreo de temperatura | Muestra temperatura del camión y alerta de cadena de frío | ![Monitoreo de temperatura](capturas/08-monitoreo-temperatura.png) |

## 1. Inicio de sesión

Esta pantalla representa el acceso inicial a FoodRuta mediante una cuenta Google/Gmail. Su función dentro del prototipo es mostrar una entrada simple y reconocible para el usuario, sin ejecutar autenticación real.

## 2. Inicio / menú principal

La pantalla de inicio presenta los accesos principales de la aplicación. Incluye categorías, ofertas o accesos destacados y una referencia a pedidos recientes, permitiendo orientar al usuario dentro del flujo general.

## 3. Catálogo de productos

El catálogo muestra los productos disponibles mediante tarjetas visuales. Cada tarjeta permite identificar el producto, revisar información básica y avanzar hacia el detalle correspondiente.

## 4. Detalle de producto

La pantalla de detalle muestra información específica del producto, como descripción, precio, selección de cantidad y referencia a la cadena de frío cuando corresponde. Esta pantalla ayuda a visualizar la toma de decisión antes de agregar productos al carrito.

## 5. Carrito de compras

El carrito resume los productos seleccionados y el subtotal de la compra. Su objetivo es representar el paso previo al calculo de despacho y a la confirmacion del pedido.

## 6. Cálculo de despacho

Esta pantalla representa las reglas de negocio del envío. Muestra la relación entre monto de compra, distancia recorrida, costo por kilómetro y total a pagar, según los tramos definidos para FoodRuta.

## 7. Estado del despacho

La pantalla de estado del despacho muestra el seguimiento del pedido y el avance de entrega. Permite representar etapas como preparación, salida a reparto y entrega final.

## 8. Monitoreo de temperatura

Esta pantalla muestra la temperatura del camión y una alerta asociada a la cadena de frío. Su objetivo es destacar la importancia del control de temperatura para alimentos sensibles durante el despacho.

## Flujo general de navegación

El flujo general comienza con el inicio de sesión, continúa hacia la pantalla de inicio y permite navegar al catálogo de productos. Desde el catálogo, el usuario puede revisar el detalle de un producto, agregarlo al carrito y pasar a la pantalla de cálculo de despacho. Luego, el prototipo representa el seguimiento del pedido mediante el estado del despacho y el monitoreo de temperatura del camión.

## Limitaciones del prototipo

FoodRuta es un prototipo no funcional. No ejecuta cálculos reales de despacho, no registra usuarios, no consulta bases de datos y no se conecta a sensores reales de temperatura. Las pantallas tienen un fin demostrativo y permiten comunicar la idea de solución, pero no constituyen una aplicación operativa.
