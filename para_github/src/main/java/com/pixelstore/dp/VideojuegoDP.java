package com.pixelstore.dp;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Videojuego fisico que se vende en la tienda.
 */
public class VideojuegoDP {

    public static final int UMBRAL_STOCK_BAJO = 3;
    public static final String CONDICION_NUEVO = "Nuevo";
    public static final String CONDICION_SEMINUEVO = "Seminuevo";

    private int idVideojuego;
    private String codigo;
    private String titulo;
    private String plataforma;
    private String genero;
    private String clasificacionEsrb;
    private String condicion;
    private BigDecimal precioUnitario;
    private int stock;
    private boolean activo;

    /**
     * Crea el videojuego. Cada set revisa que el dato sea valido.
     */
    public VideojuegoDP(
            int idVideojuego,
            String codigo,
            String titulo,
            String plataforma,
            String genero,
            String clasificacionEsrb,
            String condicion,
            BigDecimal precioUnitario,
            int stock,
            boolean activo) {
        this.idVideojuego = idVideojuego;
        setCodigo(codigo);
        setTitulo(titulo);
        setPlataforma(plataforma);
        setGenero(genero);
        setClasificacionEsrb(clasificacionEsrb);
        setCondicion(condicion);
        setPrecioUnitario(precioUnitario);
        setStock(stock);
        this.activo = activo;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del videojuego es obligatorio.");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título del videojuego es obligatorio.");
        }
        this.titulo = titulo.trim();
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        if (plataforma == null || plataforma.isBlank()) {
            throw new IllegalArgumentException("La plataforma es obligatoria.");
        }
        this.plataforma = plataforma.trim();
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género es obligatorio.");
        }
        this.genero = genero.trim();
    }

    public String getClasificacionEsrb() {
        return clasificacionEsrb;
    }

    public void setClasificacionEsrb(String clasificacionEsrb) {
        if (clasificacionEsrb == null || clasificacionEsrb.isBlank()) {
            throw new IllegalArgumentException("La clasificación ESRB es obligatoria.");
        }
        this.clasificacionEsrb = clasificacionEsrb.trim().toUpperCase();
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        if (!CONDICION_NUEVO.equalsIgnoreCase(condicion) && !CONDICION_SEMINUEVO.equalsIgnoreCase(condicion)) {
            throw new IllegalArgumentException("La condición debe ser 'Nuevo' o 'Seminuevo'.");
        }
        this.condicion = CONDICION_NUEVO.equalsIgnoreCase(condicion) ? CONDICION_NUEVO : CONDICION_SEMINUEVO;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        if (precioUnitario == null || precioUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio unitario debe ser mayor a 0.");
        }
        this.precioUnitario = precioUnitario.setScale(2, RoundingMode.HALF_UP);
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stock = stock;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    /**
     * true si esta activo y hay las unidades que se piden.
     */
    public boolean tieneStockDisponible(int cantidadSolicitada) {
        return activo && cantidadSolicitada > 0 && stock >= cantidadSolicitada;
    }

    /**
     * Resta unidades del stock (si no alcanza lanza un error).
     */
    public void descontarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a descontar debe ser mayor a 0.");
        }
        if (stock < cantidad) {
            throw new IllegalStateException(
                    "Stock insuficiente para '" + titulo + "'. Disponible: " + stock + ".");
        }
        this.stock -= cantidad;
    }

    /**
     * Suma unidades al stock (reposicion o venta anulada).
     */
    public void reponerStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a reponer debe ser mayor a 0.");
        }
        this.stock += cantidad;
    }

    /**
     * true si esta activo y quedan 3 unidades o menos.
     */
    public boolean esStockBajo() {
        return activo && stock <= UMBRAL_STOCK_BAJO;
    }

    @Override
    public String toString() {
        return codigo + " - " + titulo + " (" + plataforma + " | " + condicion + ") - $" + precioUnitario
                + " [Stock: " + stock + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideojuegoDP other)) {
            return false;
        }
        return idVideojuego == other.idVideojuego;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idVideojuego);
    }
}
