# Diagramas PlantUML – PixelStore

Codigo PlantUML de todos los diagramas del documento. Para verlos o editarlos:

- **plantuml.com/plantuml** o **planttext.com**: pegar el bloque y se dibuja.
- **draw.io**: menú Organizar → Insertar → Avanzado → PlantUML y pegar el bloque.
- **NetBeans / VS Code**: con el plugin de PlantUML.

Cada bloque empieza en `@startuml` y termina en `@enduml`.

## Índice

- 4. Diagrama conceptual
  - Diagrama conceptual
- 5.1 Casos de uso – Nivel general
  - Nivel general
- 5.2 Casos de uso – Nivel detallado
  - F1 Administración de videojuegos
  - F2 Administración de clientes
  - F3 Administración de ventas
- 6. Diagrama de clases
  - Estructura general por capas
  - Capa GUI
  - Capa DP
  - Capa MD
- 7. Diagramas de secuencia
  - F1.1 Ingresar videojuego
  - F1.2 Modificar videojuego
  - F1.3 Desactivar videojuego
  - F1.4.1 Consulta general de videojuegos
  - F1.4.2 Consulta de videojuegos por parámetro
  - F1.5 Reponer stock
  - F1.6 Consultar stock bajo
  - F2.1 Ingresar cliente
  - F2.2 Modificar cliente
  - F2.3.1 Consulta general de clientes
  - F2.3.2 Consulta de clientes por parámetro
  - F3.1 Registrar venta
  - F3.2 Anular venta
  - F3.3.1 Consulta general de ventas
  - F3.3.2 Ver comprobante
- 8. Diagrama de paquetes
  - Diagrama de paquetes

## 4. Diagrama conceptual

### Diagrama conceptual

Archivo: `01_diagrama_conceptual.puml`

```plantuml
@startuml 01_diagrama_conceptual
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 12
skinparam ArrowColor #6B7280
skinparam class {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam package {
  BorderColor #CBD5E1
  BackgroundColor #FFFFFF
}
skinparam packageStyle rectangle
skinparam classAttributeIconSize 0
hide circle
hide empty members

title Diagrama conceptual
left to right direction
hide methods
class Cliente {
  cedula
  nombres
  apellidos
  telefono
  correo
  direccion
}
class Venta {
  numeroFactura
  fecha
  metodoPago
  estado
  subtotal
  iva
  total
}
class DetalleVenta {
  cantidad
  precioUnitario
  subtotalLinea
}
class Videojuego {
  codigo
  titulo
  plataforma
  genero
  clasificacionEsrb
  condicion
  precioUnitario
  stock
  activo
}
Venta "0..*" --> "1" Cliente
Venta "1" *--> "1..*" DetalleVenta
DetalleVenta "0..*" --> "1" Videojuego
@enduml
```

## 5.1 Casos de uso – Nivel general

### Nivel general

Archivo: `02_casos_uso_general.puml`

```plantuml
@startuml 02_casos_uso_general
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 16
skinparam ArrowColor #6B7280
skinparam usecase {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam rectangle {
  BorderColor #CBD5E1
}

title Casos de uso - Nivel general
left to right direction
actor Vendedor
rectangle "Sistema PixelStore" {
  usecase "F1 Administración de videojuegos" as F1
  usecase "F2 Administración de clientes" as F2
  usecase "F3 Administración de ventas" as F3
}
Vendedor -- F1
Vendedor -- F2
Vendedor -- F3
@enduml
```

## 5.2 Casos de uso – Nivel detallado

### F1 Administración de videojuegos

Archivo: `03a_casos_uso_F1.puml`

