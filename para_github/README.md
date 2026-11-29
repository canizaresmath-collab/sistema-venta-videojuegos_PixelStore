# PixelStore – Sistema de gestión y venta de videojuegos físicos

Proyecto individual de Ingeniería de Software (PUCE). Es una aplicación de escritorio en Java para llevar el inventario de videojuegos, los clientes y las ventas de una tienda.

## Funcionalidades

- **F1 Administración de videojuegos:** ingresar, modificar, desactivar, consultar (general y por parámetro), reponer stock y ver los juegos con stock bajo.
- **F2 Administración de clientes:** ingresar, modificar y consultar. La cédula/RUC se valida con el dígito verificador.
- **F3 Administración de ventas:** carrito con control de stock, IVA del 15 %, número de factura, comprobante, historial y anulación de ventas.

## Estructura (tres capas GUI / DP / MD)

```
src/main/java/com/pixelstore/
├── app/   Main.java                      → arranque del sistema
├── gui/   MenuPrincipal, VentanaVideojuego,
│          VentanaCliente, VentanaVenta    → ventanas (JFrame Form de NetBeans)
├── dp/    VideojuegoDP, ClienteDP, VentaDP,
│          DetalleVentaDP, TiendaDP, ValidadorEcuador, DatosDemoDP → reglas del negocio
└── md/    VideojuegoMD, ClienteMD, VentaMD, ArchivoMD → lectura y grabación de archivos
```

Los diagramas UML (PlantUML y PNG) están en [`docs/diagramas`](docs/diagramas).

## Requisitos

- Java 17 o superior
- Maven (viene incluido en Apache NetBeans)

## Cómo abrirlo y ejecutarlo

**En Apache NetBeans:** File → Open Project → seleccionar esta carpeta. Luego clic derecho en el proyecto → Run.

**Para generar el ejecutable:** clic derecho → Clean and Build. El archivo queda en `target/sistema.jar` y se abre con:

```
java -jar target/sistema.jar
```

**Desde la consola:**

```
mvn package
java -jar target/sistema.jar
```

La primera vez el programa crea la carpeta `PixelStore/data` dentro de la carpeta del usuario con algunos datos de ejemplo.

## Pruebas

Tiene 21 pruebas automáticas con JUnit 5:

```
mvn test
```

## Autor

Mathew Cañizares
