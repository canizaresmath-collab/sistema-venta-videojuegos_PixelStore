package com.pixelstore.gui;

import com.pixelstore.dp.ClienteDP;
import com.pixelstore.dp.TiendaDP;

import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * Ventana (JFrame Form) para el registro, búsqueda y actualización de clientes.
 * El diseño se edita desde la pestaña "Design" de NetBeans.
 */
public class VentanaCliente extends javax.swing.JFrame {

    private final TiendaDP tiendaDP;
    private final Runnable onDataChanged;
    private DefaultTableModel modeloTabla;
    private Integer idSeleccionado = null;

    /**
     * Crea la ventana de clientes.
     */
    public VentanaCliente(TiendaDP tiendaDP, Runnable onDataChanged) {
        this.tiendaDP = tiendaDP;
        this.onDataChanged = onDataChanged;
        initComponents();

        modeloTabla = (DefaultTableModel) tablaClientes.getModel();
        EstilosUI.configurarTabla(tablaClientes);
        tablaClientes.getSelectionModel().addListSelectionListener(e -> {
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
        lblBuscar = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnTodos = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tablaClientes = new javax.swing.JTable();
        panelFormulario = new javax.swing.JPanel();
        lblFicha = new javax.swing.JLabel();
        panelCamposContenedor = new javax.swing.JPanel();
        panelCampos = new javax.swing.JPanel();
        lblCedula = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        lblApellidos = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        panelBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Clientes - PixelStore");

        panelRaiz.setBackground(new java.awt.Color(248, 250, 252));
        panelRaiz.setPreferredSize(new java.awt.Dimension(980, 580));
        panelRaiz.setLayout(new java.awt.BorderLayout(12, 12));
        panelEncabezado.setBackground(new java.awt.Color(30, 41, 59));
        panelEncabezado.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 20, 14, 20));
        panelEncabezado.setLayout(new java.awt.BorderLayout(0, 4));
        lblTituloVentana.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblTituloVentana.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloVentana.setText("Gestión de Clientes");
        panelEncabezado.add(lblTituloVentana, java.awt.BorderLayout.PAGE_START);

        lblSubtituloVentana.setFont(new java.awt.Font("Segoe UI", 0, 13));
        lblSubtituloVentana.setForeground(new java.awt.Color(203, 213, 225));
        lblSubtituloVentana.setText("Registre nuevos compradores y mantenga actualizada su información de contacto");
        panelEncabezado.add(lblSubtituloVentana, java.awt.BorderLayout.PAGE_END);

        panelRaiz.add(panelEncabezado, java.awt.BorderLayout.PAGE_START);

        panelCentro.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 12, 12));
        panelCentro.setOpaque(false);
        panelCentro.setLayout(new java.awt.BorderLayout(12, 12));
        panelTabla.setOpaque(false);
        panelTabla.setLayout(new java.awt.BorderLayout(8, 8));
        panelBusqueda.setBackground(new java.awt.Color(255, 255, 255));
        panelBusqueda.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelBusqueda.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));
        lblBuscar.setText("Buscar (cédula/nombre/correo):");
        panelBusqueda.add(lblBuscar);

        txtBuscar.setColumns(14);
        panelBusqueda.add(txtBuscar);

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
        panelBusqueda.add(btnBuscar);

        btnTodos.setBackground(new java.awt.Color(30, 41, 59));
        btnTodos.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnTodos.setForeground(new java.awt.Color(255, 255, 255));
        btnTodos.setText("Ver Todos");
        btnTodos.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnTodos.setBorderPainted(false);
        btnTodos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnTodos.setFocusPainted(false);
        btnTodos.setOpaque(true);
        btnTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodosActionPerformed(evt);
            }
        });
        panelBusqueda.add(btnTodos);

        panelTabla.add(panelBusqueda, java.awt.BorderLayout.PAGE_START);

        tablaClientes.setFont(new java.awt.Font("Segoe UI", 0, 13));
        tablaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Cédula/RUC", "Nombres", "Apellidos", "Teléfono", "Correo", "Dirección"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaClientes.setGridColor(new java.awt.Color(226, 232, 240));
        tablaClientes.setRowHeight(26);
        tablaClientes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollTabla.setViewportView(tablaClientes);

        panelTabla.add(scrollTabla, java.awt.BorderLayout.CENTER);

        panelCentro.add(panelTabla, java.awt.BorderLayout.CENTER);

        panelFormulario.setBackground(new java.awt.Color(255, 255, 255));
        panelFormulario.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(203, 213, 225), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        panelFormulario.setPreferredSize(new java.awt.Dimension(330, 0));
        panelFormulario.setLayout(new java.awt.BorderLayout(8, 10));
        lblFicha.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblFicha.setForeground(new java.awt.Color(30, 41, 59));
        lblFicha.setText("Ficha del Cliente");
        panelFormulario.add(lblFicha, java.awt.BorderLayout.PAGE_START);

        panelCamposContenedor.setOpaque(false);
        panelCamposContenedor.setLayout(new java.awt.BorderLayout());
        panelCampos.setOpaque(false);
        panelCampos.setLayout(new java.awt.GridLayout(6, 2, 8, 10));
        lblCedula.setText("Cédula / RUC:");
        panelCampos.add(lblCedula);

        panelCampos.add(txtCedula);

        lblNombres.setText("Nombres:");
        panelCampos.add(lblNombres);

        panelCampos.add(txtNombres);

        lblApellidos.setText("Apellidos:");
        panelCampos.add(lblApellidos);

        panelCampos.add(txtApellidos);

        lblTelefono.setText("Teléfono:");
        panelCampos.add(lblTelefono);

        panelCampos.add(txtTelefono);

        lblCorreo.setText("Correo:");
        panelCampos.add(lblCorreo);

        panelCampos.add(txtCorreo);

        lblDireccion.setText("Dirección:");
        panelCampos.add(lblDireccion);

        panelCampos.add(txtDireccion);

        panelCamposContenedor.add(panelCampos, java.awt.BorderLayout.PAGE_START);

        panelFormulario.add(panelCamposContenedor, java.awt.BorderLayout.CENTER);

        panelBotones.setOpaque(false);
        panelBotones.setLayout(new java.awt.GridLayout(2, 2, 8, 8));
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

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        cargarTabla();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosActionPerformed
        txtBuscar.setText("");
        cargarTabla();
    }//GEN-LAST:event_btnTodosActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        guardarNuevo();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        actualizarSeleccionado();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<ClienteDP> lista = tiendaDP.buscarClientes(txtBuscar.getText());
        for (ClienteDP c : lista) {
            modeloTabla.addRow(new Object[]{
                    c.getIdCliente(),
                    c.getCedula(),
                    c.getNombres(),
                    c.getApellidos(),
                    c.getTelefono(),
                    c.getCorreo(),
                    c.getDireccion()
            });
        }
    }

    private void cargarSeleccionEnFormulario() {
        int fila = tablaClientes.getSelectedRow();
        if (fila < 0) {
            return;
        }
        idSeleccionado = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
        ClienteDP c = tiendaDP.buscarClientePorId(idSeleccionado);
        if (c == null) {
            return;
        }
        txtCedula.setText(c.getCedula());
        txtNombres.setText(c.getNombres());
        txtApellidos.setText(c.getApellidos());
        txtTelefono.setText(c.getTelefono());
        txtCorreo.setText(c.getCorreo());
        txtDireccion.setText(c.getDireccion());
    }

    private void guardarNuevo() {
        try {
            ClienteDP nuevo = tiendaDP.registrarCliente(
                    txtCedula.getText(),
                    txtNombres.getText(),
                    txtApellidos.getText(),
                    txtTelefono.getText(),
                    txtCorreo.getText(),
                    txtDireccion.getText());
            cargarTabla();
            limpiarFormulario();
            notificarCambio();
            EstilosUI.mostrarExito(this, "Cliente '" + nuevo.getNombreCompleto() + "' registrado correctamente.");
        } catch (IllegalArgumentException ex) {
            EstilosUI.mostrarAdvertencia(this, ex.getMessage());
        } catch (Exception ex) {
            EstilosUI.mostrarError(this, "No se pudo guardar el cliente: " + ex.getMessage());
        }
    }

    private void actualizarSeleccionado() {
        if (idSeleccionado == null) {
            EstilosUI.mostrarAdvertencia(this, "Seleccione un cliente de la tabla para actualizar.");
            return;
        }
        try {
            tiendaDP.actualizarCliente(
                    idSeleccionado,
                    txtCedula.getText(),
                    txtNombres.getText(),
                    txtApellidos.getText(),
                    txtTelefono.getText(),
                    txtCorreo.getText(),
                    txtDireccion.getText());
            cargarTabla();
            notificarCambio();
            EstilosUI.mostrarExito(this, "Datos del cliente actualizados correctamente.");
        } catch (IllegalArgumentException ex) {
            EstilosUI.mostrarAdvertencia(this, ex.getMessage());
        } catch (Exception ex) {
            EstilosUI.mostrarError(this, "No se pudo actualizar el cliente: " + ex.getMessage());
        }
    }

    private void limpiarFormulario() {
        idSeleccionado = null;
        tablaClientes.clearSelection();
        txtCedula.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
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
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnTodos;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblBuscar;
    private javax.swing.JLabel lblCedula;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblFicha;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblSubtituloVentana;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTituloVentana;
    private javax.swing.JPanel panelBotones;
    private javax.swing.JPanel panelBusqueda;
    private javax.swing.JPanel panelCampos;
    private javax.swing.JPanel panelCamposContenedor;
    private javax.swing.JPanel panelCentro;
    private javax.swing.JPanel panelEncabezado;
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JPanel panelRaiz;
    private javax.swing.JPanel panelTabla;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tablaClientes;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