```plantuml
@startuml 03a_casos_uso_F1
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 16
skinparam ArrowColor #6B7280
skinparam usecase {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam rectangle {
  BorderColor #CBD5E1
}

title F1 Administración de videojuegos
left to right direction
actor Vendedor
usecase "F1 Administración de videojuegos" as F1
usecase "F1.1 Ingresar videojuego" as F11
usecase "F1.2 Modificar videojuego" as F12
usecase "F1.3 Desactivar videojuego" as F13
usecase "F1.4 Consultar videojuegos" as F14
usecase "F1.5 Reponer stock" as F15
usecase "F1.6 Consultar stock bajo" as F16
usecase "F1.4.1 Consulta general" as F141
usecase "F1.4.2 Consulta por parámetro" as F142
Vendedor --> F1
F1 ..> F11 : <<include>>
F1 ..> F12 : <<include>>
F1 ..> F13 : <<include>>
F1 ..> F14 : <<include>>
F1 ..> F15 : <<include>>
F1 ..> F16 : <<include>>
F14 ..> F141 : <<include>>
F142 .up.> F141 : <<include>>
@enduml
```

### F2 Administración de clientes

Archivo: `03b_casos_uso_F2.puml`

```plantuml
@startuml 03b_casos_uso_F2
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 16
skinparam ArrowColor #6B7280
skinparam usecase {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam rectangle {
  BorderColor #CBD5E1
}

title F2 Administración de clientes
actor Vendedor
usecase "F2 Administración de clientes" as F2
usecase "F2.1 Ingresar cliente" as F21
usecase "F2.2 Modificar cliente" as F22
usecase "F2.3 Consultar clientes" as F23
usecase "F2.3.1 Consulta general" as F231
usecase "F2.3.2 Consulta por parámetro" as F232
Vendedor -right-> F2
F2 ..> F21 : <<include>>
F2 ..> F22 : <<include>>
F2 ..> F23 : <<include>>
F23 ..> F231 : <<include>>
F232 .left.> F231 : <<include>>
@enduml
```

### F3 Administración de ventas

Archivo: `03c_casos_uso_F3.puml`

```plantuml
@startuml 03c_casos_uso_F3
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 16
skinparam ArrowColor #6B7280
skinparam usecase {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam rectangle {
  BorderColor #CBD5E1
}

title F3 Administración de ventas
actor Vendedor
actor Cliente
usecase "F3 Administración de ventas" as F3
usecase "F3.1 Registrar venta" as F31
usecase "F3.2 Anular venta" as F32
usecase "F3.3 Consultar ventas" as F33
usecase "F3.3.1 Consulta general" as F331
usecase "F3.3.2 Ver comprobante" as F332
Vendedor -right-> F3
F3 ..> F31 : <<include>>
F3 ..> F32 : <<include>>
F3 ..> F33 : <<include>>
F33 ..> F331 : <<include>>
F332 .left.> F331 : <<extend>>
F31 -- Cliente
@enduml
```

## 6. Diagrama de clases

### Estructura general por capas

Archivo: `04a_clases_estructura_general.puml`

```plantuml
@startuml 04a_clases_estructura_general
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 12
skinparam ArrowColor #6B7280
skinparam class {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam package {
  BorderColor #CBD5E1
  BackgroundColor #FFFFFF
}
skinparam packageStyle rectangle
skinparam classAttributeIconSize 0
hide circle
hide empty members

title Estructura general por capas
left to right direction
hide members
package "GUI\nInterfaz de usuario" as GUI {
  class MenuPrincipal #F3F0EA
  class VentanaVideojuego #F3F0EA
  class VentanaCliente #F3F0EA
  class VentanaVenta #F3F0EA
}
package "DP\nDominio del problema" as DP {
  class TiendaDP
}
package "MD\nManejo de datos" as MD {
  class VideojuegoMD #F3F0EA
  class ClienteMD #F3F0EA
  class VentaMD #F3F0EA
}
MenuPrincipal --> VentanaVideojuego
MenuPrincipal --> VentanaCliente
MenuPrincipal --> VentanaVenta
VentanaVideojuego --> TiendaDP
VentanaCliente --> TiendaDP
VentanaVenta --> TiendaDP
TiendaDP --> VideojuegoMD
TiendaDP --> ClienteMD
TiendaDP --> VentaMD
@enduml
```

### Capa GUI

Archivo: `04b_clases_capa_gui.puml`

