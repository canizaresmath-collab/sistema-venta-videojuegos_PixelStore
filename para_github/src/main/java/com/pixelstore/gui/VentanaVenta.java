package com.pixelstore.gui;

import com.pixelstore.dp.ClienteDP;
import com.pixelstore.dp.DetalleVentaDP;
import com.pixelstore.dp.VentaDP;
import com.pixelstore.dp.VideojuegoDP;
import com.pixelstore.dp.TiendaDP;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Ventana (JFrame Form) para el registro de ventas físicas, emisión de comprobante e historial/anulación.
 * El diseño se edita desde la pestaña "Design" de NetBeans.
 */
public class VentanaVenta extends javax.swing.JFrame {

    private final TiendaDP tiendaDP;
    private final Runnable onDataChanged;
    private final List<DetalleVentaDP> carrito = new ArrayList<>();
    private DefaultTableModel modeloCarrito;
    private DefaultTableModel modeloHistorial;

    /**
     * Crea la ventana de punto de venta.
     */
    public VentanaVenta(TiendaDP tiendaDP, Runnable onDataChanged) {
        this.tiendaDP = tiendaDP;
        this.onDataChanged = onDataChanged;
        initComponents();

        modeloCarrito = (DefaultTableModel) tablaCarrito.getModel();
        modeloHistorial = (DefaultTableModel) tablaHistorial.getModel();
        EstilosUI.configurarTabla(tablaCarrito);
        EstilosUI.configurarTabla(tablaHistorial);
        configurarRenderizadorHistorial();

        recargarCombos();
        actualizarTotalesCarrito();
        cargarHistorial();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelRaiz = new javax.swing.JPanel();
        panelEncabezado = new javax.swing.JPanel();
        lblTituloVentana = new javax.swing.JLabel();
        lblSubtituloVentana = new javax.swing.JLabel();
        panelContenedor = new javax.swing.JPanel();
        pestanas = new javax.swing.JTabbedPane();
        panelNuevaVenta = new javax.swing.JPanel();
        panelSeleccion = new javax.swing.JPanel();
        filaCliente = new javax.swing.JPanel();
        lblCliente = new javax.swing.JLabel();
        cmbClientes = new javax.swing.JComboBox<>();
        lblFacturaSiguiente = new javax.swing.JLabel();
        lblNumeroFactura = new javax.swing.JLabel();
        btnRecargarListas = new javax.swing.JButton();
        filaProducto = new javax.swing.JPanel();
        lblVideojuego = new javax.swing.JLabel();
        cmbVideojuegos = new javax.swing.JComboBox<>();
        lblCantidad = new javax.swing.JLabel();
        spnCantidad = new javax.swing.JSpinner();
        btnAgregar = new javax.swing.JButton();
        btnQuitar = new javax.swing.JButton();
        scrollCarrito = new javax.swing.JScrollPane();
        tablaCarrito = new javax.swing.JTable();
        panelResumen = new javax.swing.JPanel();
        lblResumen = new javax.swing.JLabel();
        panelTotales = new javax.swing.JPanel();
        lblMetodoPago = new javax.swing.JLabel();
        cmbMetodoPago = new javax.swing.JComboBox<>();
        lblSubtotalTexto = new javax.swing.JLabel();
        lblSubtotal = new javax.swing.JLabel();
        lblIvaTexto = new javax.swing.JLabel();
        lblIva = new javax.swing.JLabel();
        lblTotalTexto = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        panelBotonesVenta = new javax.swing.JPanel();
        btnConfirmar = new javax.swing.JButton();
        btnVaciarCarrito = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        panelHistorial = new javax.swing.JPanel();
        panelAccionesHistorial = new javax.swing.JPanel();
        btnVerComprobante = new javax.swing.JButton();
        btnAnular = new javax.swing.JButton();
        btnRefrescar = new javax.swing.JButton();
        scrollHistorial = new javax.swing.JScrollPane();
        tablaHistorial = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Punto de Venta e Historial - PixelStore");

        panelRaiz.setBackground(new java.awt.Color(248, 250, 252));
        panelRaiz.setPreferredSize(new java.awt.Dimension(1080, 660));
        panelRaiz.setLayout(new java.awt.BorderLayout(12, 12));
        panelEncabezado.setBackground(new java.awt.Color(30, 41, 59));
        panelEncabezado.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 20, 14, 20));
        panelEncabezado.setLayout(new java.awt.BorderLayout(0, 4));
        lblTituloVentana.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblTituloVentana.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloVentana.setText("Punto de Venta y Facturación Física");
        panelEncabezado.add(lblTituloVentana, java.awt.BorderLayout.PAGE_START);

        lblSubtituloVentana.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblSubtituloVentana.setForeground(new java.awt.Color(203, 213, 225));
        lblSubtituloVentana.setText("Procese ventas con validación de stock en tiempo real, consulte comprobantes o anule transacciones");
        panelEncabezado.add(lblSubtituloVentana, java.awt.BorderLayout.PAGE_END);

        panelRaiz.add(panelEncabezado, java.awt.BorderLayout.PAGE_START);

        panelContenedor.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 12, 12));
        panelContenedor.setOpaque(false);
        panelContenedor.setLayout(new java.awt.BorderLayout());
        pestanas.setFont(new java.awt.Font("Segoe UI", 1, 14));
        panelNuevaVenta.setBackground(new java.awt.Color(248, 250, 252));
        panelNuevaVenta.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 4, 4, 4));
        panelNuevaVenta.setLayout(new java.awt.BorderLayout(12, 12));
        panelSeleccion.setBackground(new java.awt.Color(255, 255, 255));
        panelSeleccion.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelSeleccion.setLayout(new java.awt.GridLayout(2, 1, 8, 8));
        filaCliente.setOpaque(false);
        filaCliente.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 2));
        lblCliente.setText("Cliente:");
        filaCliente.add(lblCliente);

        cmbClientes.setPreferredSize(new java.awt.Dimension(380, 28));
        filaCliente.add(cmbClientes);

        lblFacturaSiguiente.setText("   Factura siguiente:");
        filaCliente.add(lblFacturaSiguiente);

        lblNumeroFactura.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblNumeroFactura.setForeground(new java.awt.Color(79, 70, 229));
        lblNumeroFactura.setText("FAC-0000");
        filaCliente.add(lblNumeroFactura);

        btnRecargarListas.setBackground(new java.awt.Color(30, 41, 59));
        btnRecargarListas.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnRecargarListas.setForeground(new java.awt.Color(255, 255, 255));
        btnRecargarListas.setText("Actualizar Listas");
        btnRecargarListas.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnRecargarListas.setBorderPainted(false);
        btnRecargarListas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRecargarListas.setFocusPainted(false);
        btnRecargarListas.setOpaque(true);
        btnRecargarListas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRecargarListasActionPerformed(evt);
            }
        });
        filaCliente.add(btnRecargarListas);

        panelSeleccion.add(filaCliente);

        filaProducto.setOpaque(false);
        filaProducto.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 2));
        lblVideojuego.setText("Videojuego:");
        filaProducto.add(lblVideojuego);

        cmbVideojuegos.setPreferredSize(new java.awt.Dimension(460, 28));
        filaProducto.add(cmbVideojuegos);

        lblCantidad.setText("Cantidad:");
        filaProducto.add(lblCantidad);

        spnCantidad.setModel(new javax.swing.SpinnerNumberModel(1, 1, 999, 1));
        spnCantidad.setPreferredSize(new java.awt.Dimension(70, 28));
        filaProducto.add(spnCantidad);

        btnAgregar.setBackground(new java.awt.Color(79, 70, 229));
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("+ Agregar al Carrito");
        btnAgregar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnAgregar.setBorderPainted(false);
        btnAgregar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAgregar.setFocusPainted(false);
        btnAgregar.setOpaque(true);
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        filaProducto.add(btnAgregar);

        btnQuitar.setBackground(new java.awt.Color(220, 38, 38));
        btnQuitar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnQuitar.setForeground(new java.awt.Color(255, 255, 255));
        btnQuitar.setText("Quitar Ítem");
        btnQuitar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnQuitar.setBorderPainted(false);
        btnQuitar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnQuitar.setFocusPainted(false);
        btnQuitar.setOpaque(true);
        btnQuitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarActionPerformed(evt);
            }
        });
        filaProducto.add(btnQuitar);

        panelSeleccion.add(filaProducto);

        panelNuevaVenta.add(panelSeleccion, java.awt.BorderLayout.PAGE_START);

        tablaCarrito.setFont(new java.awt.Font("Segoe UI", 0, 13));
        tablaCarrito.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Videojuego", "Plataforma", "Condición", "Cantidad", "P. Unit ($)", "Subtotal ($)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaCarrito.setGridColor(new java.awt.Color(226, 232, 240));
        tablaCarrito.setRowHeight(26);
        tablaCarrito.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollCarrito.setViewportView(tablaCarrito);

        panelNuevaVenta.add(scrollCarrito, java.awt.BorderLayout.CENTER);

        panelResumen.setBackground(new java.awt.Color(255, 255, 255));
        panelResumen.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelResumen.setPreferredSize(new java.awt.Dimension(290, 0));
        panelResumen.setLayout(new java.awt.BorderLayout(8, 12));
        lblResumen.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblResumen.setForeground(new java.awt.Color(30, 41, 59));
        lblResumen.setText("Resumen de Venta");
        panelResumen.add(lblResumen, java.awt.BorderLayout.PAGE_START);

        panelTotales.setOpaque(false);
        panelTotales.setLayout(new java.awt.GridLayout(4, 2, 8, 12));
        lblMetodoPago.setText("Método de pago:");
        panelTotales.add(lblMetodoPago);

        cmbMetodoPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Efectivo", "Tarjeta", "Transferencia" }));
        panelTotales.add(cmbMetodoPago);

        lblSubtotalTexto.setText("Subtotal:");
        panelTotales.add(lblSubtotalTexto);

        lblSubtotal.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblSubtotal.setText("$0.00");
        panelTotales.add(lblSubtotal);

        lblIvaTexto.setText("IVA (15%):");
        panelTotales.add(lblIvaTexto);

        lblIva.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblIva.setText("$0.00");
        panelTotales.add(lblIva);

        lblTotalTexto.setText("TOTAL A PAGAR:");
        panelTotales.add(lblTotalTexto);

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTotal.setForeground(new java.awt.Color(5, 150, 105));
        lblTotal.setText("$0.00");
        panelTotales.add(lblTotal);

        panelResumen.add(panelTotales, java.awt.BorderLayout.CENTER);

        panelBotonesVenta.setOpaque(false);
        panelBotonesVenta.setLayout(new java.awt.GridLayout(3, 1, 8, 8));
        btnConfirmar.setBackground(new java.awt.Color(5, 150, 105));
        btnConfirmar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnConfirmar.setForeground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setText("Confirmar Venta");
        btnConfirmar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnConfirmar.setBorderPainted(false);
        btnConfirmar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnConfirmar.setFocusPainted(false);
        btnConfirmar.setOpaque(true);
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        panelBotonesVenta.add(btnConfirmar);

        btnVaciarCarrito.setBackground(new java.awt.Color(217, 119, 6));
        btnVaciarCarrito.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnVaciarCarrito.setForeground(new java.awt.Color(255, 255, 255));
        btnVaciarCarrito.setText("Vaciar Carrito");
        btnVaciarCarrito.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnVaciarCarrito.setBorderPainted(false);
        btnVaciarCarrito.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnVaciarCarrito.setFocusPainted(false);
        btnVaciarCarrito.setOpaque(true);
        btnVaciarCarrito.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVaciarCarritoActionPerformed(evt);
            }
        });
        panelBotonesVenta.add(btnVaciarCarrito);

        btnCerrar.setBackground(new java.awt.Color(100, 116, 139));
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnCerrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrar.setText("Cerrar");
        btnCerrar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnCerrar.setBorderPainted(false);
        btnCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCerrar.setFocusPainted(false);
        btnCerrar.setOpaque(true);
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });
        panelBotonesVenta.add(btnCerrar);

        panelResumen.add(panelBotonesVenta, java.awt.BorderLayout.PAGE_END);

        panelNuevaVenta.add(panelResumen, java.awt.BorderLayout.LINE_END);

        pestanas.addTab("Nueva Venta", panelNuevaVenta);

        panelHistorial.setBackground(new java.awt.Color(248, 250, 252));
        panelHistorial.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 4, 4, 4));
        panelHistorial.setLayout(new java.awt.BorderLayout(10, 10));
        panelAccionesHistorial.setBackground(new java.awt.Color(255, 255, 255));
        panelAccionesHistorial.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelAccionesHistorial.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));
        btnVerComprobante.setBackground(new java.awt.Color(79, 70, 229));
        btnVerComprobante.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnVerComprobante.setForeground(new java.awt.Color(255, 255, 255));
        btnVerComprobante.setText("Ver Comprobante");
        btnVerComprobante.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnVerComprobante.setBorderPainted(false);
        btnVerComprobante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnVerComprobante.setFocusPainted(false);
        btnVerComprobante.setOpaque(true);
        btnVerComprobante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerComprobanteActionPerformed(evt);
            }
        });
        panelAccionesHistorial.add(btnVerComprobante);

        btnAnular.setBackground(new java.awt.Color(220, 38, 38));
        btnAnular.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnAnular.setForeground(new java.awt.Color(255, 255, 255));
        btnAnular.setText("Anular Venta Seleccionada");
        btnAnular.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnAnular.setBorderPainted(false);
        btnAnular.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAnular.setFocusPainted(false);
        btnAnular.setOpaque(true);
        btnAnular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnularActionPerformed(evt);
            }
        });
        panelAccionesHistorial.add(btnAnular);

        btnRefrescar.setBackground(new java.awt.Color(30, 41, 59));
        btnRefrescar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnRefrescar.setForeground(new java.awt.Color(255, 255, 255));
        btnRefrescar.setText("Refrescar Historial");
        btnRefrescar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnRefrescar.setBorderPainted(false);
        btnRefrescar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRefrescar.setFocusPainted(false);
        btnRefrescar.setOpaque(true);
        btnRefrescar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefrescarActionPerformed(evt);
            }
        });
        panelAccionesHistorial.add(btnRefrescar);

        panelHistorial.add(panelAccionesHistorial, java.awt.BorderLayout.PAGE_START);

        tablaHistorial.setFont(new java.awt.Font("Segoe UI", 0, 13));
        tablaHistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Factura N°", "Fecha", "Cliente", "Pago", "Subtotal ($)", "IVA ($)", "Total ($)", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaHistorial.setGridColor(new java.awt.Color(226, 232, 240));
        tablaHistorial.setRowHeight(26);
        tablaHistorial.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollHistorial.setViewportView(tablaHistorial);

        panelHistorial.add(scrollHistorial, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Historial y Anulación", panelHistorial);

        panelContenedor.add(pestanas, java.awt.BorderLayout.CENTER);

        panelRaiz.add(panelContenedor, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelRaiz, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRecargarListasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecargarListasActionPerformed
        recargarCombos();
    }//GEN-LAST:event_btnRecargarListasActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        agregarItemAlCarrito();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarActionPerformed
        quitarItemDelCarrito();
    }//GEN-LAST:event_btnQuitarActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        confirmarVenta();
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnVaciarCarritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVaciarCarritoActionPerformed
        vaciarCarrito();
    }//GEN-LAST:event_btnVaciarCarritoActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void btnVerComprobanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerComprobanteActionPerformed
        verComprobanteSeleccionado();
    }//GEN-LAST:event_btnVerComprobanteActionPerformed

    private void btnAnularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnularActionPerformed
        anularVentaSeleccionada();
    }//GEN-LAST:event_btnAnularActionPerformed

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        cargarHistorial();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void configurarRenderizadorHistorial() {
        tablaHistorial.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    String estado = table.getValueAt(row, 8).toString();
                    if (VentaDP.ESTADO_ANULADA.equals(estado)) {
                        c.setBackground(new Color(254, 226, 226));
                    } else {
                        c.setBackground(new Color(236, 253, 245));
                    }
                    c.setForeground(Color.BLACK);
                }
                return c;
            }
        });
    }

    private void recargarCombos() {
        cmbClientes.removeAllItems();
        for (ClienteDP c : tiendaDP.listarClientes()) {
            cmbClientes.addItem(c);
        }

        cmbVideojuegos.removeAllItems();
        for (VideojuegoDP v : tiendaDP.listarVideojuegosDisponibles()) {
            cmbVideojuegos.addItem(v);
        }

        lblNumeroFactura.setText(tiendaDP.generarSiguienteNumeroFactura());
    }

    private void agregarItemAlCarrito() {
        VideojuegoDP seleccionado = (VideojuegoDP) cmbVideojuegos.getSelectedItem();
        if (seleccionado == null) {
            EstilosUI.mostrarAdvertencia(this, "No hay videojuegos disponibles en stock.");
            return;
        }
        int cantidad = (Integer) spnCantidad.getValue();

        int cantidadAcumulada = cantidad;
        DetalleVentaDP existente = null;
        for (DetalleVentaDP d : carrito) {
            if (d.getVideojuego().getIdVideojuego() == seleccionado.getIdVideojuego()) {
                cantidadAcumulada += d.getCantidad();
                existente = d;
                break;
            }
        }

        if (!seleccionado.tieneStockDisponible(cantidadAcumulada)) {
            EstilosUI.mostrarAdvertencia(
                    this,
                    "Stock insuficiente para '" + seleccionado.getTitulo()
                            + "'. Unidades disponibles: " + seleccionado.getStock() + ".");
            return;
        }

        if (existente != null) {
            existente.setCantidad(cantidadAcumulada);
        } else {
            carrito.add(new DetalleVentaDP(0, 0, seleccionado, cantidad, seleccionado.getPrecioUnitario()));
        }
        actualizarTablaCarrito();
        actualizarTotalesCarrito();
    }

    private void quitarItemDelCarrito() {
        int fila = tablaCarrito.getSelectedRow();
        if (fila < 0) {
            EstilosUI.mostrarAdvertencia(this, "Seleccione un ítem del carrito para quitar.");
            return;
        }
        carrito.remove(fila);
        actualizarTablaCarrito();
        actualizarTotalesCarrito();
    }

    private void vaciarCarrito() {
        carrito.clear();
        actualizarTablaCarrito();
        actualizarTotalesCarrito();
    }

    private void actualizarTablaCarrito() {
        modeloCarrito.setRowCount(0);
        for (DetalleVentaDP d : carrito) {
            VideojuegoDP v = d.getVideojuego();
            modeloCarrito.addRow(new Object[]{
                    v.getCodigo(),
                    v.getTitulo(),
                    v.getPlataforma(),
                    v.getCondicion(),
                    d.getCantidad(),
                    d.getPrecioUnitario().toPlainString(),
                    d.getSubtotalLinea().toPlainString()
            });
        }
    }

    private void actualizarTotalesCarrito() {
        BigDecimal subtotal = VentaDP.sumarSubtotal(carrito);
        BigDecimal iva = VentaDP.calcularIva(subtotal);
        BigDecimal total = VentaDP.calcularTotal(subtotal);

        lblSubtotal.setText("$" + subtotal.toPlainString());
        lblIva.setText("$" + iva.toPlainString());
        lblTotal.setText("$" + total.toPlainString());
    }

    private void confirmarVenta() {
        ClienteDP cliente = (ClienteDP) cmbClientes.getSelectedItem();
        String metodoPago = (String) cmbMetodoPago.getSelectedItem();
        try {
            VentaDP venta = tiendaDP.registrarVenta(cliente, metodoPago, carrito);
            vaciarCarrito();
            recargarCombos();
            cargarHistorial();
            notificarCambio();
            EstilosUI.mostrarExito(
                    this,
                    "La venta " + venta.getNumeroFactura() + " se registró correctamente y el inventario fue actualizado.");
            mostrarDialogoComprobante(venta);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            EstilosUI.mostrarAdvertencia(this, ex.getMessage());
        } catch (Exception ex) {
            EstilosUI.mostrarError(this, "No se pudo confirmar la venta: " + ex.getMessage());
        }
    }

    private void cargarHistorial() {
        modeloHistorial.setRowCount(0);
        for (VentaDP v : tiendaDP.listarVentas()) {
            modeloHistorial.addRow(new Object[]{
                    v.getIdVenta(),
                    v.getNumeroFactura(),
                    v.getFechaVenta().format(VentaDP.FORMATO_FECHA),
                    v.getCliente().getNombreCompleto(),
                    v.getMetodoPago(),
                    v.getSubtotal().toPlainString(),
                    v.getIva().toPlainString(),
                    v.getTotal().toPlainString(),
                    v.getEstado()
            });
        }
    }

    private void verComprobanteSeleccionado() {
        int fila = tablaHistorial.getSelectedRow();
        if (fila < 0) {
            EstilosUI.mostrarAdvertencia(this, "Seleccione una venta del historial para ver su comprobante.");
            return;
        }
        int idVenta = Integer.parseInt(modeloHistorial.getValueAt(fila, 0).toString());
        VentaDP v = tiendaDP.buscarVentaPorId(idVenta);
        if (v != null) {
            mostrarDialogoComprobante(v);
        }
    }

    private void anularVentaSeleccionada() {
        int fila = tablaHistorial.getSelectedRow();
        if (fila < 0) {
            EstilosUI.mostrarAdvertencia(this, "Seleccione una venta del historial para anular.");
            return;
        }
        int idVenta = Integer.parseInt(modeloHistorial.getValueAt(fila, 0).toString());
        VentaDP v = tiendaDP.buscarVentaPorId(idVenta);
        if (v == null) {
            return;
        }
        if (VentaDP.ESTADO_ANULADA.equals(v.getEstado())) {
            EstilosUI.mostrarAdvertencia(this, "La venta " + v.getNumeroFactura() + " ya se encuentra anulada.");
            return;
        }
        if (!EstilosUI.confirmarAccion(
                this,
                "¿Está seguro de que desea anular la venta " + v.getNumeroFactura()
                        + "? Esta acción restituirá las unidades al stock.")) {
            return;
        }
        try {
            tiendaDP.anularVenta(idVenta);
            recargarCombos();
            cargarHistorial();
            notificarCambio();
            EstilosUI.mostrarExito(this, "La venta " + v.getNumeroFactura() + " fue anulada y el stock fue repuesto.");
        } catch (Exception ex) {
            EstilosUI.mostrarError(this, ex.getMessage());
        }
    }

    private void mostrarDialogoComprobante(VentaDP venta) {
        JTextArea area = new JTextArea(venta.generarComprobanteTexto());
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        area.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(520, 360));
        JOptionPane.showMessageDialog(this, scroll, "Comprobante " + venta.getNumeroFactura(), JOptionPane.PLAIN_MESSAGE);
    }

    private void notificarCambio() {
        if (onDataChanged != null) {
            onDataChanged.run();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnAnular;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JButton btnRecargarListas;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JButton btnVaciarCarrito;
    private javax.swing.JButton btnVerComprobante;
    private javax.swing.JComboBox<ClienteDP> cmbClientes;
    private javax.swing.JComboBox<String> cmbMetodoPago;
    private javax.swing.JComboBox<VideojuegoDP> cmbVideojuegos;
    private javax.swing.JPanel filaCliente;
    private javax.swing.JPanel filaProducto;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblFacturaSiguiente;
    private javax.swing.JLabel lblIva;
    private javax.swing.JLabel lblIvaTexto;
    private javax.swing.JLabel lblMetodoPago;
    private javax.swing.JLabel lblNumeroFactura;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblSubtituloVentana;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JLabel lblSubtotalTexto;
    private javax.swing.JLabel lblTituloVentana;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalTexto;
    private javax.swing.JLabel lblVideojuego;
    private javax.swing.JPanel panelAccionesHistorial;
    private javax.swing.JPanel panelBotonesVenta;
    private javax.swing.JPanel panelContenedor;
    private javax.swing.JPanel panelEncabezado;
    private javax.swing.JPanel panelHistorial;
    private javax.swing.JPanel panelNuevaVenta;
    private javax.swing.JPanel panelRaiz;
    private javax.swing.JPanel panelResumen;
    private javax.swing.JPanel panelSeleccion;
    private javax.swing.JPanel panelTotales;
    private javax.swing.JTabbedPane pestanas;
    private javax.swing.JScrollPane scrollCarrito;
    private javax.swing.JScrollPane scrollHistorial;
    private javax.swing.JSpinner spnCantidad;
    private javax.swing.JTable tablaCarrito;
    private javax.swing.JTable tablaHistorial;
    // End of variables declaration//GEN-END:variables
}
