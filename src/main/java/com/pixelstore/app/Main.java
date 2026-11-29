package com.pixelstore.app;

import com.pixelstore.dp.TiendaDP;
import com.pixelstore.md.ArchivoMD;
import com.pixelstore.gui.EstilosUI;
import com.pixelstore.gui.MenuPrincipal;

import javax.swing.*;
import java.nio.file.Path;

/**
 * Punto de entrada principal del Sistema de Gestión y Venta de Videojuegos Físicos.
 */
public class Main {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
            // Se mantiene el Look & Feel por defecto si Nimbus no está disponible.
        }

        SwingUtilities.invokeLater(() -> {
            try {
                Path directorio = ArchivoMD.resolver();
                TiendaDP tiendaDP = new TiendaDP(directorio, true);
                MenuPrincipal menu = new MenuPrincipal(tiendaDP);
                menu.setVisible(true);
            } catch (Exception ex) {
                EstilosUI.mostrarError(null, "Error al iniciar la aplicación: " + ex.getMessage());
            }
        });
    }
}
