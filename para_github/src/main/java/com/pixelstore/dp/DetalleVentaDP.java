package com.pixelstore.dp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Una linea de la venta: que juego, cuantas unidades y a que precio.
 */
public class DetalleVentaDP {

    private int idDetalle;
    private int idVenta;
    private VideojuegoDP videojuego;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotalLinea;

    /**
     * Crea el detalle y calcula su subtotal.
     */
    public DetalleVentaDP(int idDetalle, int idVenta, VideojuegoDP videojuego, int cantidad, BigDecimal precioUnitario) {
        this.idDetalle = idDetalle;
        this.idVenta = idVenta;
        setVideojuego(videojuego);
        setCantidad(cantidad);
        setPrecioUnitario(precioUnitario);
        recalcularSubtotal();
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public VideojuegoDP getVideojuego() {
        return videojuego;
    }

    public void setVideojuego(VideojuegoDP videojuego) {
        this.videojuego = Objects.requireNonNull(videojuego, "El videojuego es obligatorio en el detalle.");
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad vendida debe ser mayor a 0.");
        }
        this.cantidad = cantidad;
        if (this.precioUnitario != null) {
            recalcularSubtotal();
        }
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        if (precioUnitario == null || precioUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio unitario del detalle debe ser mayor a 0.");
        }
        this.precioUnitario = precioUnitario.setScale(2, RoundingMode.HALF_UP);
        recalcularSubtotal();
    }

    public BigDecimal getSubtotalLinea() {
        return subtotalLinea;
    }

    /**
     * Subtotal = precio unitario x cantidad.
     */
    public final void recalcularSubtotal() {
        this.subtotalLinea = precioUnitario
                .multiply(BigDecimal.valueOf(cantidad))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
