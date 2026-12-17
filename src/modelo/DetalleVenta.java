package modelo;

public class DetalleVenta {

    private final Producto producto;
    private final int cantidad;
    private final double precioUnitario;
    private final double subtotal;

    public DetalleVenta(Producto producto, int cantidad) {

        if (producto == null) {
            throw new IllegalArgumentException("Producto inválido");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida");
        }

        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();

        this.subtotal = precioUnitario * cantidad;
        if (!Double.isFinite(subtotal)) {
            throw new IllegalArgumentException("Subtotal inválido");
        }
    }

    public DetalleVenta(Producto producto, int cantidad,
                        double precioUnitario, double subtotal) {
        this(producto, cantidad);
        if (Double.compare(this.precioUnitario, precioUnitario) != 0
                || Double.compare(this.subtotal, subtotal) != 0) {
            throw new IllegalArgumentException("Precio o subtotal inconsistentes");
        }
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getSubtotal() {
        return subtotal;
    }
}
