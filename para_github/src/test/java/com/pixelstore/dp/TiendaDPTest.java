package com.pixelstore.dp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias y de integración para el modelo, persistencia y servicio de tienda.
 */
class TiendaDPTest {

    @TempDir
    Path tempDir;

    @Test
    void registrarVideojuegoYValidarDuplicado() throws Exception {
        TiendaDP service = new TiendaDP(tempDir, false);

        VideojuegoDP v1 = service.registrarVideojuego(
                "PS5-010",
                "Elden Ring",
                "PS5",
                "RPG",
                "M",
                VideojuegoDP.CONDICION_NUEVO,
                new BigDecimal("59.99"),
                4);

        assertEquals(1, v1.getIdVideojuego());
        assertEquals("PS5-010", v1.getCodigo());
        assertEquals(1, service.listarVideojuegos().size());

        assertThrows(IllegalArgumentException.class, () -> service.registrarVideojuego(
                "ps5-010",
                "Elden Ring Duplicado",
                "PS5",
                "RPG",
                "M",
                VideojuegoDP.CONDICION_NUEVO,
                new BigDecimal("50.00"),
                2));
    }

    @Test
    void validarDatosInvalidosEnVideojuegoYCliente() {
        assertThrows(IllegalArgumentException.class, () -> new VideojuegoDP(
                1, "COD-1", "Juego", "PS5", "Acción", "T",
                VideojuegoDP.CONDICION_NUEVO, new BigDecimal("-10.00"), 5, true));

        assertThrows(IllegalArgumentException.class, () -> new VideojuegoDP(
                1, "COD-1", "Juego", "PS5", "Acción", "T",
                VideojuegoDP.CONDICION_NUEVO, new BigDecimal("20.00"), -1, true));

        assertThrows(IllegalArgumentException.class, () -> new ClienteDP(
                1, "123", "Juan", "Pérez", "0991112223", "juan@test.com", "Quito"));

        assertThrows(IllegalArgumentException.class, () -> new ClienteDP(
                1, "1712345675", "Juan", "Pérez", "0991112223", "correo_invalido", "Quito"));
    }

    @Test
    void flujoCompletoVentaYAnulacionConPersistencia() throws Exception {
        TiendaDP service = new TiendaDP(tempDir, false);

        VideojuegoDP juego = service.registrarVideojuego(
                "NSW-010", "Super Mario Bros. Wonder", "Nintendo Switch", "Plataformas",
                "E", VideojuegoDP.CONDICION_NUEVO, new BigDecimal("50.00"), 5);
        ClienteDP cliente = service.registrarCliente(
                "1722334453", "Ana", "Torres", "0998887776", "ana@mail.com", "Quito Norte");

        DetalleVentaDP detalle = new DetalleVentaDP(0, 0, juego, 2, juego.getPrecioUnitario());
        VentaDP venta = service.registrarVenta(cliente, "Tarjeta", List.of(detalle));

        assertEquals(VentaDP.ESTADO_COMPLETADA, venta.getEstado());
        assertEquals(new BigDecimal("100.00"), venta.getSubtotal());
        assertEquals(new BigDecimal("15.00"), venta.getIva());
        assertEquals(new BigDecimal("115.00"), venta.getTotal());
        assertEquals(3, juego.getStock());
        assertTrue(venta.generarComprobanteTexto().contains("Super Mario Bros. Wonder"));

        // Verificar persistencia al recargar en un nuevo servicio
        TiendaDP recargado = new TiendaDP(tempDir, false);
        assertEquals(1, recargado.listarVentas().size());
        assertEquals(3, recargado.buscarVideojuegoPorId(juego.getIdVideojuego()).getStock());

        // Anular venta y verificar reposición de stock
        recargado.anularVenta(venta.getIdVenta());
        assertEquals(VentaDP.ESTADO_ANULADA, recargado.buscarVentaPorId(venta.getIdVenta()).getEstado());
        assertEquals(5, recargado.buscarVideojuegoPorId(juego.getIdVideojuego()).getStock());
        assertThrows(IllegalStateException.class, () -> recargado.anularVenta(venta.getIdVenta()));
    }

    @Test
    void rechazarVentaSiStockEsInsuficiente() throws Exception {
        TiendaDP service = new TiendaDP(tempDir, false);
        VideojuegoDP juego = service.registrarVideojuego(
                "XBX-020", "Forza Horizon 5", "Xbox Series X", "Carreras",
                "E", VideojuegoDP.CONDICION_SEMINUEVO, new BigDecimal("40.00"), 2);
        ClienteDP cliente = service.registrarCliente(
                "1711112225", "Luis", "Vega", "0990001112", "luis@mail.com", "Quito Sur");

        DetalleVentaDP detalle = new DetalleVentaDP(0, 0, juego, 3, juego.getPrecioUnitario());
        assertThrows(IllegalStateException.class, () -> service.registrarVenta(cliente, "Efectivo", List.of(detalle)));
        assertEquals(2, juego.getStock());
        assertTrue(service.listarVentas().isEmpty());
    }