```plantuml
@startuml 04b_clases_capa_gui
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 12
skinparam ArrowColor #6B7280
skinparam class {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam package {
  BorderColor #CBD5E1
  BackgroundColor #FFFFFF
}
skinparam packageStyle rectangle
skinparam classAttributeIconSize 0
hide circle
hide empty members

title Capa GUI
skinparam class {
  BackgroundColor #F3F0EA
  BorderColor #A8A29E
}
class MenuPrincipal {
  - tiendaDP : TiendaDP
  + MenuPrincipal(tiendaDP)
  + actualizarIndicadores()
  - mostrarAlertasStockBajo()
}
class VentanaVideojuego {
  - tiendaDP : TiendaDP
  - idSeleccionado : Integer
  + VentanaVideojuego(tiendaDP, onDataChanged)
  - cargarTabla()
  - guardarNuevo()
  - actualizarSeleccionado()
  - reponerStock()
  - alternarEstado()
  - limpiarFormulario()
}
class VentanaCliente {
  - tiendaDP : TiendaDP
  - idSeleccionado : Integer
  + VentanaCliente(tiendaDP, onDataChanged)
  - cargarTabla()
  - guardarNuevo()
  - actualizarSeleccionado()
  - limpiarFormulario()
}
class VentanaVenta {
  - tiendaDP : TiendaDP
  - carrito : List<DetalleVentaDP>
  + VentanaVenta(tiendaDP, onDataChanged)
  - agregarItemAlCarrito()
  - quitarItemDelCarrito()
  - confirmarVenta()
  - cargarHistorial()
  - verComprobanteSeleccionado()
  - anularVentaSeleccionada()
}
class EstilosUI {
  + mostrarExito(parent, mensaje)
  + mostrarAdvertencia(parent, mensaje)
  + mostrarError(parent, mensaje)
  + confirmarAccion(parent, pregunta) : boolean
}
MenuPrincipal --> VentanaVideojuego
MenuPrincipal --> VentanaCliente
MenuPrincipal --> VentanaVenta
VentanaVideojuego ..> EstilosUI
VentanaCliente ..> EstilosUI
VentanaVenta ..> EstilosUI
@enduml
```

### Capa DP

Archivo: `04c_clases_capa_dp.puml`

```plantuml
@startuml 04c_clases_capa_dp
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 12
skinparam ArrowColor #6B7280
skinparam class {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam package {
  BorderColor #CBD5E1
  BackgroundColor #FFFFFF
}
skinparam packageStyle rectangle
skinparam classAttributeIconSize 0
hide circle
hide empty members

title Capa DP (Dominio del problema)
class TiendaDP {
  - videojuegos : List<VideojuegoDP>
  - clientes : List<ClienteDP>
  - ventas : List<VentaDP>
  + registrarVideojuego(...) : VideojuegoDP
  + actualizarVideojuego(...)
  + cambiarEstadoVideojuego(id, activo)
  + reponerStockVideojuego(id, cantidad)
  + buscarVideojuegos(texto, plataforma, soloDisponibles)
  + listarVideojuegosStockBajo()
  + registrarCliente(...) : ClienteDP
  + actualizarCliente(...)
  + buscarClientes(texto)
  + registrarVenta(cliente, metodoPago, items) : VentaDP
  + anularVenta(idVenta)
  + listarVentas()
  + buscarVentaPorId(idVenta) : VentaDP
}
class VideojuegoDP {
  - idVideojuego : int
  - codigo : String
  - titulo : String
  - plataforma : String
  - genero : String
  - clasificacionEsrb : String
  - condicion : String
  - precioUnitario : BigDecimal
  - stock : int
  - activo : boolean
  + tieneStockDisponible(cantidad) : boolean
  + descontarStock(cantidad)
  + reponerStock(cantidad)
  + esStockBajo() : boolean
}
class ClienteDP {
  - idCliente : int
  - cedula : String
  - nombres : String
  - apellidos : String
  - telefono : String
  - correo : String
  - direccion : String
  + getNombreCompleto() : String
}
class VentaDP {
  - idVenta : int
  - numeroFactura : String
  - fechaVenta : LocalDateTime
  - metodoPago : String
  - estado : String
  - subtotal : BigDecimal
  - iva : BigDecimal
  - total : BigDecimal
  + agregarDetalle(detalle)
  + calcularTotales()
  + confirmar()
  + anular()
  + generarComprobanteTexto() : String
}
class DetalleVentaDP {
  - idDetalle : int
  - cantidad : int
  - precioUnitario : BigDecimal
  - subtotalLinea : BigDecimal
  + recalcularSubtotal()
}
class ValidadorEcuador {
  + esIdentificacionValida(id) : boolean
  + esTelefonoValido(telefono) : boolean
  + validarCliente(cedula, telefono) : String
}
class DatosDemoDP {
  ~ grabar(videojuegoMD, clienteMD, ventaMD)
}
TiendaDP --> "0..*" VideojuegoDP
TiendaDP --> "0..*" ClienteDP
TiendaDP --> "0..*" VentaDP
TiendaDP ..> ValidadorEcuador
TiendaDP ..> DatosDemoDP
VentaDP "0..*" --> "1" ClienteDP
VentaDP "1" *--> "1..*" DetalleVentaDP
DetalleVentaDP "0..*" --> "1" VideojuegoDP
@enduml
```

