package datos;

import modelo.Cliente;
import modelo.Producto;
import modelo.Venta;

public class BaseDatosTemporal {

    private static final int CAPACIDAD_MAXIMA = 100;

    private final Producto[] productos = new Producto[CAPACIDAD_MAXIMA];
    private final Cliente[] clientes = new Cliente[CAPACIDAD_MAXIMA];
    private final Venta[] ventas = new Venta[CAPACIDAD_MAXIMA];

    private int cantidadProductos = 0;
    private int cantidadClientes = 0;
    private int cantidadVentas = 0;

    // =====================================================
    // PRODUCTOS
    // =====================================================

    public boolean agregarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("Error: no se puede agregar un producto nulo.");
            return false;
        }
        if (cantidadProductos >= CAPACIDAD_MAXIMA) {
            System.out.println("Aviso: el arreglo de productos llego al limite de "
                    + CAPACIDAD_MAXIMA + " registros. No se sobrescribieron datos.");
            return false;
        }
        productos[cantidadProductos] = producto;
        cantidadProductos++;
        return true;
    }

    public int getCantidadProductos() {
        return cantidadProductos;
    }

    public Producto getProducto(int indice) {
        if (indice < 0 || indice >= cantidadProductos) {
            return null;
        }
        return productos[indice];
    }

    public Producto obtenerProducto(int indice) {
        return getProducto(indice);
    }

    public Producto buscarProductoPorNombre(String nombre) {
        if (nombre == null) {
            return null;
        }
        String buscado = nombre.trim();
        if (buscado.isEmpty()) {
            return null;
        }
        for (int i = 0; i < cantidadProductos; i++) {
            Producto actual = productos[i];
            if (actual != null && actual.getNombre() != null
                    && actual.getNombre().trim().equalsIgnoreCase(buscado)) {
                return actual;
            }
        }
        return null;
    }

    // =====================================================
    // CLIENTES
    // =====================================================

    public boolean agregarCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("Error: no se puede agregar un cliente nulo.");
            return false;
        }
        if (cantidadClientes >= CAPACIDAD_MAXIMA) {
            System.out.println("Aviso: el arreglo de clientes llego al limite de "
                    + CAPACIDAD_MAXIMA + " registros. No se sobrescribieron datos.");
            return false;
        }
        clientes[cantidadClientes] = cliente;
        cantidadClientes++;
        return true;
    }

    public int getCantidadClientes() {
        return cantidadClientes;
    }

    public Cliente getCliente(int indice) {
        if (indice < 0 || indice >= cantidadClientes) {
            return null;
        }
        return clientes[indice];
    }

    public Cliente obtenerCliente(int indice) {
        return getCliente(indice);
    }

    public Cliente buscarClientePorDocumento(String documento) {
        if (documento == null) {
            return null;
        }
        String buscado = documento.trim();
        if (buscado.isEmpty()) {
            return null;
        }
        for (int i = 0; i < cantidadClientes; i++) {
            Cliente actual = clientes[i];
            if (actual != null && actual.getDocumento() != null
                    && actual.getDocumento().trim().equalsIgnoreCase(buscado)) {
                return actual;
            }
        }
        return null;
    }

    // =====================================================
    // VENTAS
    // =====================================================

    public boolean agregarVenta(Venta venta) {
        if (venta == null) {
            System.out.println("Error: no se puede agregar una venta nula.");
            return false;
        }
        if (cantidadVentas >= CAPACIDAD_MAXIMA) {
            System.out.println("Aviso: el arreglo de ventas llego al limite de "
                    + CAPACIDAD_MAXIMA + " registros. No se sobrescribieron datos.");
            return false;
        }
        ventas[cantidadVentas] = venta;
        cantidadVentas++;
        return true;
    }

    public int getCantidadVentas() {
        return cantidadVentas;
    }

    public Venta getVenta(int indice) {
        if (indice < 0 || indice >= cantidadVentas) {
            return null;
        }
        return ventas[indice];
    }

    public Venta obtenerVenta(int indice) {
        return getVenta(indice);
    }
}