    @Test
    void detectarStockBajoYFiltrarCatalogo() throws Exception {
        TiendaDP service = new TiendaDP(tempDir, true);
        List<VideojuegoDP> bajos = service.listarVideojuegosStockBajo();
        assertFalse(bajos.isEmpty());
        for (VideojuegoDP v : bajos) {
            assertTrue(v.getStock() <= VideojuegoDP.UMBRAL_STOCK_BAJO);
        }

        List<VideojuegoDP> ps5 = service.buscarVideojuegos("", "PS5", true);
        assertEquals(2, ps5.size());
    }

    // ==================== PRUEBAS DE LOS ARREGLOS ====================

    @Test
    void textosConBarraInvertidaYBarraVerticalSobrevivenAlRecargar() throws Exception {
        TiendaDP service = new TiendaDP(tempDir, false);
        String direccionRara = "C:\\nuevo | piso \\p y \\\\ doble";
        service.registrarCliente("1722334453", "Ana", "Torres", "0998887776", "ana@mail.com", direccionRara);

        TiendaDP recargado = new TiendaDP(tempDir, false);
        assertEquals(direccionRara, recargado.listarClientes().get(0).getDireccion());
    }

    @Test
    void ventaConClienteInexistenteDetieneLaCargaSinBorrarDatos() throws Exception {
        TiendaDP service = new TiendaDP(tempDir, false);
        VideojuegoDP juego = service.registrarVideojuego("PS5-030", "Astro Bot", "PS5", "Plataformas",
                "E", VideojuegoDP.CONDICION_NUEVO, new BigDecimal("59.99"), 5);
        ClienteDP cliente = service.registrarCliente("1722334453", "Ana", "Torres", "0998887776", "ana@mail.com", "Quito");
        service.registrarVenta(cliente, "Efectivo", List.of(new DetalleVentaDP(0, 0, juego, 1, juego.getPrecioUnitario())));

        Files.writeString(tempDir.resolve("clientes.dat"), "");   // el cliente "desaparece"
        String ventasAntes = Files.readString(tempDir.resolve("ventas.dat"));

        IOException ex = assertThrows(IOException.class,
                () -> new TiendaDP(tempDir, false));
        assertTrue(ex.getMessage().contains("ventas.dat"), ex.getMessage());
        assertEquals(ventasAntes, Files.readString(tempDir.resolve("ventas.dat")));
    }

    @Test
    void lineaCorruptaIndicaArchivoYNumeroDeLinea() throws Exception {
        new TiendaDP(tempDir, true);
        Files.writeString(tempDir.resolve("videojuegos.dat"),
                Files.readString(tempDir.resolve("videojuegos.dat")) + "7|X|Juego|PS5|RPG|M|Nuevo|abc|1|true\n");

        IOException ex = assertThrows(IOException.class,
                () -> new TiendaDP(tempDir, true));
        assertTrue(ex.getMessage().contains("videojuegos.dat, línea 7"), ex.getMessage());
    }

    @Test
    void siFallaElGuardadoLaVentaSeDeshaceEnMemoria() throws Exception {
        TiendaDP service = new TiendaDP(tempDir, false);
        VideojuegoDP juego = service.registrarVideojuego("NSW-030", "Metroid Dread", "Nintendo Switch", "Acción",
                "T", VideojuegoDP.CONDICION_NUEVO, new BigDecimal("45.00"), 4);
        ClienteDP cliente = service.registrarCliente("1722334453", "Ana", "Torres", "0998887776", "ana@mail.com", "Quito");

        Path bloqueo = Files.createDirectory(tempDir.resolve("detalles_venta.dat.tmp")); // impide escribir
        assertThrows(IOException.class, () -> service.registrarVenta(
                cliente, "Tarjeta", List.of(new DetalleVentaDP(0, 0, juego, 2, juego.getPrecioUnitario()))));
        assertEquals(4, juego.getStock());
        assertTrue(service.listarVentas().isEmpty());

        Files.delete(bloqueo);
        TiendaDP recargado = new TiendaDP(tempDir, false);
        assertEquals(4, recargado.buscarVideojuegoPorId(juego.getIdVideojuego()).getStock());
        assertTrue(recargado.listarVentas().isEmpty());
    }

    @Test
    void cambiarElCodigoNoRompeHashSet() {
        VideojuegoDP v = new VideojuegoDP(1, "PS5-001", "Juego", "PS5", "Acción", "T",
                VideojuegoDP.CONDICION_NUEVO, new BigDecimal("10.00"), 1, true);
        Set<VideojuegoDP> conjunto = new HashSet<>(List.of(v));
        v.setCodigo("PS5-999");
        assertTrue(conjunto.contains(v));
    }

    @Test
    void ventaRechazaEstadosInvalidosYQuitarItemsSiNoEstaPendiente() {
        ClienteDP c = new ClienteDP(1, "1722334453", "Ana", "Torres", "0998887776", "ana@mail.com", "Quito");
        VideojuegoDP v = new VideojuegoDP(1, "PS5-001", "Juego", "PS5", "Acción", "T",
                VideojuegoDP.CONDICION_NUEVO, new BigDecimal("10.00"), 5, true);
        VentaDP venta = new VentaDP(1, "FAC-0001", null, c, "Efectivo");
        venta.agregarDetalle(new DetalleVentaDP(1, 1, v, 1, v.getPrecioUnitario()));

        assertThrows(IllegalArgumentException.class, () -> venta.setEstado("Pagada"));
        venta.confirmar();
        assertThrows(IllegalStateException.class, () -> venta.removerDetalle(0));
    }
}
