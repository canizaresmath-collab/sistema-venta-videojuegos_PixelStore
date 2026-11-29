package com.pixelstore.gui;

import com.pixelstore.dp.TiendaDP;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Prueba de humo para verificar que los JFrames se construyen correctamente sin excepciones.
 */
class VistaSmokeTest {

    @TempDir
    Path tempDir;

    @Test
    void construirTodasLasVentanasJFrame() throws Exception {
        if (GraphicsEnvironment.isHeadless()) {
            return;
        }
        TiendaDP service = new TiendaDP(tempDir, true);

        SwingUtilities.invokeAndWait(() -> {
            MenuPrincipal menu = new MenuPrincipal(service);
            VentanaVideojuego inventario = new VentanaVideojuego(service, menu::actualizarIndicadores);
            VentanaCliente clientes = new VentanaCliente(service, menu::actualizarIndicadores);
            VentanaVenta ventas = new VentanaVenta(service, menu::actualizarIndicadores);

            assertFalse(menu.getTitle().isBlank());
            assertEquals("Inventario de Videojuegos Físicos - PixelStore", inventario.getTitle());
            assertEquals("Gestión de Clientes - PixelStore", clientes.getTitle());
            assertEquals("Punto de Venta e Historial - PixelStore", ventas.getTitle());

            ventas.dispose();
            clientes.dispose();
            inventario.dispose();
            menu.dispose();
        });
    }
}
