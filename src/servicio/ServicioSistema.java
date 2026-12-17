package servicio;

import datos.BaseDatosTemporal;
import modelo.Cliente;
import modelo.DetalleVenta;
import modelo.Producto;
import modelo.Venta;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Capa de servicio: contiene las reglas de negocio que unen
 * productos, clientes y ventas. No imprime nada: cada metodo devuelve
 * un mensaje (String) que la vista (MenuConsola) se encarga de mostrar.
 * Los datos se guardan en BaseDatosTemporal (arreglos).
 */
public class ServicioSistema {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final BaseDatosTemporal baseDatos;

    public ServicioSistema() {
        this.baseDatos = new BaseDatosTemporal();
    }

    // =====================================================
    // PRODUCTOS
    // =====================================================

    public String registrarProducto(String nombre, double precio, int stock) {
        nombre = nombre.trim();

        if (nombre.isEmpty()) {
            return "Error: el nombre del producto no puede estar vacio.";
        }
        if (precio <= 0) {
            return "Error: el precio debe ser mayor a cero.";
        }
        if (stock < 0) {
            return "Error: el stock no puede ser negativo.";
        }

        int id = baseDatos.getCantidadProductos() + 1;
        Producto producto;
        try {
            producto = new Producto(id, nombre, precio, stock);
        } catch (IllegalArgumentException e) {
            return "Error: datos de producto invalidos. Revise nombre, precio y stock.";
        }

        if (!baseDatos.agregarProducto(producto)) {
            return "Error: no hay espacio para registrar mas productos.";
        }
        return "Producto registrado correctamente: " + producto.mostrarResumen();
    }

    public String buscarProductoPorNombre(String nombre) {
        Producto producto = buscarProducto(nombre);

        if (producto == null) {
            return "Aviso: no se encontro un producto llamado '" + nombre.trim() + "'.";
        }
        return "Producto encontrado: " + producto.mostrarResumen();
    }

    public String listarProductos() {
        int cantidad = baseDatos.getCantidadProductos();

        if (cantidad == 0) {
            return "Aviso: no hay productos registrados.";
        }

        // Se ordena una copia para no alterar el orden de la base temporal
        Producto[] ordenados = new Producto[cantidad];
        for (int i = 0; i < cantidad; i++) {
            ordenados[i] = baseDatos.getProducto(i);
        }
        ordenarPorNombre(ordenados);

        StringBuilder texto = new StringBuilder("--- PRODUCTOS (orden alfabetico) ---");
        for (int i = 0; i < ordenados.length; i++) {
            texto.append("\n").append(ordenados[i].mostrarResumen());
        }
        return texto.toString();
    }

    // Ordenamiento burbuja: compara nombres de dos en dos e intercambia
    private void ordenarPorNombre(Producto[] productos) {
        for (int i = 0; i < productos.length - 1; i++) {
            for (int j = 0; j < productos.length - 1 - i; j++) {
                if (productos[j].getNombre()
                        .compareToIgnoreCase(productos[j + 1].getNombre()) > 0) {
                    Producto auxiliar = productos[j];
                    productos[j] = productos[j + 1];
                    productos[j + 1] = auxiliar;
                }
            }
        }
    }

    // Devuelve el producto o null si no existe (ignora mayusculas/minusculas)
    private Producto buscarProducto(String nombre) {
        String buscado = nombre.trim();

        for (int i = 0; i < baseDatos.getCantidadProductos(); i++) {
            Producto producto = baseDatos.getProducto(i);
            if (producto.getNombre().equalsIgnoreCase(buscado)) {
                return producto;
            }
        }
        return null;
    }

    // =====================================================
    // CLIENTES
    // =====================================================

    public String registrarCliente(String nombre, String documento,
                                   String telefono, String correo) {
        nombre = nombre.trim();
        documento = documento.trim();
        telefono = telefono.trim();
        correo = correo.trim();

        if (nombre.isEmpty()) {
            return "Error: el nombre del cliente no puede estar vacio.";
        }
        if (documento.isEmpty()) {
            return "Error: el documento del cliente no puede estar vacio.";
        }

        // El modelo valida telefono y correo y lanza IllegalArgumentException
        int id = baseDatos.getCantidadClientes() + 1;
        Cliente cliente;
        try {
            cliente = new Cliente(id, nombre, documento, telefono, correo);
        } catch (IllegalArgumentException e) {
            return "Error: datos de cliente invalidos. El telefono no puede estar vacio "
                    + "y el correo debe tener formato nombre@dominio.";
        }

        if (!baseDatos.agregarCliente(cliente)) {
            return "Error: no hay espacio para registrar mas clientes.";
        }
        return "Cliente registrado correctamente: " + cliente.mostrarResumen();
    }

    public String buscarCliente(String documento) {
        Cliente cliente = buscarClientePorDocumento(documento);

        if (cliente == null) {
            return "Aviso: no existe un cliente con el documento '" + documento.trim() + "'.";
        }
        return "Cliente encontrado: " + cliente.mostrarResumen();
    }