### Capa MD

Archivo: `04d_clases_capa_md.puml`

```plantuml
@startuml 04d_clases_capa_md
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 12
skinparam ArrowColor #6B7280
skinparam class {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam package {
  BorderColor #CBD5E1
  BackgroundColor #FFFFFF
}
skinparam packageStyle rectangle
skinparam classAttributeIconSize 0
hide circle
hide empty members

title Capa MD (Manejo de datos)
skinparam class {
  BackgroundColor #F3F0EA
  BorderColor #A8A29E
}
class VideojuegoMD {
  - archivo : Path
  + VideojuegoMD(directorio)
  + existe() : boolean
  + consultar() : List<VideojuegoDP>
  + grabar(videojuegos)
}
class ClienteMD {
  - archivo : Path
  + ClienteMD(directorio)
  + existe() : boolean
  + consultar() : List<ClienteDP>
  + grabar(clientes)
}
class VentaMD {
  - archivoVentas : Path
  - archivoDetalles : Path
  + VentaMD(directorio)
  + consultar(clientes, videojuegos) : List<VentaDP>
  + grabar(ventas)
}
class ArchivoMD {
  + resolver() : Path
  ~ leerLineas(archivo)
  ~ escribirSeguro(destino, lineas)
  ~ escapar(texto)
  ~ desescapar(texto)
}
VideojuegoMD ..> ArchivoMD
ClienteMD ..> ArchivoMD
VentaMD ..> ArchivoMD
@enduml
```

## 7. Diagramas de secuencia

### F1.1 Ingresar videojuego

Archivo: `05_F1_1_ingresar_videojuego.puml`

```plantuml
@startuml 05_F1_1_ingresar_videojuego
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F1.1 Ingresar videojuego
actor Vendedor
participant ":MenuPrincipal" as MenuPrincipal
participant ":VentanaVideojuego" as VentanaVideojuego
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VideojuegoDP" as VideojuegoDP <<DP>>
participant ":VideojuegoMD" as VideojuegoMD
Vendedor -> MenuPrincipal : Selecciona Inventario de Videojuegos
MenuPrincipal -> VentanaVideojuego : VentanaVideojuego()
Vendedor -> VentanaVideojuego : Ingresa código, título, plataforma,\ngénero, ESRB, condición, precio y stock
Vendedor -> VentanaVideojuego : Pulsa Guardar Nuevo
VentanaVideojuego -> TiendaDP : registrarVideojuego(datos)
TiendaDP -> TiendaDP : verifica que el código no exista
TiendaDP -> VideojuegoDP : VideojuegoDP(datos)
TiendaDP -> VideojuegoMD : grabar(videojuegos)
VentanaVideojuego --> Vendedor : [ÉXITO] El videojuego se registró
@enduml
```

### F1.2 Modificar videojuego

Archivo: `05_F1_2_modificar_videojuego.puml`

