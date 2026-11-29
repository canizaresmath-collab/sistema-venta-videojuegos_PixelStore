package com.pixelstore.dp;

import com.pixelstore.md.ClienteMD;
import com.pixelstore.md.VentaMD;
import com.pixelstore.md.VideojuegoMD;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Reglas del negocio de la tienda: inventario, clientes y ventas. Las ventanas (GUI) llaman a esta
 * clase y esta clase usa las clases MD para leer y grabar los archivos.
 */
public class TiendaDP {

    private final VideojuegoMD videojuegoMD;
    private final ClienteMD clienteMD;
    private final VentaMD ventaMD;
    private final List<VideojuegoDP> videojuegos;
    private final List<ClienteDP> clientes;
    private final List<VentaDP> ventas;

    /**
     * Carga los datos guardados en la carpeta indicada. Si es la primera vez y se pide,
     * graba unos datos de ejemplo.
     */
    public TiendaDP(Path directorioDatos, boolean cargarDatosDemo) throws IOException {
        this.videojuegoMD = new VideojuegoMD(directorioDatos);
        this.clienteMD = new ClienteMD(directorioDatos);
        this.ventaMD = new VentaMD(directorioDatos);
        if (cargarDatosDemo && !videojuegoMD.existe() && !clienteMD.existe()) {
            DatosDemoDP.grabar(videojuegoMD, clienteMD, ventaMD);
        }
        this.videojuegos = new ArrayList<>(videojuegoMD.consultar());
        this.clientes = new ArrayList<>(clienteMD.consultar());
        this.ventas = new ArrayList<>(ventaMD.consultar(clientes, videojuegos));
    }

    // ==================== GESTIÓN DE VIDEOJUEGOS ====================

    public List<VideojuegoDP> listarVideojuegos() {
        return Collections.unmodifiableList(videojuegos);
    }

    public List<VideojuegoDP> listarVideojuegosDisponibles() {
        List<VideojuegoDP> disponibles = new ArrayList<>();
        for (VideojuegoDP v : videojuegos) {
            if (v.isActivo() && v.getStock() > 0) {
                disponibles.add(v);
            }
        }
        return disponibles;
    }

