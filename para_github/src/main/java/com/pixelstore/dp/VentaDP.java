package com.pixelstore.dp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Venta de uno o mas videojuegos a un cliente.
 */
public class VentaDP {

    public static final BigDecimal TASA_IVA = new BigDecimal("0.15");
    public static final String ESTADO_PENDIENTE = "Pendiente";
    public static final String ESTADO_COMPLETADA = "Completada";
    public static final String ESTADO_ANULADA = "Anulada";
    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private int idVenta;
    private String numeroFactura;
    private LocalDateTime fechaVenta;
    private ClienteDP cliente;
    private String metodoPago;
    private String estado;
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;
    private final List<DetalleVentaDP> detalles;

    /**
     * Crea la venta en estado Pendiente.
     */
    public VentaDP(int idVenta, String numeroFactura, LocalDateTime fechaVenta, ClienteDP cliente, String metodoPago) {
        this.idVenta = idVenta;
        this.numeroFactura = Objects.requireNonNull(numeroFactura, "El número de factura es obligatorio.");
        this.fechaVenta = fechaVenta != null ? fechaVenta : LocalDateTime.now();
        this.cliente = Objects.requireNonNull(cliente, "El cliente es obligatorio.");
        setMetodoPago(metodoPago);
        this.estado = ESTADO_PENDIENTE;
        this.detalles = new ArrayList<>();
        this.subtotal = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        this.iva = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        this.total = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public ClienteDP getCliente() {
        return cliente;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        if (metodoPago == null || metodoPago.isBlank()) {
            throw new IllegalArgumentException("El método de pago es obligatorio.");
        }
        this.metodoPago = metodoPago.trim();
    }

    public String getEstado() {
        return estado;
    }

    /**
     * Solo acepta Pendiente, Completada o Anulada.
     */
    public void setEstado(String estado) {
        if (!ESTADO_PENDIENTE.equals(estado) && !ESTADO_COMPLETADA.equals(estado) && !ESTADO_ANULADA.equals(estado)) {
            throw new IllegalArgumentException("Estado de venta no válido: '" + estado + "'.");
        }
        this.estado = estado;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getIva() {
        return iva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    /**
     * Detalles de la venta (solo lectura).
     */
    public List<DetalleVentaDP> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    /**
     * Agrega un detalle y recalcula los totales.
     */
    public void agregarDetalle(DetalleVentaDP detalle) {
        Objects.requireNonNull(detalle, "El detalle no puede ser nulo.");
        if (ESTADO_ANULADA.equals(estado)) {
            throw new IllegalStateException("No se pueden agregar ítems a una venta anulada.");
        }
        detalle.setIdVenta(this.idVenta);
        detalles.add(detalle);
        calcularTotales();
    }

    /**
     * Quita un detalle (solo si la venta esta pendiente).
     */
    public void removerDetalle(int index) {
        if (!ESTADO_PENDIENTE.equals(estado)) {
            throw new IllegalStateException("Solo se pueden quitar ítems de una venta pendiente.");
        }
        detalles.remove(index);
        calcularTotales();
    }

    /**
     * Calcula subtotal, IVA 15% y total.
     */
    public void calcularTotales() {
        this.subtotal = sumarSubtotal(detalles);
        this.iva = calcularIva(this.subtotal);
        this.total = calcularTotal(this.subtotal);
    }

    /**
     * Suma los subtotales de las lineas. El carrito de la ventana usa este mismo metodo.
     */
    public static BigDecimal sumarSubtotal(List<DetalleVentaDP> lineas) {
        BigDecimal suma = BigDecimal.ZERO;
        for (DetalleVentaDP detalle : lineas) {
            suma = suma.add(detalle.getSubtotalLinea());
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * IVA del 15% de un subtotal.
     */
    public static BigDecimal calcularIva(BigDecimal subtotal) {
        return subtotal.multiply(TASA_IVA).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Total = subtotal + IVA.
     */
    public static BigDecimal calcularTotal(BigDecimal subtotal) {
        return subtotal.add(calcularIva(subtotal)).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Pasa la venta a Completada (tiene que tener al menos un detalle).
     */
    public void confirmar() {
        if (detalles.isEmpty()) {
            throw new IllegalStateException("La venta debe contener al menos un videojuego.");
        }
        calcularTotales();
        this.estado = ESTADO_COMPLETADA;
    }

    /**
     * Pasa la venta a Anulada.
     */
    public void anular() {
        if (ESTADO_ANULADA.equals(this.estado)) {
            throw new IllegalStateException("La venta " + numeroFactura + " ya se encuentra anulada.");
        }
        this.estado = ESTADO_ANULADA;
    }

    /**
     * Arma el texto del comprobante de la venta.
     */
    public String generarComprobanteTexto() {
        StringBuilder sb = new StringBuilder();
        sb.append("==================================================\n");
        sb.append("         PIXELSTORE - VIDEOJUEGOS FÍSICOS         \n");
        sb.append("              COMPROBANTE DE VENTA                \n");
        sb.append("==================================================\n");
        sb.append("Factura N° : ").append(numeroFactura).append("\n");
        sb.append("Fecha      : ").append(fechaVenta.format(FORMATO_FECHA)).append("\n");
        sb.append("Estado     : ").append(estado).append("\n");
        sb.append("Cliente    : ").append(cliente.getNombreCompleto()).append("\n");
        sb.append("Cédula/RUC : ").append(cliente.getCedula()).append("\n");
        sb.append("Pago       : ").append(metodoPago).append("\n");
        sb.append("--------------------------------------------------\n");
        sb.append(String.format(Locale.US, "%-24s %4s %9s %9s%n", "Videojuego", "Cant", "P.Unit", "Subtotal"));
        sb.append("--------------------------------------------------\n");
        for (DetalleVentaDP d : detalles) {
            String nombreCorto = d.getVideojuego().getTitulo();
            if (nombreCorto.length() > 24) {
                nombreCorto = nombreCorto.substring(0, 21) + "...";
            }
            sb.append(String.format(
                    Locale.US,
                    "%-24s %4d %9.2f %9.2f%n",
                    nombreCorto,
                    d.getCantidad(),
                    d.getPrecioUnitario(),
                    d.getSubtotalLinea()));
        }
        sb.append("--------------------------------------------------\n");
        sb.append(String.format(Locale.US, "Subtotal : $%10.2f%n", subtotal));
        sb.append(String.format(Locale.US, "IVA 15%%  : $%10.2f%n", iva));
        sb.append(String.format(Locale.US, "TOTAL    : $%10.2f%n", total));
        sb.append("==================================================\n");
        return sb.toString();
    }
}