```plantuml
@startuml 05_F1_2_modificar_videojuego
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F1.2 Modificar videojuego
actor Vendedor
participant ":VentanaVideojuego" as VentanaVideojuego
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VideojuegoDP" as VideojuegoDP <<DP>>
participant ":VideojuegoMD" as VideojuegoMD
Vendedor -> VentanaVideojuego : Selecciona un videojuego de la tabla
VentanaVideojuego -> TiendaDP : buscarVideojuegoPorId(id)
VentanaVideojuego --> Vendedor : Muestra los datos en la ficha
Vendedor -> VentanaVideojuego : Cambia los datos y pulsa Actualizar
VentanaVideojuego -> TiendaDP : actualizarVideojuego(id, datos)
TiendaDP -> VideojuegoDP : setCodigo(), setPrecioUnitario(),\nsetStock() ...
TiendaDP -> VideojuegoMD : grabar(videojuegos)
VentanaVideojuego --> Vendedor : [ÉXITO] Videojuego actualizado
@enduml
```

### F1.3 Desactivar videojuego

Archivo: `05_F1_3_desactivar_videojuego.puml`

```plantuml
@startuml 05_F1_3_desactivar_videojuego
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F1.3 Desactivar videojuego
actor Vendedor
participant ":VentanaVideojuego" as VentanaVideojuego
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VideojuegoDP" as VideojuegoDP <<DP>>
participant ":VideojuegoMD" as VideojuegoMD
Vendedor -> VentanaVideojuego : Selecciona un videojuego
Vendedor -> VentanaVideojuego : Pulsa Activar/Desactivar
VentanaVideojuego --> Vendedor : ¿Está seguro de desactivar el videojuego?
Vendedor -> VentanaVideojuego : Sí
VentanaVideojuego -> TiendaDP : cambiarEstadoVideojuego(id, false)
TiendaDP -> VideojuegoDP : setActivo(false)
TiendaDP -> VideojuegoMD : grabar(videojuegos)
VentanaVideojuego --> Vendedor : [ÉXITO] Estado actualizado
@enduml
```

### F1.4.1 Consulta general de videojuegos

Archivo: `05_F1_4_1_consulta_general_videojuegos.puml`

```plantuml
@startuml 05_F1_4_1_consulta_general_videojuegos
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F1.4.1 Consulta general de videojuegos
actor Vendedor
participant ":MenuPrincipal" as MenuPrincipal
participant ":VentanaVideojuego" as VentanaVideojuego
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VideojuegoMD" as VideojuegoMD
note over TiendaDP, VideojuegoMD : Al abrir el sistema TiendaDP ya cargó\nla lista con VideojuegoMD.consultar()
Vendedor -> MenuPrincipal : Selecciona Inventario de Videojuegos
MenuPrincipal -> VentanaVideojuego : VentanaVideojuego()
VentanaVideojuego -> VentanaVideojuego : cargarTabla()
VentanaVideojuego -> TiendaDP : buscarVideojuegos("", "Todas", false)
TiendaDP --> VentanaVideojuego : lista de videojuegos
VentanaVideojuego --> Vendedor : Muestra todos los videojuegos
@enduml
```

### F1.4.2 Consulta de videojuegos por parámetro

Archivo: `05_F1_4_2_consulta_parametro_videojuegos.puml`

```plantuml
@startuml 05_F1_4_2_consulta_parametro_videojuegos
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F1.4.2 Consulta de videojuegos por parámetro
actor Vendedor
participant ":VentanaVideojuego" as VentanaVideojuego
participant ":TiendaDP" as TiendaDP <<DP>>
Vendedor -> VentanaVideojuego : Escribe código, título o género\ny elige la plataforma
Vendedor -> VentanaVideojuego : Pulsa Buscar
VentanaVideojuego -> VentanaVideojuego : cargarTabla()
VentanaVideojuego -> TiendaDP : buscarVideojuegos(texto, plataforma, soloDisponibles)
TiendaDP --> VentanaVideojuego : videojuegos que coinciden
VentanaVideojuego --> Vendedor : Muestra el resultado en la tabla
@enduml
```

### F1.5 Reponer stock

Archivo: `05_F1_5_reponer_stock.puml`

