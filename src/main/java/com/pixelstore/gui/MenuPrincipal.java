package com.pixelstore.gui;

import com.pixelstore.dp.VideojuegoDP;
import com.pixelstore.dp.TiendaDP;

import java.util.List;

/**
 * Ventana principal (JFrame Form) del sistema PixelStore que coordina el acceso a cada módulo.
 * El diseño se edita desde la pestaña "Design" de NetBeans.
 */
public class MenuPrincipal extends javax.swing.JFrame {

    private final TiendaDP tiendaDP;

    /**
     * Crea el menú principal.
     */
    public MenuPrincipal(TiendaDP tiendaDP) {
        this.tiendaDP = tiendaDP;
        initComponents();
        actualizarIndicadores();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelRaiz = new javax.swing.JPanel();
        panelEncabezado = new javax.swing.JPanel();
        lblTituloVentana = new javax.swing.JLabel();
        lblSubtituloVentana = new javax.swing.JLabel();
        panelCuerpo = new javax.swing.JPanel();
        panelKpis = new javax.swing.JPanel();
        panelKpi1 = new javax.swing.JPanel();
        lblKpiTitulo1 = new javax.swing.JLabel();
        lblTotalJuegos = new javax.swing.JLabel();
        panelKpi2 = new javax.swing.JPanel();
        lblKpiTitulo2 = new javax.swing.JLabel();
        lblStockBajo = new javax.swing.JLabel();
        panelKpi3 = new javax.swing.JPanel();
        lblKpiTitulo3 = new javax.swing.JLabel();
        lblTotalClientes = new javax.swing.JLabel();
        panelKpi4 = new javax.swing.JPanel();
        lblKpiTitulo4 = new javax.swing.JLabel();
        lblTotalVentas = new javax.swing.JLabel();
        panelModulos = new javax.swing.JPanel();
        btnInventario = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnVentas = new javax.swing.JButton();
        btnAlertas = new javax.swing.JButton();
        panelPie = new javax.swing.JPanel();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("PixelStore - Sistema de Venta de Videojuegos Físicos");

        panelRaiz.setBackground(new java.awt.Color(248, 250, 252));
        panelRaiz.setPreferredSize(new java.awt.Dimension(820, 520));
        panelRaiz.setLayout(new java.awt.BorderLayout(16, 16));
        panelEncabezado.setBackground(new java.awt.Color(30, 41, 59));
        panelEncabezado.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 20, 14, 20));
        panelEncabezado.setLayout(new java.awt.BorderLayout(0, 4));
        lblTituloVentana.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblTituloVentana.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloVentana.setText("PIXELSTORE — Sistema de Gestión y Venta de Videojuegos Físicos");
        panelEncabezado.add(lblTituloVentana, java.awt.BorderLayout.PAGE_START);

        lblSubtituloVentana.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblSubtituloVentana.setForeground(new java.awt.Color(203, 213, 225));
        lblSubtituloVentana.setText("Control de inventario por plataforma, gestión de clientes y facturación en punto de venta");
        panelEncabezado.add(lblSubtituloVentana, java.awt.BorderLayout.PAGE_END);

        panelRaiz.add(panelEncabezado, java.awt.BorderLayout.PAGE_START);

        panelCuerpo.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 20, 20, 20));
        panelCuerpo.setOpaque(false);
        panelCuerpo.setLayout(new java.awt.BorderLayout(16, 16));
        panelKpis.setOpaque(false);
        panelKpis.setLayout(new java.awt.GridLayout(1, 4, 12, 12));
        panelKpi1.setBackground(new java.awt.Color(255, 255, 255));
        panelKpi1.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelKpi1.setLayout(new java.awt.BorderLayout(4, 6));
        lblKpiTitulo1.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblKpiTitulo1.setForeground(new java.awt.Color(100, 116, 139));
        lblKpiTitulo1.setText("Títulos en Catálogo");
        panelKpi1.add(lblKpiTitulo1, java.awt.BorderLayout.PAGE_START);

        lblTotalJuegos.setFont(new java.awt.Font("Segoe UI", 1, 24));
        lblTotalJuegos.setForeground(new java.awt.Color(79, 70, 229));
        lblTotalJuegos.setText("0");
        panelKpi1.add(lblTotalJuegos, java.awt.BorderLayout.CENTER);

        panelKpis.add(panelKpi1);

        panelKpi2.setBackground(new java.awt.Color(255, 255, 255));
        panelKpi2.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelKpi2.setLayout(new java.awt.BorderLayout(4, 6));
        lblKpiTitulo2.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblKpiTitulo2.setForeground(new java.awt.Color(100, 116, 139));
        lblKpiTitulo2.setText("Alertas Stock Bajo");
        panelKpi2.add(lblKpiTitulo2, java.awt.BorderLayout.PAGE_START);

        lblStockBajo.setFont(new java.awt.Font("Segoe UI", 1, 24));
        lblStockBajo.setForeground(new java.awt.Color(217, 119, 6));
        lblStockBajo.setText("0");
        panelKpi2.add(lblStockBajo, java.awt.BorderLayout.CENTER);

        panelKpis.add(panelKpi2);

        panelKpi3.setBackground(new java.awt.Color(255, 255, 255));
        panelKpi3.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelKpi3.setLayout(new java.awt.BorderLayout(4, 6));
        lblKpiTitulo3.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblKpiTitulo3.setForeground(new java.awt.Color(100, 116, 139));
        lblKpiTitulo3.setText("Clientes Registrados");
        panelKpi3.add(lblKpiTitulo3, java.awt.BorderLayout.PAGE_START);

        lblTotalClientes.setFont(new java.awt.Font("Segoe UI", 1, 24));
        lblTotalClientes.setForeground(new java.awt.Color(30, 41, 59));
        lblTotalClientes.setText("0");
        panelKpi3.add(lblTotalClientes, java.awt.BorderLayout.CENTER);

        panelKpis.add(panelKpi3);

        panelKpi4.setBackground(new java.awt.Color(255, 255, 255));
        panelKpi4.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelKpi4.setLayout(new java.awt.BorderLayout(4, 6));
        lblKpiTitulo4.setFont(new java.awt.Font("Segoe UI", 0, 12));
        lblKpiTitulo4.setForeground(new java.awt.Color(100, 116, 139));
        lblKpiTitulo4.setText("Ingresos por Ventas");
        panelKpi4.add(lblKpiTitulo4, java.awt.BorderLayout.PAGE_START);

        lblTotalVentas.setFont(new java.awt.Font("Segoe UI", 1, 24));
        lblTotalVentas.setForeground(new java.awt.Color(5, 150, 105));
        lblTotalVentas.setText("$0.00");
        panelKpi4.add(lblTotalVentas, java.awt.BorderLayout.CENTER);

        panelKpis.add(panelKpi4);

        panelCuerpo.add(panelKpis, java.awt.BorderLayout.PAGE_START);

        panelModulos.setBackground(new java.awt.Color(255, 255, 255));
        panelModulos.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelModulos.setLayout(new java.awt.GridLayout(2, 2, 14, 14));
        btnInventario.setBackground(new java.awt.Color(79, 70, 229));
        btnInventario.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnInventario.setForeground(new java.awt.Color(255, 255, 255));
        btnInventario.setText("1. Inventario de Videojuegos");
        btnInventario.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnInventario.setBorderPainted(false);
        btnInventario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnInventario.setFocusPainted(false);
        btnInventario.setOpaque(true);
        btnInventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInventarioActionPerformed(evt);
            }
        });
        panelModulos.add(btnInventario);

        btnClientes.setBackground(new java.awt.Color(30, 41, 59));
        btnClientes.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnClientes.setForeground(new java.awt.Color(255, 255, 255));
        btnClientes.setText("2. Gestión de Clientes");
        btnClientes.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnClientes.setBorderPainted(false);
        btnClientes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnClientes.setFocusPainted(false);
        btnClientes.setOpaque(true);
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });
        panelModulos.add(btnClientes);

        btnVentas.setBackground(new java.awt.Color(5, 150, 105));
        btnVentas.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnVentas.setForeground(new java.awt.Color(255, 255, 255));
        btnVentas.setText("3. Punto de Venta e Historial");
        btnVentas.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnVentas.setBorderPainted(false);
        btnVentas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnVentas.setFocusPainted(false);
        btnVentas.setOpaque(true);
        btnVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVentasActionPerformed(evt);
            }
        });
        panelModulos.add(btnVentas);

        btnAlertas.setBackground(new java.awt.Color(217, 119, 6));
        btnAlertas.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnAlertas.setForeground(new java.awt.Color(255, 255, 255));
        btnAlertas.setText("4. Ver Alertas de Stock Bajo");
        btnAlertas.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnAlertas.setBorderPainted(false);
        btnAlertas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAlertas.setFocusPainted(false);
        btnAlertas.setOpaque(true);
        btnAlertas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlertasActionPerformed(evt);
            }
        });
        panelModulos.add(btnAlertas);

        panelCuerpo.add(panelModulos, java.awt.BorderLayout.CENTER);

        panelPie.setOpaque(false);
        panelPie.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 5, 5));
        btnSalir.setBackground(new java.awt.Color(220, 38, 38));
        btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnSalir.setForeground(new java.awt.Color(255, 255, 255));
        btnSalir.setText("Salir del Sistema");
        btnSalir.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnSalir.setBorderPainted(false);
        btnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalir.setFocusPainted(false);
        btnSalir.setOpaque(true);
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        panelPie.add(btnSalir);

        panelCuerpo.add(panelPie, java.awt.BorderLayout.PAGE_END);

        panelRaiz.add(panelCuerpo, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelRaiz, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnInventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInventarioActionPerformed
        new VentanaVideojuego(tiendaDP, this::actualizarIndicadores).setVisible(true);
    }//GEN-LAST:event_btnInventarioActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        new VentanaCliente(tiendaDP, this::actualizarIndicadores).setVisible(true);
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVentasActionPerformed
        new VentanaVenta(tiendaDP, this::actualizarIndicadores).setVisible(true);
    }//GEN-LAST:event_btnVentasActionPerformed

    private void btnAlertasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlertasActionPerformed
        mostrarAlertasStockBajo();
    }//GEN-LAST:event_btnAlertasActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        if (EstilosUI.confirmarAccion(this, "¿Desea salir del sistema?")) {
            dispose();
            System.exit(0);
        }
    }//GEN-LAST:event_btnSalirActionPerformed

    /**
     * Actualiza los indicadores del tablero principal con los datos vigentes.
     */
    public final void actualizarIndicadores() {
        lblTotalJuegos.setText(String.valueOf(tiendaDP.listarVideojuegos().size()));
        lblStockBajo.setText(String.valueOf(tiendaDP.listarVideojuegosStockBajo().size()));
        lblTotalClientes.setText(String.valueOf(tiendaDP.listarClientes().size()));
        lblTotalVentas.setText("$" + tiendaDP.calcularTotalIngresosCompletados().toPlainString());
    }

    private void mostrarAlertasStockBajo() {
        List<VideojuegoDP> bajos = tiendaDP.listarVideojuegosStockBajo();
        if (bajos.isEmpty()) {
            EstilosUI.mostrarExito(this, "Todos los videojuegos activos cuentan con stock suficiente.");
            return;
        }
        StringBuilder sb = new StringBuilder("Videojuegos con stock bajo (<= " + VideojuegoDP.UMBRAL_STOCK_BAJO + " unidades):\n\n");
        for (VideojuegoDP v : bajos) {
            sb.append("• [").append(v.getCodigo()).append("] ")
                    .append(v.getTitulo())
                    .append(" (").append(v.getPlataforma()).append(")")
                    .append(" — Stock actual: ").append(v.getStock()).append("\n");
        }
        EstilosUI.mostrarAdvertencia(this, sb.toString());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlertas;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnInventario;
    private javax.swing.JButton btnSalir;
    private javax.swing.JButton btnVentas;
    private javax.swing.JLabel lblKpiTitulo1;
    private javax.swing.JLabel lblKpiTitulo2;
    private javax.swing.JLabel lblKpiTitulo3;
    private javax.swing.JLabel lblKpiTitulo4;
    private javax.swing.JLabel lblStockBajo;
    private javax.swing.JLabel lblSubtituloVentana;
    private javax.swing.JLabel lblTituloVentana;
    private javax.swing.JLabel lblTotalClientes;
    private javax.swing.JLabel lblTotalJuegos;
    private javax.swing.JLabel lblTotalVentas;
    private javax.swing.JPanel panelCuerpo;
    private javax.swing.JPanel panelEncabezado;
    private javax.swing.JPanel panelKpi1;
    private javax.swing.JPanel panelKpi2;
    private javax.swing.JPanel panelKpi3;
    private javax.swing.JPanel panelKpi4;
    private javax.swing.JPanel panelKpis;
    private javax.swing.JPanel panelModulos;
    private javax.swing.JPanel panelPie;
    private javax.swing.JPanel panelRaiz;
    // End of variables declaration//GEN-END:variables
}