    /**
     * Consulta por parametro: busca por codigo, titulo o genero y filtra por plataforma.
     */
    public List<VideojuegoDP> buscarVideojuegos(String texto, String plataforma, boolean soloDisponibles) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        String plat = plataforma == null ? "Todas" : plataforma.trim();
        List<VideojuegoDP> resultado = new ArrayList<>();
        for (VideojuegoDP v : videojuegos) {
            if (soloDisponibles && (!v.isActivo() || v.getStock() <= 0)) {
                continue;
            }
            if (!"Todas".equalsIgnoreCase(plat) && !v.getPlataforma().equalsIgnoreCase(plat)) {
                continue;
            }
            if (filtro.isEmpty()
                    || v.getTitulo().toLowerCase().contains(filtro)
                    || v.getCodigo().toLowerCase().contains(filtro)
                    || v.getGenero().toLowerCase().contains(filtro)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public List<VideojuegoDP> listarVideojuegosStockBajo() {
        List<VideojuegoDP> bajos = new ArrayList<>();
        for (VideojuegoDP v : videojuegos) {
            if (v.esStockBajo()) {
                bajos.add(v);
            }
        }
        return bajos;
    }

    public VideojuegoDP buscarVideojuegoPorId(int idVideojuego) {
        for (VideojuegoDP v : videojuegos) {
            if (v.getIdVideojuego() == idVideojuego) {
                return v;
            }
        }
        return null;
    }

    /**
     * Ingresa un videojuego nuevo. El codigo no se puede repetir.
     */
    public VideojuegoDP registrarVideojuego(
            String codigo,
            String titulo,
            String plataforma,
            String genero,
            String clasificacionEsrb,
            String condicion,
            BigDecimal precioUnitario,
            int stock) throws IOException {
        String codigoNorm = codigo == null ? "" : codigo.trim().toUpperCase();
        for (VideojuegoDP existente : videojuegos) {
            if (existente.getCodigo().equalsIgnoreCase(codigoNorm)) {
                throw new IllegalArgumentException(
                        "[ERROR] Ya existe un videojuego registrado con el código '" + codigoNorm + "'.");
            }
        }
        int nuevoId = generarSiguienteIdVideojuego();
        VideojuegoDP nuevo = new VideojuegoDP(
                nuevoId,
                codigoNorm,
                titulo,
                plataforma,
                genero,
                clasificacionEsrb,
                condicion,
                precioUnitario,
                stock,
                true);
        videojuegos.add(nuevo);
        videojuegoMD.grabar(videojuegos);
        return nuevo;
    }

    /**
     * Modifica los datos de un videojuego.
     */
    public void actualizarVideojuego(
            int idVideojuego,
            String codigo,
            String titulo,
            String plataforma,
            String genero,
            String clasificacionEsrb,
            String condicion,
            BigDecimal precioUnitario,
            int stock,
            boolean activo) throws IOException {
        VideojuegoDP objetivo = buscarVideojuegoPorId(idVideojuego);
        if (objetivo == null) {
            throw new IllegalArgumentException("[ERROR] No se encontró el videojuego seleccionado.");
        }
        String codigoNorm = codigo == null ? "" : codigo.trim().toUpperCase();
        for (VideojuegoDP otro : videojuegos) {
            if (otro.getIdVideojuego() != idVideojuego && otro.getCodigo().equalsIgnoreCase(codigoNorm)) {
                throw new IllegalArgumentException(
                        "[ERROR] Otro videojuego ya utiliza el código '" + codigoNorm + "'.");
            }
        }
        objetivo.setCodigo(codigoNorm);
        objetivo.setTitulo(titulo);
        objetivo.setPlataforma(plataforma);
        objetivo.setGenero(genero);
        objetivo.setClasificacionEsrb(clasificacionEsrb);
        objetivo.setCondicion(condicion);
        objetivo.setPrecioUnitario(precioUnitario);
        objetivo.setStock(stock);
        objetivo.setActivo(activo);
        videojuegoMD.grabar(videojuegos);
    }

    /**
     * Suma unidades al stock.
     */
    public void reponerStockVideojuego(int idVideojuego, int cantidadAdicional) throws IOException {
        VideojuegoDP objetivo = buscarVideojuegoPorId(idVideojuego);
        if (objetivo == null) {
            throw new IllegalArgumentException("[ERROR] Videojuego no encontrado.");
        }
        objetivo.reponerStock(cantidadAdicional);
        videojuegoMD.grabar(videojuegos);
    }

    /**
     * Desactiva o vuelve a activar un videojuego (no se borra para no perder las ventas).
     */
    public void cambiarEstadoVideojuego(int idVideojuego, boolean activo) throws IOException {
        VideojuegoDP objetivo = buscarVideojuegoPorId(idVideojuego);
        if (objetivo == null) {
            throw new IllegalArgumentException("[ERROR] Videojuego no encontrado.");
        }
        objetivo.setActivo(activo);
        videojuegoMD.grabar(videojuegos);
    }

    // ==================== GESTIÓN DE CLIENTES ====================

    public List<ClienteDP> listarClientes() {
        return Collections.unmodifiableList(clientes);
    }

    public List<ClienteDP> buscarClientes(String texto) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        if (filtro.isEmpty()) {
            return listarClientes();
        }
        List<ClienteDP> resultado = new ArrayList<>();
        for (ClienteDP c : clientes) {
            if (c.getCedula().toLowerCase().contains(filtro)
                    || c.getNombreCompleto().toLowerCase().contains(filtro)
                    || c.getCorreo().toLowerCase().contains(filtro)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public ClienteDP buscarClientePorId(int idCliente) {
        for (ClienteDP c : clientes) {
            if (c.getIdCliente() == idCliente) {
                return c;
            }
        }
        return null;
    }

    /**
     * Ingresa un cliente nuevo. La cedula no se puede repetir.
     */
    public ClienteDP registrarCliente(
            String cedula,
            String nombres,
            String apellidos,
            String telefono,
            String correo,
            String direccion) throws IOException {
        String cedulaNorm = cedula == null ? "" : cedula.trim();
        String telefonoNorm = ValidadorEcuador.validarCliente(cedulaNorm, telefono);
        for (ClienteDP existente : clientes) {
            if (existente.getCedula().equals(cedulaNorm)) {
                throw new IllegalArgumentException(
                        "[ERROR] No se pudo guardar el cliente. Ya existe un registro con la cédula " + cedulaNorm + ".");
            }
        }
        ClienteDP nuevo = new ClienteDP(
                generarSiguienteIdCliente(),
                cedulaNorm,
                nombres,
                apellidos,
                telefonoNorm,
                correo,
                direccion);
        clientes.add(nuevo);
        clienteMD.grabar(clientes);
        return nuevo;
    }

    /**
     * Modifica los datos de un cliente.
     */
    public void actualizarCliente(
            int idCliente,
            String cedula,
            String nombres,
            String apellidos,
            String telefono,
            String correo,
            String direccion) throws IOException {
        ClienteDP objetivo = buscarClientePorId(idCliente);
        if (objetivo == null) {
            throw new IllegalArgumentException("[ERROR] No se encontró el cliente seleccionado.");
        }
        String cedulaNorm = cedula == null ? "" : cedula.trim();
        String telefonoNorm = ValidadorEcuador.validarCliente(cedulaNorm, telefono);
        for (ClienteDP otro : clientes) {
            if (otro.getIdCliente() != idCliente && otro.getCedula().equals(cedulaNorm)) {
                throw new IllegalArgumentException(
                        "[ERROR] Ya existe otro cliente registrado con la cédula " + cedulaNorm + ".");
            }
        }
        objetivo.setCedula(cedulaNorm);
        objetivo.setNombres(nombres);
        objetivo.setApellidos(apellidos);
        objetivo.setTelefono(telefonoNorm);
        objetivo.setCorreo(correo);
        objetivo.setDireccion(direccion);
        clienteMD.grabar(clientes);
    }

    // ==================== GESTIÓN DE VENTAS ====================

    public List<VentaDP> listarVentas() {
        return Collections.unmodifiableList(ventas);
    }

    public VentaDP buscarVentaPorId(int idVenta) {
        for (VentaDP v : ventas) {
            if (v.getIdVenta() == idVenta) {
                return v;
            }
        }
        return null;
    }

    public String generarSiguienteNumeroFactura() {
        return String.format("FAC-%04d", generarSiguienteIdVenta());
    }

    /**
     * Revisa el stock, crea la venta, descuenta el inventario y graba. Si falla la grabacion se deshace todo.
     */
    public VentaDP registrarVenta(ClienteDP cliente, String metodoPago, List<DetalleVentaDP> items) throws IOException {
        if (cliente == null) {
            throw new IllegalArgumentException("[ADVERTENCIA] Debe seleccionar un cliente para realizar la venta.");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("[ADVERTENCIA] Debe agregar al menos un videojuego al carrito de venta.");
        }

        // Validación previa de stock acumulado por videojuego
        for (int i = 0; i < items.size(); i++) {
            DetalleVentaDP item = items.get(i);
            VideojuegoDP juego = buscarVideojuegoPorId(item.getVideojuego().getIdVideojuego());
            if (juego == null || !juego.isActivo()) {
                throw new IllegalStateException(
                        "[ADVERTENCIA] El videojuego '" + item.getVideojuego().getTitulo() + "' no está activo.");
            }
            int totalSolicitado = 0;
            for (DetalleVentaDP otro : items) {
                if (otro.getVideojuego().getIdVideojuego() == juego.getIdVideojuego()) {
                    totalSolicitado += otro.getCantidad();
                }
            }
            if (!juego.tieneStockDisponible(totalSolicitado)) {
                throw new IllegalStateException(
                        "[ADVERTENCIA] Stock insuficiente para '" + juego.getTitulo()
                                + "'. Unidades disponibles: " + juego.getStock() + ".");
            }
        }

        int nuevoIdVenta = generarSiguienteIdVenta();
        String numeroFactura = String.format("FAC-%04d", nuevoIdVenta);
        VentaDP nuevaVenta = new VentaDP(nuevoIdVenta, numeroFactura, LocalDateTime.now(), cliente, metodoPago);

        int nextDetalleId = generarSiguienteIdDetalle();
        for (DetalleVentaDP item : items) {
            VideojuegoDP juegoReal = buscarVideojuegoPorId(item.getVideojuego().getIdVideojuego());
            DetalleVentaDP detallePersistente = new DetalleVentaDP(
                    nextDetalleId++,
                    nuevoIdVenta,
                    juegoReal,
                    item.getCantidad(),
                    juegoReal.getPrecioUnitario());
            nuevaVenta.agregarDetalle(detallePersistente);
        }

        // Descontar stock y confirmar
        for (DetalleVentaDP detalle : nuevaVenta.getDetalles()) {
            detalle.getVideojuego().descontarStock(detalle.getCantidad());
        }
        nuevaVenta.confirmar();
        ventas.add(nuevaVenta);

        try {
            ventaMD.grabar(ventas);
            videojuegoMD.grabar(videojuegos);
        } catch (IOException ex) {
            // Deshacer en memoria para que pantalla y archivos no queden diferentes
            ventas.remove(nuevaVenta);
            for (DetalleVentaDP detalle : nuevaVenta.getDetalles()) {
                detalle.getVideojuego().reponerStock(detalle.getCantidad());
            }
            restaurarArchivos(ex);
            throw ex;
        }
        return nuevaVenta;
    }

    /**
     * Anula la venta y devuelve las unidades al stock.
     */
    public void anularVenta(int idVenta) throws IOException {
        VentaDP venta = buscarVentaPorId(idVenta);
        if (venta == null) {
            throw new IllegalArgumentException("[ERROR] No se encontró la venta seleccionada.");
        }
        String estadoAnterior = venta.getEstado();
        venta.anular();
        List<DetalleVentaDP> repuestos = new ArrayList<>();
        for (DetalleVentaDP detalle : venta.getDetalles()) {
            VideojuegoDP juego = buscarVideojuegoPorId(detalle.getVideojuego().getIdVideojuego());
            if (juego != null) {
                juego.reponerStock(detalle.getCantidad());
                repuestos.add(detalle);
            }
        }
        try {
            ventaMD.grabar(ventas);
            videojuegoMD.grabar(videojuegos);
        } catch (IOException ex) {
            venta.setEstado(estadoAnterior);
            for (DetalleVentaDP detalle : repuestos) {
                buscarVideojuegoPorId(detalle.getVideojuego().getIdVideojuego()).descontarStock(detalle.getCantidad());
            }
            restaurarArchivos(ex);
            throw ex;
        }
    }

    /**
     * Si fallo la grabacion, vuelve a grabar lo que quedo en memoria (ya deshecho)
     * para que los archivos coincidan otra vez.
     */
    private void restaurarArchivos(IOException errorOriginal) {
        try {
            ventaMD.grabar(ventas);
            videojuegoMD.grabar(videojuegos);
        } catch (IOException otro) {
            errorOriginal.addSuppressed(otro);
        }
    }

    /**
     * Suma el total de las ventas completadas.
     */
    public BigDecimal calcularTotalIngresosCompletados() {
        BigDecimal total = BigDecimal.ZERO;
        for (VentaDP v : ventas) {
            if (VentaDP.ESTADO_COMPLETADA.equals(v.getEstado())) {
                total = total.add(v.getTotal());
            }
        }
        return total;
    }

    /**
     * Cuenta las ventas completadas.
     */
    public int contarVentasCompletadas() {
        int count = 0;
        for (VentaDP v : ventas) {
            if (VentaDP.ESTADO_COMPLETADA.equals(v.getEstado())) {
                count++;
            }
        }
        return count;
    }

    private int generarSiguienteIdVideojuego() {
        int max = 0;
        for (VideojuegoDP v : videojuegos) {
            if (v.getIdVideojuego() > max) {
                max = v.getIdVideojuego();
            }
        }
        return max + 1;
    }

    private int generarSiguienteIdCliente() {
        int max = 0;
        for (ClienteDP c : clientes) {
            if (c.getIdCliente() > max) {
                max = c.getIdCliente();
            }
        }
        return max + 1;
    }

    private int generarSiguienteIdVenta() {
        int max = 0;
        for (VentaDP v : ventas) {
            if (v.getIdVenta() > max) {
                max = v.getIdVenta();
            }
        }
        return max + 1;
    }

    private int generarSiguienteIdDetalle() {
        int max = 0;
        for (VentaDP v : ventas) {
            for (DetalleVentaDP d : v.getDetalles()) {
                if (d.getIdDetalle() > max) {
                    max = d.getIdDetalle();
                }
            }
        }
        return max + 1;
    }
}