```plantuml
@startuml 05_F1_5_reponer_stock
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F1.5 Reponer stock
actor Vendedor
participant ":VentanaVideojuego" as VentanaVideojuego
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VideojuegoDP" as VideojuegoDP <<DP>>
participant ":VideojuegoMD" as VideojuegoMD
Vendedor -> VentanaVideojuego : Selecciona un videojuego
Vendedor -> VentanaVideojuego : Pulsa + Reponer Stock
VentanaVideojuego --> Vendedor : Pide la cantidad de unidades
Vendedor -> VentanaVideojuego : Ingresa la cantidad
VentanaVideojuego -> TiendaDP : reponerStockVideojuego(id, cantidad)
TiendaDP -> VideojuegoDP : reponerStock(cantidad)
TiendaDP -> VideojuegoMD : grabar(videojuegos)
VentanaVideojuego --> Vendedor : [ÉXITO] Se agregaron N unidades
@enduml
```

### F1.6 Consultar stock bajo

Archivo: `05_F1_6_consultar_stock_bajo.puml`

```plantuml
@startuml 05_F1_6_consultar_stock_bajo
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F1.6 Consultar stock bajo
actor Vendedor
participant ":MenuPrincipal" as MenuPrincipal
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VideojuegoDP" as VideojuegoDP <<DP>>
Vendedor -> MenuPrincipal : Pulsa Ver Alertas de Stock Bajo
MenuPrincipal -> TiendaDP : listarVideojuegosStockBajo()
TiendaDP -> VideojuegoDP : esStockBajo()
TiendaDP --> MenuPrincipal : videojuegos con 3 unidades o menos
MenuPrincipal --> Vendedor : Muestra la lista de alertas
@enduml
```

### F2.1 Ingresar cliente

Archivo: `05_F2_1_ingresar_cliente.puml`

```plantuml
@startuml 05_F2_1_ingresar_cliente
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F2.1 Ingresar cliente
actor Vendedor
participant ":MenuPrincipal" as MenuPrincipal
participant ":VentanaCliente" as VentanaCliente
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":ValidadorEcuador" as ValidadorEcuador <<DP>>
participant ":ClienteDP" as ClienteDP <<DP>>
participant ":ClienteMD" as ClienteMD
Vendedor -> MenuPrincipal : Selecciona Gestión de Clientes
MenuPrincipal -> VentanaCliente : VentanaCliente()
Vendedor -> VentanaCliente : Ingresa cédula, nombres, apellidos,\nteléfono, correo y dirección
Vendedor -> VentanaCliente : Pulsa Guardar Nuevo
VentanaCliente -> TiendaDP : registrarCliente(datos)
TiendaDP -> ValidadorEcuador : validarCliente(cedula, telefono)
TiendaDP -> TiendaDP : verifica que la cédula no exista
TiendaDP -> ClienteDP : ClienteDP(datos)
TiendaDP -> ClienteMD : grabar(clientes)
VentanaCliente --> Vendedor : [ÉXITO] Cliente registrado
@enduml
```

### F2.2 Modificar cliente

Archivo: `05_F2_2_modificar_cliente.puml`

```plantuml
@startuml 05_F2_2_modificar_cliente
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F2.2 Modificar cliente
actor Vendedor
participant ":VentanaCliente" as VentanaCliente
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":ValidadorEcuador" as ValidadorEcuador <<DP>>
participant ":ClienteDP" as ClienteDP <<DP>>
participant ":ClienteMD" as ClienteMD
Vendedor -> VentanaCliente : Selecciona un cliente de la tabla
VentanaCliente -> TiendaDP : buscarClientePorId(id)
VentanaCliente --> Vendedor : Muestra los datos en la ficha
Vendedor -> VentanaCliente : Cambia los datos y pulsa Actualizar
VentanaCliente -> TiendaDP : actualizarCliente(id, datos)
TiendaDP -> ValidadorEcuador : validarCliente(cedula, telefono)
TiendaDP -> ClienteDP : setCedula(), setNombres(), setTelefono() ...
TiendaDP -> ClienteMD : grabar(clientes)
VentanaCliente --> Vendedor : [ÉXITO] Datos actualizados
@enduml
```

### F2.3.1 Consulta general de clientes

Archivo: `05_F2_3_1_consulta_general_clientes.puml`

