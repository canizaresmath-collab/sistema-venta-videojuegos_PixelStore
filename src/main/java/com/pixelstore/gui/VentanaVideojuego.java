package com.pixelstore.gui;

import com.pixelstore.dp.VideojuegoDP;
import com.pixelstore.dp.TiendaDP;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Component;
import java.math.BigDecimal;
import java.util.List;

/**
 * Ventana (JFrame Form) para la gestión del catálogo e inventario de videojuegos físicos.
 * El diseño se edita desde la pestaña "Design" de NetBeans.
 */
public class VentanaVideojuego extends javax.swing.JFrame {

    private final TiendaDP tiendaDP;
    private final Runnable onDataChanged;
    private DefaultTableModel modeloTabla;
    private Integer idSeleccionado = null;

    /**
     * Crea la ventana de inventario.
     */
    public VentanaVideojuego(TiendaDP tiendaDP, Runnable onDataChanged) {
        this.tiendaDP = tiendaDP;
        this.onDataChanged = onDataChanged;
        initComponents();

        modeloTabla = (DefaultTableModel) tablaVideojuegos.getModel();
        EstilosUI.configurarTabla(tablaVideojuegos);
        configurarRenderizadorStock();
        tablaVideojuegos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarSeleccionEnFormulario();
            }
        });
        cargarTabla();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelRaiz = new javax.swing.JPanel();
        panelEncabezado = new javax.swing.JPanel();
        lblTituloVentana = new javax.swing.JLabel();
        lblSubtituloVentana = new javax.swing.JLabel();
        panelCentro = new javax.swing.JPanel();
        panelTabla = new javax.swing.JPanel();
        panelBusqueda = new javax.swing.JPanel();
        filaBusqueda1 = new javax.swing.JPanel();
        lblBuscar = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        lblFiltroPlataforma = new javax.swing.JLabel();
        cmbFiltroPlataforma = new javax.swing.JComboBox<>();
        filaBusqueda2 = new javax.swing.JPanel();
        chkSoloDisponibles = new javax.swing.JCheckBox();
        btnBuscar = new javax.swing.JButton();
        btnMostrarTodos = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tablaVideojuegos = new javax.swing.JTable();
        panelFormulario = new javax.swing.JPanel();
        lblFicha = new javax.swing.JLabel();
        panelCampos = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblTitulo = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        lblPlataforma = new javax.swing.JLabel();
        cmbPlataforma = new javax.swing.JComboBox<>();
        lblGenero = new javax.swing.JLabel();
        txtGenero = new javax.swing.JTextField();
        lblEsrb = new javax.swing.JLabel();
        cmbEsrb = new javax.swing.JComboBox<>();
        lblCondicion = new javax.swing.JLabel();
        cmbCondicion = new javax.swing.JComboBox<>();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblStock = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        chkActivo = new javax.swing.JCheckBox();
        panelBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnReponer = new javax.swing.JButton();
        btnEstado = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Inventario de Videojuegos Físicos - PixelStore");

        panelRaiz.setBackground(new java.awt.Color(248, 250, 252));
        panelRaiz.setPreferredSize(new java.awt.Dimension(1080, 650));
        panelRaiz.setLayout(new java.awt.BorderLayout(12, 12));
        panelEncabezado.setBackground(new java.awt.Color(30, 41, 59));
        panelEncabezado.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 20, 14, 20));
        panelEncabezado.setLayout(new java.awt.BorderLayout(0, 4));
        lblTituloVentana.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblTituloVentana.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloVentana.setText("Gestión de Inventario de Videojuegos Físicos");
        panelEncabezado.add(lblTituloVentana, java.awt.BorderLayout.PAGE_START);

        lblSubtituloVentana.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblSubtituloVentana.setForeground(new java.awt.Color(203, 213, 225));
        lblSubtituloVentana.setText("Registre títulos, actualice precios o stock y controle existencias por plataforma");
        panelEncabezado.add(lblSubtituloVentana, java.awt.BorderLayout.PAGE_END);

        panelRaiz.add(panelEncabezado, java.awt.BorderLayout.PAGE_START);

        panelCentro.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 12, 12));
        panelCentro.setOpaque(false);
        panelCentro.setLayout(new java.awt.BorderLayout(12, 12));
        panelTabla.setOpaque(false);
        panelTabla.setLayout(new java.awt.BorderLayout(8, 8));
        panelBusqueda.setBackground(new java.awt.Color(255, 255, 255));
        panelBusqueda.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelBusqueda.setLayout(new java.awt.GridLayout(2, 1, 4, 4));
        filaBusqueda1.setOpaque(false);
        filaBusqueda1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 2));
        lblBuscar.setText("Buscar (código/título):");
        filaBusqueda1.add(lblBuscar);

        txtBuscar.setColumns(18);
        filaBusqueda1.add(txtBuscar);

        lblFiltroPlataforma.setText("Plataforma:");
        filaBusqueda1.add(lblFiltroPlataforma);

        cmbFiltroPlataforma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todas", "PS5", "PS4", "Nintendo Switch", "Xbox Series X", "Xbox One", "PC Físico" }));
        cmbFiltroPlataforma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFiltroPlataformaActionPerformed(evt);
            }
        });
        filaBusqueda1.add(cmbFiltroPlataforma);

        panelBusqueda.add(filaBusqueda1);

        filaBusqueda2.setOpaque(false);
        filaBusqueda2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 2));
        chkSoloDisponibles.setText("Solo disponibles");
        chkSoloDisponibles.setOpaque(false);
        chkSoloDisponibles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkSoloDisponiblesActionPerformed(evt);
            }
        });
        filaBusqueda2.add(chkSoloDisponibles);

        btnBuscar.setBackground(new java.awt.Color(79, 70, 229));
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("Buscar");
        btnBuscar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnBuscar.setBorderPainted(false);
        btnBuscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setOpaque(true);
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        filaBusqueda2.add(btnBuscar);

        btnMostrarTodos.setBackground(new java.awt.Color(30, 41, 59));
        btnMostrarTodos.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnMostrarTodos.setForeground(new java.awt.Color(255, 255, 255));
        btnMostrarTodos.setText("Ver Todos");
        btnMostrarTodos.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnMostrarTodos.setBorderPainted(false);
        btnMostrarTodos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMostrarTodos.setFocusPainted(false);
        btnMostrarTodos.setOpaque(true);
        btnMostrarTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarTodosActionPerformed(evt);
            }
        });
        filaBusqueda2.add(btnMostrarTodos);

        panelBusqueda.add(filaBusqueda2);

        panelTabla.add(panelBusqueda, java.awt.BorderLayout.PAGE_START);

        tablaVideojuegos.setFont(new java.awt.Font("Segoe UI", 0, 13));
        tablaVideojuegos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Código", "Título", "Plataforma", "Género", "ESRB", "Condición", "Precio ($)", "Stock", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaVideojuegos.setGridColor(new java.awt.Color(226, 232, 240));
        tablaVideojuegos.setRowHeight(26);
        tablaVideojuegos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollTabla.setViewportView(tablaVideojuegos);

        panelTabla.add(scrollTabla, java.awt.BorderLayout.CENTER);

        panelCentro.add(panelTabla, java.awt.BorderLayout.CENTER);

        panelFormulario.setBackground(new java.awt.Color(255, 255, 255));
        panelFormulario.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelFormulario.setPreferredSize(new java.awt.Dimension(360, 0));
        panelFormulario.setLayout(new java.awt.BorderLayout(8, 10));
        lblFicha.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblFicha.setForeground(new java.awt.Color(30, 41, 59));
        lblFicha.setText("Ficha del Videojuego");
        panelFormulario.add(lblFicha, java.awt.BorderLayout.PAGE_START);

        panelCampos.setOpaque(false);
        panelCampos.setLayout(new java.awt.GridLayout(9, 2, 8, 8));
        lblCodigo.setText("Código:");
        panelCampos.add(lblCodigo);

        panelCampos.add(txtCodigo);

        lblTitulo.setText("Título:");
        panelCampos.add(lblTitulo);

        panelCampos.add(txtTitulo);

        lblPlataforma.setText("Plataforma:");
        panelCampos.add(lblPlataforma);

        cmbPlataforma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PS5", "PS4", "Nintendo Switch", "Xbox Series X", "Xbox One", "PC Físico" }));
        panelCampos.add(cmbPlataforma);

        lblGenero.setText("Género:");
        panelCampos.add(lblGenero);

        panelCampos.add(txtGenero);

        lblEsrb.setText("Clasificación ESRB:");
        panelCampos.add(lblEsrb);

        cmbEsrb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "E", "E10+", "T", "M", "AO" }));
        panelCampos.add(cmbEsrb);

        lblCondicion.setText("Condición:");
        panelCampos.add(lblCondicion);

        cmbCondicion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nuevo", "Seminuevo" }));
        panelCampos.add(cmbCondicion);

        lblPrecio.setText("Precio ($):");
        panelCampos.add(lblPrecio);

        panelCampos.add(txtPrecio);

        lblStock.setText("Stock:");
        panelCampos.add(lblStock);

        panelCampos.add(txtStock);

        lblEstado.setText("Estado:");
        panelCampos.add(lblEstado);

        chkActivo.setSelected(true);
        chkActivo.setText("Videojuego activo");
        chkActivo.setOpaque(false);
        panelCampos.add(chkActivo);

        panelFormulario.add(panelCampos, java.awt.BorderLayout.CENTER);

        panelBotones.setOpaque(false);
        panelBotones.setLayout(new java.awt.GridLayout(3, 2, 8, 8));
        btnGuardar.setBackground(new java.awt.Color(5, 150, 105));
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar Nuevo");
        btnGuardar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnGuardar.setBorderPainted(false);
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.setFocusPainted(false);
        btnGuardar.setOpaque(true);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        panelBotones.add(btnGuardar);

        btnActualizar.setBackground(new java.awt.Color(79, 70, 229));
        btnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("Actualizar");
        btnActualizar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnActualizar.setBorderPainted(false);
        btnActualizar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnActualizar.setFocusPainted(false);
        btnActualizar.setOpaque(true);
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        panelBotones.add(btnActualizar);

        btnReponer.setBackground(new java.awt.Color(217, 119, 6));
        btnReponer.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnReponer.setForeground(new java.awt.Color(255, 255, 255));
        btnReponer.setText("+ Reponer Stock");
        btnReponer.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnReponer.setBorderPainted(false);
        btnReponer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnReponer.setFocusPainted(false);
        btnReponer.setOpaque(true);
        btnReponer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReponerActionPerformed(evt);
            }
        });
        panelBotones.add(btnReponer);

        btnEstado.setBackground(new java.awt.Color(220, 38, 38));
        btnEstado.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnEstado.setForeground(new java.awt.Color(255, 255, 255));
        btnEstado.setText("Activar/Desactivar");
        btnEstado.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnEstado.setBorderPainted(false);
        btnEstado.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEstado.setFocusPainted(false);
        btnEstado.setOpaque(true);
        btnEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEstadoActionPerformed(evt);
            }
        });
        panelBotones.add(btnEstado);

        btnLimpiar.setBackground(new java.awt.Color(30, 41, 59));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnLimpiar.setBorderPainted(false);
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setOpaque(true);
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        panelBotones.add(btnLimpiar);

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
        panelBotones.add(btnCerrar);

        panelFormulario.add(panelBotones, java.awt.BorderLayout.PAGE_END);

        panelCentro.add(panelFormulario, java.awt.BorderLayout.LINE_END);

        panelRaiz.add(panelCentro, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelRaiz, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbFiltroPlataformaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroPlataformaActionPerformed
        cargarTabla();
    }//GEN-LAST:event_cmbFiltroPlataformaActionPerformed

    private void chkSoloDisponiblesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkSoloDisponiblesActionPerformed
        cargarTabla();
    }//GEN-LAST:event_chkSoloDisponiblesActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        cargarTabla();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnMostrarTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarTodosActionPerformed
        txtBuscar.setText("");
        cmbFiltroPlataforma.setSelectedIndex(0);
        chkSoloDisponibles.setSelected(false);
        cargarTabla();
    }//GEN-LAST:event_btnMostrarTodosActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        guardarNuevo();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        actualizarSeleccionado();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnReponerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReponerActionPerformed
        reponerStock();
    }//GEN-LAST:event_btnReponerActionPerformed

    private void btnEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoActionPerformed
        alternarEstado();
    }//GEN-LAST:event_btnEstadoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void configurarRenderizadorStock() {
        tablaVideojuegos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    int stock = Integer.parseInt(table.getValueAt(row, 8).toString());
                    String estado = table.getValueAt(row, 9).toString();
                    if ("Inactivo".equals(estado)) {
                        c.setBackground(new Color(226, 232, 240));
                        c.setForeground(new Color(100, 116, 139));
                    } else if (stock == 0) {
                        c.setBackground(new Color(254, 226, 226));
                        c.setForeground(Color.BLACK);
                    } else if (stock <= VideojuegoDP.UMBRAL_STOCK_BAJO) {
                        c.setBackground(new Color(254, 243, 199));
                        c.setForeground(Color.BLACK);
                    } else {
                        c.setBackground(Color.WHITE);
                        c.setForeground(Color.BLACK);
                    }
                }
                return c;
            }
        });
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<VideojuegoDP> lista = tiendaDP.buscarVideojuegos(
                txtBuscar.getText(),
                (String) cmbFiltroPlataforma.getSelectedItem(),
                chkSoloDisponibles.isSelected());
        for (VideojuegoDP v : lista) {
            modeloTabla.addRow(new Object[]{
                    v.getIdVideojuego(),
                    v.getCodigo(),
                    v.getTitulo(),
                    v.getPlataforma(),
                    v.getGenero(),
                    v.getClasificacionEsrb(),
                    v.getCondicion(),
                    v.getPrecioUnitario().toPlainString(),
                    v.getStock(),
                    v.isActivo() ? "Activo" : "Inactivo"
            });
        }
    }

    private void cargarSeleccionEnFormulario() {
        int fila = tablaVideojuegos.getSelectedRow();
        if (fila < 0) {
            return;
        }
        idSeleccionado = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
        VideojuegoDP v = tiendaDP.buscarVideojuegoPorId(idSeleccionado);
        if (v == null) {
            return;
        }
        txtCodigo.setText(v.getCodigo());
        txtTitulo.setText(v.getTitulo());
        cmbPlataforma.setSelectedItem(v.getPlataforma());
        txtGenero.setText(v.getGenero());
        cmbEsrb.setSelectedItem(v.getClasificacionEsrb());
        cmbCondicion.setSelectedItem(v.getCondicion());
        txtPrecio.setText(v.getPrecioUnitario().toPlainString());
        txtStock.setText(String.valueOf(v.getStock()));
        chkActivo.setSelected(v.isActivo());
    }

    private void guardarNuevo() {
        try {
            BigDecimal precio = parsearPrecio(txtPrecio.getText());
            int stock = parsearEntero(txtStock.getText(), "stock");
            VideojuegoDP nuevo = tiendaDP.registrarVideojuego(
                    txtCodigo.getText(),
                    txtTitulo.getText(),
                    (String) cmbPlataforma.getSelectedItem(),
                    txtGenero.getText(),
                    (String) cmbEsrb.getSelectedItem(),
                    (String) cmbCondicion.getSelectedItem(),
                    precio,
                    stock);
            cargarTabla();
            limpiarFormulario();
            notificarCambio();
            EstilosUI.mostrarExito(this, "El videojuego '" + nuevo.getTitulo() + "' se registró correctamente.");
        } catch (IllegalArgumentException ex) {
            EstilosUI.mostrarAdvertencia(this, ex.getMessage());
        } catch (Exception ex) {
            EstilosUI.mostrarError(this, "No se pudo guardar el videojuego: " + ex.getMessage());
        }
    }

    private void actualizarSeleccionado() {
        if (idSeleccionado == null) {
            EstilosUI.mostrarAdvertencia(this, "Seleccione un videojuego de la tabla para actualizar.");
            return;
        }
        try {
            BigDecimal precio = parsearPrecio(txtPrecio.getText());
            int stock = parsearEntero(txtStock.getText(), "stock");
            tiendaDP.actualizarVideojuego(
                    idSeleccionado,
                    txtCodigo.getText(),
                    txtTitulo.getText(),
                    (String) cmbPlataforma.getSelectedItem(),
                    txtGenero.getText(),
                    (String) cmbEsrb.getSelectedItem(),
                    (String) cmbCondicion.getSelectedItem(),
                    precio,
                    stock,
                    chkActivo.isSelected());
            cargarTabla();
            notificarCambio();
            EstilosUI.mostrarExito(this, "El videojuego fue actualizado correctamente.");
        } catch (IllegalArgumentException ex) {
            EstilosUI.mostrarAdvertencia(this, ex.getMessage());
        } catch (Exception ex) {
            EstilosUI.mostrarError(this, "No se pudo actualizar el videojuego: " + ex.getMessage());
        }
    }

    private void reponerStock() {
        if (idSeleccionado == null) {
            EstilosUI.mostrarAdvertencia(this, "Seleccione un videojuego de la tabla para reponer stock.");
            return;
        }
        String entrada = JOptionPane.showInputDialog(this, "Ingrese la cantidad de unidades a sumar al stock:", "1");
        if (entrada == null) {
            return;
        }
        try {
            int cantidad = parsearEntero(entrada, "cantidad");
            tiendaDP.reponerStockVideojuego(idSeleccionado, cantidad);
            cargarTabla();
            cargarSeleccionEnFormulario();
            notificarCambio();
            EstilosUI.mostrarExito(this, "Se agregaron " + cantidad + " unidades al inventario.");
        } catch (Exception ex) {
            EstilosUI.mostrarAdvertencia(this, ex.getMessage());
        }
    }

    private void alternarEstado() {
        if (idSeleccionado == null) {
            EstilosUI.mostrarAdvertencia(this, "Seleccione un videojuego de la tabla.");
            return;
        }
        VideojuegoDP v = tiendaDP.buscarVideojuegoPorId(idSeleccionado);
        if (v == null) {
            return;
        }
        boolean nuevoEstado = !v.isActivo();
        String accion = nuevoEstado ? "activar" : "desactivar";
        if (!EstilosUI.confirmarAccion(this, "¿Está seguro de que desea " + accion + " el videojuego '" + v.getTitulo() + "'?")) {
            return;
        }
        try {
            tiendaDP.cambiarEstadoVideojuego(idSeleccionado, nuevoEstado);
            cargarTabla();
            cargarSeleccionEnFormulario();
            notificarCambio();
            EstilosUI.mostrarExito(this, "Estado del videojuego actualizado correctamente.");
        } catch (Exception ex) {
            EstilosUI.mostrarError(this, ex.getMessage());
        }
    }

    private void limpiarFormulario() {
        idSeleccionado = null;
        tablaVideojuegos.clearSelection();
        txtCodigo.setText("");
        txtTitulo.setText("");
        cmbPlataforma.setSelectedIndex(0);
        txtGenero.setText("");
        cmbEsrb.setSelectedIndex(0);
        cmbCondicion.setSelectedIndex(0);
        txtPrecio.setText("");
        txtStock.setText("");
        chkActivo.setSelected(true);
    }

    private BigDecimal parsearPrecio(String texto) {
        try {
            return new BigDecimal(texto.trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Ingrese un precio numérico válido (ejemplo: 59.99).");
        }
    }

    private int parsearEntero(String texto, String campo) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Ingrese un valor entero válido para " + campo + ".");
        }
    }

    private void notificarCambio() {
        if (onDataChanged != null) {
            onDataChanged.run();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnEstado;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnMostrarTodos;
    private javax.swing.JButton btnReponer;
    private javax.swing.JCheckBox chkActivo;
    private javax.swing.JCheckBox chkSoloDisponibles;
    private javax.swing.JComboBox<String> cmbCondicion;
    private javax.swing.JComboBox<String> cmbEsrb;
    private javax.swing.JComboBox<String> cmbFiltroPlataforma;
    private javax.swing.JComboBox<String> cmbPlataforma;
    private javax.swing.JPanel filaBusqueda1;
    private javax.swing.JPanel filaBusqueda2;
    private javax.swing.JLabel lblBuscar;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblCondicion;
    private javax.swing.JLabel lblEsrb;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFicha;
    private javax.swing.JLabel lblFiltroPlataforma;
    private javax.swing.JLabel lblGenero;
    private javax.swing.JLabel lblPlataforma;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblStock;
    private javax.swing.JLabel lblSubtituloVentana;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloVentana;
    private javax.swing.JPanel panelBotones;
    private javax.swing.JPanel panelBusqueda;
    private javax.swing.JPanel panelCampos;
    private javax.swing.JPanel panelCentro;
    private javax.swing.JPanel panelEncabezado;
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JPanel panelRaiz;
    private javax.swing.JPanel panelTabla;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tablaVideojuegos;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtGenero;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtStock;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
