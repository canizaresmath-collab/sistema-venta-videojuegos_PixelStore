package com.pixelstore.dp;

import java.util.regex.Pattern;

/**
 * Cliente de la tienda.
 */
public class ClienteDP {

    private static final Pattern PATRON_CORREO =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PATRON_CEDULA =
            Pattern.compile("^[0-9]{10,13}$");

    private int idCliente;
    private String cedula;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;
    private String direccion;

    /**
     * Crea el cliente. Cada set revisa que el dato sea valido.
     */
    public ClienteDP(
            int idCliente,
            String cedula,
            String nombres,
            String apellidos,
            String telefono,
            String correo,
            String direccion) {
        this.idCliente = idCliente;
        setCedula(cedula);
        setNombres(nombres);
        setApellidos(apellidos);
        setTelefono(telefono);
        setCorreo(correo);
        setDireccion(direccion);
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        if (cedula == null || !PATRON_CEDULA.matcher(cedula.trim()).matches()) {
            throw new IllegalArgumentException("La cédula/RUC debe contener entre 10 y 13 dígitos numéricos.");
        }
        this.cedula = cedula.trim();
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        if (nombres == null || nombres.isBlank()) {
            throw new IllegalArgumentException("Los nombres del cliente son obligatorios.");
        }
        this.nombres = nombres.trim();
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        if (apellidos == null || apellidos.isBlank()) {
            throw new IllegalArgumentException("Los apellidos del cliente son obligatorios.");
        }
        this.apellidos = apellidos.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El teléfono es obligatorio.");
        }
        this.telefono = telefono.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || !PATRON_CORREO.matcher(correo.trim()).matches()) {
            throw new IllegalArgumentException("El formato del correo electrónico no es válido.");
        }
        this.correo = correo.trim().toLowerCase();
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException("La dirección es obligatoria.");
        }
        this.direccion = direccion.trim();
    }

    /**
     * Nombres y apellidos juntos.
     */
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    @Override
    public String toString() {
        return cedula + " - " + getNombreCompleto();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClienteDP other)) {
            return false;
        }
        return idCliente == other.idCliente;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idCliente);
    }
}