```plantuml
@startuml 05_F2_3_1_consulta_general_clientes
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F2.3.1 Consulta general de clientes
actor Vendedor
participant ":MenuPrincipal" as MenuPrincipal
participant ":VentanaCliente" as VentanaCliente
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":ClienteMD" as ClienteMD
note over TiendaDP, ClienteMD : Al abrir el sistema TiendaDP ya cargó\nla lista con ClienteMD.consultar()
Vendedor -> MenuPrincipal : Selecciona Gestión de Clientes
MenuPrincipal -> VentanaCliente : VentanaCliente()
VentanaCliente -> VentanaCliente : cargarTabla()
VentanaCliente -> TiendaDP : buscarClientes("")
TiendaDP --> VentanaCliente : lista de clientes
VentanaCliente --> Vendedor : Muestra todos los clientes
@enduml
```

### F2.3.2 Consulta de clientes por parámetro

Archivo: `05_F2_3_2_consulta_parametro_clientes.puml`

```plantuml
@startuml 05_F2_3_2_consulta_parametro_clientes
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F2.3.2 Consulta de clientes por parámetro
actor Vendedor
participant ":VentanaCliente" as VentanaCliente
participant ":TiendaDP" as TiendaDP <<DP>>
Vendedor -> VentanaCliente : Escribe cédula, nombre o correo
Vendedor -> VentanaCliente : Pulsa Buscar
VentanaCliente -> VentanaCliente : cargarTabla()
VentanaCliente -> TiendaDP : buscarClientes(texto)
TiendaDP --> VentanaCliente : clientes que coinciden
VentanaCliente --> Vendedor : Muestra el resultado en la tabla
@enduml
```

### F3.1 Registrar venta

Archivo: `05_F3_1_registrar_venta.puml`

```plantuml
@startuml 05_F3_1_registrar_venta
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F3.1 Registrar venta
actor Vendedor
participant ":MenuPrincipal" as MenuPrincipal
participant ":VentanaVenta" as VentanaVenta
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VideojuegoDP" as VideojuegoDP <<DP>>
participant ":VentaDP" as VentaDP <<DP>>
participant ":VentaMD" as VentaMD
participant ":VideojuegoMD" as VideojuegoMD
Vendedor -> MenuPrincipal : Selecciona Punto de Venta
MenuPrincipal -> VentanaVenta : VentanaVenta()
Vendedor -> VentanaVenta : Selecciona cliente, videojuego y cantidad
Vendedor -> VentanaVenta : Pulsa + Agregar al Carrito
VentanaVenta -> VideojuegoDP : tieneStockDisponible(cantidad)
VentanaVenta --> Vendedor : Muestra el carrito con subtotal, IVA y total
Vendedor -> VentanaVenta : Elige el método de pago y pulsa Confirmar Venta
VentanaVenta -> TiendaDP : registrarVenta(cliente, metodoPago, carrito)
TiendaDP -> VentaDP : VentaDP(id, factura, fecha, cliente, pago)
TiendaDP -> VentaDP : agregarDetalle(detalle)
TiendaDP -> VideojuegoDP : descontarStock(cantidad)
TiendaDP -> VentaDP : confirmar()
TiendaDP -> VentaMD : grabar(ventas)
TiendaDP -> VideojuegoMD : grabar(videojuegos)
VentanaVenta -> VentaDP : generarComprobanteTexto()
VentanaVenta --> Vendedor : [ÉXITO] Venta registrada y comprobante
@enduml
```

### F3.2 Anular venta

Archivo: `05_F3_2_anular_venta.puml`

