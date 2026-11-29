package com.pixelstore.dp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de las mejoras: cédula/RUC, teléfono, formato del comprobante y cálculo único del IVA.
 */
class MejorasTest {

    @TempDir
    Path tempDir;

    @Test
    void cedulaConDigitoVerificador() {
        assertTrue(ValidadorEcuador.esCedulaValida("1723456784"));
        assertTrue(ValidadorEcuador.esCedulaValida("0926687856"));
        assertFalse(ValidadorEcuador.esCedulaValida("1723456789"));  // verificador incorrecto
        assertFalse(ValidadorEcuador.esCedulaValida("2523456784"));  // provincia 25 no existe
        assertFalse(ValidadorEcuador.esCedulaValida("1773456784"));  // tercer dígito >= 6
        assertFalse(ValidadorEcuador.esCedulaValida("17234567"));
    }

    @Test
    void rucDePersonaNaturalYSociedad() {
        assertTrue(ValidadorEcuador.esRucValido("1723456784001"));
        assertFalse(ValidadorEcuador.esRucValido("1723456789001")); // cédula base inválida
        assertFalse(ValidadorEcuador.esRucValido("1723456784000")); // establecimiento 000
        assertTrue(ValidadorEcuador.esRucValido("1790012345001"));  // sociedad privada
        assertTrue(ValidadorEcuador.esIdentificacionValida(" 1723456784 "));
    }

    @Test
    void telefonosDeEcuador() {
        assertTrue(ValidadorEcuador.esTelefonoValido("0991234567"));
        assertTrue(ValidadorEcuador.esTelefonoValido("099 123 4567"));
        assertTrue(ValidadorEcuador.esTelefonoValido("(02) 234-5678"));
        assertFalse(ValidadorEcuador.esTelefonoValido("12345"));
        assertFalse(ValidadorEcuador.esTelefonoValido("0891234567"));
        assertFalse(ValidadorEcuador.esTelefonoValido("abc"));
    }

    @Test
    void servicioRechazaCedulaYTelefonoInvalidosYNormalizaTelefono() throws Exception {
        TiendaDP service = new TiendaDP(tempDir, false);
        assertThrows(IllegalArgumentException.class, () -> service.registrarCliente(
                "1723456789", "Ana", "Torres", "0998887776", "ana@mail.com", "Quito"));
        assertThrows(IllegalArgumentException.class, () -> service.registrarCliente(
                "1723456784", "Ana", "Torres", "12345", "ana@mail.com", "Quito"));

        ClienteDP c = service.registrarCliente(
                "1723456784", "Ana", "Torres", "099-888-7776", "ana@mail.com", "Quito");
        assertEquals("0998887776", c.getTelefono());
        assertThrows(IllegalArgumentException.class, () -> service.actualizarCliente(
                c.getIdCliente(), "1723456789", "Ana", "Torres", "0998887776", "ana@mail.com", "Quito"));
    }

    @Test
    void comprobanteUsaPuntoDecimalAunqueElSistemaEsteEnEspanol() {
        Locale anterior = Locale.getDefault();
        try {
            Locale.setDefault(Locale.forLanguageTag("es-EC"));
            ClienteDP c = new ClienteDP(1, "1723456784", "Ana", "Torres", "0998887776", "ana@mail.com", "Quito");
            VideojuegoDP v = new VideojuegoDP(1, "PS5-001", "Juego", "PS5", "Acción", "T",
                    VideojuegoDP.CONDICION_NUEVO, new BigDecimal("69.99"), 5, true);
            VentaDP venta = new VentaDP(1, "FAC-0001", null, c, "Efectivo");
            venta.agregarDetalle(new DetalleVentaDP(1, 1, v, 1, v.getPrecioUnitario()));

            String texto = venta.generarComprobanteTexto();
            assertTrue(texto.contains("69.99"), texto);
            assertFalse(texto.contains("69,99"), texto);
        } finally {
            Locale.setDefault(anterior);
        }
    }

    @Test
    void ivaDelCarritoYDeLaVentaSalenDelMismoCalculo() {
        ClienteDP c = new ClienteDP(1, "1723456784", "Ana", "Torres", "0998887776", "ana@mail.com", "Quito");
        VideojuegoDP v = new VideojuegoDP(1, "PS5-001", "Juego", "PS5", "Acción", "T",
                VideojuegoDP.CONDICION_NUEVO, new BigDecimal("33.33"), 5, true);
        List<DetalleVentaDP> carrito = List.of(new DetalleVentaDP(0, 0, v, 3, v.getPrecioUnitario()));
        VentaDP venta = new VentaDP(1, "FAC-0001", null, c, "Efectivo");
        venta.agregarDetalle(new DetalleVentaDP(1, 1, v, 3, v.getPrecioUnitario()));

        BigDecimal subtotal = VentaDP.sumarSubtotal(carrito);
        assertEquals(new BigDecimal("99.99"), subtotal);
        assertEquals(venta.getIva(), VentaDP.calcularIva(subtotal));
        assertEquals(venta.getTotal(), VentaDP.calcularTotal(subtotal));
        assertEquals(new BigDecimal("15.00"), venta.getIva());
        assertEquals(new BigDecimal("114.99"), venta.getTotal());
    }
}