    // Devuelve el cliente o null si no existe
    private Cliente buscarClientePorDocumento(String documento) {
        String buscado = documento.trim();

        for (int i = 0; i < baseDatos.getCantidadClientes(); i++) {
            Cliente cliente = baseDatos.getCliente(i);
            if (cliente.getDocumento().equals(buscado)) {
                return cliente;
            }
        }
        return null;
    }

    // =====================================================
    // VENTAS
    // =====================================================

    /**
     * Registra una venta. nombres[i] y cantidades[i] describen la linea i.
     * Primero se valida TODO; solo si todo es correcto se descuenta el stock.
     */
    public String registrarVenta(String documento, String[] nombres, int[] cantidades) {

        // 1. El cliente debe existir
        Cliente cliente = buscarClientePorDocumento(documento);
        if (cliente == null) {
            return "Error: no existe un cliente con el documento '" + documento.trim() + "'.";
        }

        int lineas = nombres.length;
        if (lineas == 0) {
            return "Error: la venta debe incluir al menos un producto.";
        }

        // 2. Validar cada linea: producto existente, cantidad > 0 y stock suficiente
        Producto[] productos = new Producto[lineas];
        for (int i = 0; i < lineas; i++) {

            if (cantidades[i] <= 0) {
                return "Error: la cantidad de '" + nombres[i].trim() + "' debe ser mayor a cero.";
            }

            Producto producto = buscarProducto(nombres[i]);
            if (producto == null) {
                return "Error: no existe el producto '" + nombres[i].trim() + "'.";
            }

            // Si el mismo producto aparece en varias lineas, se suman sus cantidades
            int solicitado = cantidades[i];
            for (int j = 0; j < i; j++) {
                if (productos[j] == producto) {
                    solicitado += cantidades[j];
                }
            }
            if (solicitado > producto.getStock()) {
                return "Error: stock insuficiente de '" + producto.getNombre()
                        + "'. Disponible: " + producto.getStock()
                        + ", solicitado: " + solicitado + ".";
            }

            productos[i] = producto;
        }

        // 3. Calcular subtotales y total
        DetalleVenta[] detalles = new DetalleVenta[lineas];
        double total = 0;
        Venta venta;
        int id = baseDatos.getCantidadVentas() + 1;
        try {
            for (int i = 0; i < lineas; i++) {
                double precioUnitario = productos[i].getPrecio();
                double subtotal = precioUnitario * cantidades[i];
                detalles[i] = new DetalleVenta(productos[i], cantidades[i], precioUnitario, subtotal);
                total += subtotal;
            }
            total = Math.round(total * 100.0) / 100.0;

            // 4. Crear la venta (el modelo valida que total coincida con los detalles)
            venta = new Venta(id, cliente, detalles, total);
        } catch (IllegalArgumentException e) {
            return "Error: no se pudo armar la venta con los datos ingresados.";
        }

        // Guardar la venta; si no hay espacio, no se toca el stock

        if (!baseDatos.agregarVenta(venta)) {
            return "Error: no hay espacio para registrar mas ventas.";
        }

        // 5. Descontar el stock vendido
        for (int i = 0; i < lineas; i++) {
            productos[i].setStock(productos[i].getStock() - cantidades[i]);
        }

        return "Venta registrada correctamente.\n" + resumenVenta(venta);
    }

    public String listarVentas() {
        int cantidad = baseDatos.getCantidadVentas();

        if (cantidad == 0) {
            return "Aviso: no hay ventas registradas.";
        }

        StringBuilder texto = new StringBuilder("--- VENTAS REGISTRADAS ---");
        for (int i = 0; i < cantidad; i++) {
            texto.append("\n").append(resumenVenta(baseDatos.getVenta(i)));
        }
        return texto.toString();
    }

    // Arma el texto de una venta: cabecera, detalle por producto y total
    private String resumenVenta(Venta venta) {
        StringBuilder texto = new StringBuilder();
        texto.append("Venta #").append(venta.getId())
             .append(" | Fecha: ").append(venta.getFecha().format(FORMATO_FECHA))
             .append(" | Cliente: ").append(venta.getCliente().getNombre())
             .append(" (").append(venta.getCliente().getDocumento()).append(")");

        DetalleVenta[] detalles = venta.getDetalles();
        for (int i = 0; i < detalles.length; i++) {
            texto.append("\n  - ").append(detalles[i].getProducto().getNombre())
                 .append(" x").append(detalles[i].getCantidad())
                 .append(" a S/ ").append(formato(detalles[i].getPrecioUnitario()))
                 .append(" = S/ ").append(formato(detalles[i].getSubtotal()));
        }
        texto.append("\n  TOTAL: S/ ").append(formato(venta.getTotal()));
        return texto.toString();
    }

    // Muestra siempre dos decimales con punto (45.00)
    private String formato(double monto) {
        return String.format(Locale.US, "%.2f", monto);
    }
}