```plantuml
@startuml 05_F3_2_anular_venta
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F3.2 Anular venta
actor Vendedor
participant ":VentanaVenta" as VentanaVenta
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VentaDP" as VentaDP <<DP>>
participant ":VideojuegoDP" as VideojuegoDP <<DP>>
participant ":VentaMD" as VentaMD
participant ":VideojuegoMD" as VideojuegoMD
Vendedor -> VentanaVenta : Abre Historial y selecciona una venta
Vendedor -> VentanaVenta : Pulsa Anular Venta Seleccionada
VentanaVenta --> Vendedor : ¿Está seguro de anular la venta?
Vendedor -> VentanaVenta : Sí
VentanaVenta -> TiendaDP : anularVenta(idVenta)
TiendaDP -> VentaDP : anular()
TiendaDP -> VideojuegoDP : reponerStock(cantidad)
TiendaDP -> VentaMD : grabar(ventas)
TiendaDP -> VideojuegoMD : grabar(videojuegos)
VentanaVenta --> Vendedor : [ÉXITO] Venta anulada y stock repuesto
@enduml
```

### F3.3.1 Consulta general de ventas

Archivo: `05_F3_3_1_consulta_general_ventas.puml`

```plantuml
@startuml 05_F3_3_1_consulta_general_ventas
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F3.3.1 Consulta general de ventas
actor Vendedor
participant ":VentanaVenta" as VentanaVenta
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VentaMD" as VentaMD
note over TiendaDP, VentaMD : Al abrir el sistema TiendaDP ya cargó\nlas ventas con VentaMD.consultar()
Vendedor -> VentanaVenta : Abre la pestaña Historial y Anulación
VentanaVenta -> VentanaVenta : cargarHistorial()
VentanaVenta -> TiendaDP : listarVentas()
TiendaDP --> VentanaVenta : lista de ventas
VentanaVenta --> Vendedor : Muestra las ventas con su estado
@enduml
```

### F3.3.2 Ver comprobante

Archivo: `05_F3_3_2_ver_comprobante.puml`

```plantuml
@startuml 05_F3_3_2_ver_comprobante
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 10
skinparam ArrowColor #6B7280
skinparam sequence {
  ParticipantBackgroundColor #F3F0EA
  ParticipantBorderColor #A8A29E
  LifeLineBorderColor #A8A29E
  ActorBorderColor #6B7280
  ActorBackgroundColor #FFFFFF
}
skinparam participant<<DP>> {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
hide footbox
hide stereotype
title F3.3.2 Ver comprobante
actor Vendedor
participant ":VentanaVenta" as VentanaVenta
participant ":TiendaDP" as TiendaDP <<DP>>
participant ":VentaDP" as VentaDP <<DP>>
Vendedor -> VentanaVenta : Selecciona una venta del historial
Vendedor -> VentanaVenta : Pulsa Ver Comprobante
VentanaVenta -> TiendaDP : buscarVentaPorId(idVenta)
TiendaDP --> VentanaVenta : venta
VentanaVenta -> VentaDP : generarComprobanteTexto()
VentanaVenta --> Vendedor : Muestra el comprobante
@enduml
```

## 8. Diagrama de paquetes

### Diagrama de paquetes

Archivo: `07_diagrama_paquetes.puml`

```plantuml
@startuml 07_diagrama_paquetes
skinparam defaultFontName Arial
skinparam shadowing false
skinparam roundcorner 12
skinparam ArrowColor #6B7280
skinparam class {
  BackgroundColor #EEF0FF
  BorderColor #6366F1
}
skinparam package {
  BorderColor #CBD5E1
  BackgroundColor #FFFFFF
}
skinparam packageStyle rectangle
skinparam classAttributeIconSize 0
hide circle
hide empty members

title Diagrama de paquetes
hide members
package "app" as app {
  class Main #F3F0EA
}
package "GUI (Interfaz de usuario)" as GUI {
  class MenuPrincipal #F3F0EA
  class VentanaVideojuego #F3F0EA
  class VentanaCliente #F3F0EA
  class VentanaVenta #F3F0EA
  class EstilosUI #F3F0EA
}
package "DP (Dominio del problema)" as DP {
  class TiendaDP
  class VideojuegoDP
  class ClienteDP
  class VentaDP
  class DetalleVentaDP
  class ValidadorEcuador
  class DatosDemoDP
}
package "MD (Manejo de datos)" as MD {
  class VideojuegoMD #F3F0EA
  class ClienteMD #F3F0EA
  class VentaMD #F3F0EA
  class ArchivoMD #F3F0EA
}
app .down.> GUI
GUI .down.> DP
DP .down.> MD
@enduml
```
