package com.pixelstore.md;

import com.pixelstore.dp.ClienteDP;
import com.pixelstore.dp.DetalleVentaDP;
import com.pixelstore.dp.VentaDP;
import com.pixelstore.dp.VideojuegoDP;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.pixelstore.md.ArchivoMD.SEP;
import static com.pixelstore.md.ArchivoMD.columnas;
import static com.pixelstore.md.ArchivoMD.desescapar;
import static com.pixelstore.md.ArchivoMD.errorDeLinea;
import static com.pixelstore.md.ArchivoMD.escapar;

/**
 * Manejo de datos de las ventas y sus detalles (archivos ventas.dat y detalles_venta.dat).
 */
public class VentaMD {

    private final Path archivoVentas;
    private final Path archivoDetalles;

    public VentaMD(Path directorioDatos) {
        this.archivoVentas = directorioDatos.resolve("ventas.dat");
        this.archivoDetalles = directorioDatos.resolve("detalles_venta.dat");
    }

    /**
     * Consulta general: devuelve todas las ventas con sus detalles. Necesita los clientes y
     * videojuegos ya cargados porque cada venta guarda solo el ID del cliente y de cada juego.
     */
    public List<VentaDP> consultar(List<ClienteDP> clientes, List<VideojuegoDP> videojuegos) throws IOException {
        List<VentaDP> ventas = new ArrayList<>();
        if (Files.notExists(archivoVentas)) {
            return ventas;
        }
        Map<Integer, ClienteDP> mapaClientes = new HashMap<>();
        for (ClienteDP c : clientes) {
            mapaClientes.put(c.getIdCliente(), c);
        }
        Map<Integer, VideojuegoDP> mapaJuegos = new HashMap<>();
        for (VideojuegoDP v : videojuegos) {
            mapaJuegos.put(v.getIdVideojuego(), v);
        }
        Map<Integer, VentaDP> mapaVentas = new HashMap<>();

        List<String> lineasVenta = ArchivoMD.leerLineas(archivoVentas);
        for (int n = 0; n < lineasVenta.size(); n++) {
            String linea = lineasVenta.get(n);
            if (linea.isBlank()) {
                continue;
            }
            try {
                String[] c = columnas(linea, 6);
                int idVenta = Integer.parseInt(c[0]);
                String numFactura = desescapar(c[1]);
                LocalDateTime fecha = LocalDateTime.parse(c[2], VentaDP.FORMATO_FECHA);
                int idCliente = Integer.parseInt(c[3]);
                String metodoPago = desescapar(c[4]);
                String estado = desescapar(c[5]);

                ClienteDP cliente = mapaClientes.get(idCliente);
                if (cliente == null) {
                    throw new IllegalStateException("la venta " + numFactura + " hace referencia al cliente "
                            + idCliente + ", que no existe en clientes.dat");
                }
                VentaDP venta = new VentaDP(idVenta, numFactura, fecha, cliente, metodoPago);
                venta.setEstado(estado);
                if (mapaVentas.put(idVenta, venta) != null) {
                    throw new IllegalStateException("el ID de venta " + idVenta + " está repetido");
                }
                ventas.add(venta);
            } catch (RuntimeException ex) {
                throw errorDeLinea(archivoVentas, n, ex);
            }
        }

        if (Files.exists(archivoDetalles)) {
            List<String> lineasDetalle = ArchivoMD.leerLineas(archivoDetalles);
            for (int n = 0; n < lineasDetalle.size(); n++) {
                String linea = lineasDetalle.get(n);
                if (linea.isBlank()) {
                    continue;
                }
                try {
                    String[] c = columnas(linea, 5);
                    int idDetalle = Integer.parseInt(c[0]);
                    int idVenta = Integer.parseInt(c[1]);
                    int idVideojuego = Integer.parseInt(c[2]);
                    int cantidad = Integer.parseInt(c[3]);
                    BigDecimal precioUnit = new BigDecimal(c[4]);

                    VentaDP venta = mapaVentas.get(idVenta);
                    VideojuegoDP juego = mapaJuegos.get(idVideojuego);
                    if (venta == null) {
                        throw new IllegalStateException("el detalle " + idDetalle + " pertenece a la venta "
                                + idVenta + ", que no existe en ventas.dat");
                    }
                    if (juego == null) {
                        throw new IllegalStateException("el detalle " + idDetalle + " hace referencia al videojuego "
                                + idVideojuego + ", que no existe en videojuegos.dat");
                    }
                    String estadoPrevio = venta.getEstado();
                    venta.setEstado(VentaDP.ESTADO_PENDIENTE);
                    venta.agregarDetalle(new DetalleVentaDP(idDetalle, idVenta, juego, cantidad, precioUnit));
                    venta.setEstado(estadoPrevio);
                } catch (RuntimeException ex) {
                    throw errorDeLinea(archivoDetalles, n, ex);
                }
            }
        }
        return ventas;
    }

    /**
     * Graba todas las ventas y sus detalles. Se usa al registrar y al anular una venta.
     */
    public void grabar(List<VentaDP> ventas) throws IOException {
        List<String> lineasVentas = new ArrayList<>();
        List<String> lineasDetalles = new ArrayList<>();
        for (VentaDP v : ventas) {
            lineasVentas.add(String.join(
                    SEP,
                    String.valueOf(v.getIdVenta()),
                    escapar(v.getNumeroFactura()),
                    v.getFechaVenta().format(VentaDP.FORMATO_FECHA),
                    String.valueOf(v.getCliente().getIdCliente()),
                    escapar(v.getMetodoPago()),
                    escapar(v.getEstado())
            ));
            for (DetalleVentaDP d : v.getDetalles()) {
                lineasDetalles.add(String.join(
                        SEP,
                        String.valueOf(d.getIdDetalle()),
                        String.valueOf(v.getIdVenta()),
                        String.valueOf(d.getVideojuego().getIdVideojuego()),
                        String.valueOf(d.getCantidad()),
                        d.getPrecioUnitario().toPlainString()
                ));
            }
        }
        ArchivoMD.escribirSeguro(archivoDetalles, lineasDetalles);
        ArchivoMD.escribirSeguro(archivoVentas, lineasVentas);
    }
}
