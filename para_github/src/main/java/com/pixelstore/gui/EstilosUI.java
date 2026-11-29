package com.pixelstore.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * Utilidades de estilo visual y mensajería estandarizada para las pantallas Swing.
 */
public final class EstilosUI {

    public static final Color COLOR_PRIMARIO = new Color(30, 41, 59);       // Slate oscuro
    public static final Color COLOR_ACENTO = new Color(79, 70, 229);        // Índigo
    public static final Color COLOR_EXITO = new Color(5, 150, 105);         // Verde esmeralda
    public static final Color COLOR_ADVERTENCIA = new Color(217, 119, 6);   // Ámbar
    public static final Color COLOR_PELIGRO = new Color(220, 38, 38);       // Rojo
    public static final Color COLOR_FONDO = new Color(248, 250, 252);       // Gris muy claro
    public static final Color COLOR_TARJETA = Color.WHITE;
    public static final Color COLOR_BORDE = new Color(203, 213, 225);
    public static final Color COLOR_TEXTO_SUAVE = new Color(100, 116, 139);

    public static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FUENTE_NORMAL = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FUENTE_BOTON = new Font("Segoe UI", Font.BOLD, 13);

    private EstilosUI() {
    }

    /**
     * Crea un panel de encabezado superior uniforme para los JFrame.
     */
    public static JPanel crearEncabezado(String titulo, String subtitulo) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setBackground(COLOR_PRIMARIO);
        panel.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel(subtitulo);
        lblSubtitulo.setFont(FUENTE_NORMAL);
        lblSubtitulo.setForeground(new Color(203, 213, 225));

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(lblSubtitulo, BorderLayout.SOUTH);
        return panel;
    }

    /**
     * Crea un botón estilizado con color de fondo personalizado.
     */
    public static JButton crearBoton(String texto, Color fondo) {
        JButton boton = new JButton(texto);
        boton.setFont(FUENTE_BOTON);
        boton.setBackground(fondo);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setOpaque(true);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.setBorder(new EmptyBorder(8, 16, 8, 16));
        return boton;
    }

    /**
     * Crea un panel tipo tarjeta con borde sutil.
     */
    public static JPanel crearTarjeta(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(COLOR_TARJETA);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_BORDE, 1, true),
                new EmptyBorder(12, 14, 12, 14)));
        return panel;
    }

    /**
     * Configura estilo visual estándar para una tabla Swing.
     */
    public static void configurarTabla(JTable tabla) {
        tabla.setFont(FUENTE_NORMAL);
        tabla.setRowHeight(26);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setFont(FUENTE_SUBTITULO);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setGridColor(new Color(226, 232, 240));
    }

    public static void mostrarExito(Component parent, String mensaje) {
        String texto = mensaje.startsWith("[ÉXITO]") ? mensaje : "[ÉXITO] " + mensaje;
        JOptionPane.showMessageDialog(parent, texto, "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void mostrarAdvertencia(Component parent, String mensaje) {
        String texto = mensaje.startsWith("[ADVERTENCIA]") ? mensaje : "[ADVERTENCIA] " + mensaje;
        JOptionPane.showMessageDialog(parent, texto, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }

    public static void mostrarError(Component parent, String mensaje) {
        String texto = mensaje.startsWith("[ERROR]") ? mensaje : "[ERROR] " + mensaje;
        JOptionPane.showMessageDialog(parent, texto, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmarAccion(Component parent, String pregunta) {
        int opcion = JOptionPane.showConfirmDialog(
                parent,
                pregunta,
                "Confirmar acción",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        return opcion == JOptionPane.YES_OPTION;
    }
}
