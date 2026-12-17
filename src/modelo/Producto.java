package modelo;

public class Producto extends Registro {

    private double precio;
    private int stock;

    public Producto(int id, String nombre, double precio, int stock) {
        super(id, nombre);
        setPrecio(precio);
        setStock(stock);
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (!Double.isFinite(precio) || precio <= 0) {
            throw new IllegalArgumentException("Precio inválido");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock inválido");
        }
        this.stock = stock;
    }

    @Override
    public String mostrarResumen() {
        return "Producto " + getId()
            + " - " + getNombre()
            + " | Precio: " + precio
            + " | Stock: " + stock;
    }
}