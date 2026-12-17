package modelo;

import java.time.LocalDateTime;

public class Venta {

    private final int id;
    private final Cliente cliente;
    private final DetalleVenta[] detalles;
    private final LocalDateTime fecha;
    private final double total;

    public Venta(int id, Cliente cliente, DetalleVenta[] detalles) {
        this(id, cliente, detalles, LocalDateTime.now());
    }

    public Venta(int id, Cliente cliente, DetalleVenta[] detalles, double total) {
        this(id, cliente, detalles, LocalDateTime.now());
        if (!Double.isFinite(total) || Double.compare(this.total, total) != 0) {
            throw new IllegalArgumentException("Total inconsistente");
        }
    }

    public Venta(int id, Cliente cliente, DetalleVenta[] detalles,
                 LocalDateTime fecha) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        if (cliente == null || fecha == null
                || detalles == null || detalles.length == 0) {
            throw new IllegalArgumentException("Venta inválida");
        }

        DetalleVenta[] copia = detalles.clone();
        double suma = 0;

        for (DetalleVenta detalle : copia) {
            if (detalle == null) {
                throw new IllegalArgumentException("Detalle inválido");
            }
            suma += detalle.getSubtotal();
        }

        this.id = id;
        this.cliente = cliente;
        this.detalles = copia;
        this.fecha = fecha;
        this.total = Math.round(suma * 100.0) / 100.0;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public DetalleVenta[] getDetalles() {
        return detalles.clone();
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public double getTotal() {
        return total;
    }
}
