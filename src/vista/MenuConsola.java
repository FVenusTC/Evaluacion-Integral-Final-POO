package vista;

import servicio.ServicioSistema;

public class MenuConsola {

    private final EntradaConsola entrada;
    private final ServicioSistema servicio;

    public MenuConsola() {
        entrada = new EntradaConsola();
        servicio = new ServicioSistema();
    }

    public void iniciar() {

        int opcion;

        do {
            mostrarMenu();

            opcion = entrada.leerEntero(
                "Seleccione una opcion: ", 0, 7
            );

            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;

                case 2:
                    System.out.println(servicio.listarProductos());
                    break;

                case 3:
                    buscarProducto();
                    break;

                case 4:
                    registrarCliente();
                    break;

                case 5:
                    buscarCliente();
                    break;

                case 6:
                    registrarVenta();
                    break;

                case 7:
                    System.out.println(servicio.listarVentas());
                    break;

                case 0:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;
            }

        } while (opcion != 0);

        entrada.cerrar();
    }

    private void mostrarMenu() {
        System.out.println("\n======================================");
        System.out.println(" SISTEMA DE GESTION DE PRODUCTOS");
        System.out.println("         CLIENTES Y VENTAS");
        System.out.println("======================================");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Buscar producto por nombre");
        System.out.println("4. Registrar cliente");
        System.out.println("5. Buscar cliente");
        System.out.println("6. Registrar venta");
        System.out.println("7. Listar ventas");
        System.out.println("0. Salir");
        System.out.println("======================================");
    }

    private void registrarProducto() {

        System.out.println("\n--- REGISTRAR PRODUCTO ---");

        String nombre = entrada.leerTexto("Nombre: ");
        double precio = entrada.leerPrecio("Precio: S/ ");
        int stock = entrada.leerEntero(
            "Stock: ", 0, Integer.MAX_VALUE
        );

        System.out.println(servicio.registrarProducto(nombre, precio, stock));
    }

    private void buscarProducto() {

        String nombre = entrada.leerTexto(
            "Nombre del producto: "
        );

        System.out.println(servicio.buscarProductoPorNombre(nombre));
    }

    private void registrarCliente() {

        System.out.println("\n--- REGISTRAR CLIENTE ---");

        String nombre = entrada.leerTexto("Nombre: ");
        String documento = entrada.leerTexto("Documento: ");
        String telefono = entrada.leerTexto("Telefono: ");
        String correo = entrada.leerTexto("Correo: ");

        System.out.println(
            servicio.registrarCliente(nombre, documento, telefono, correo)
        );
    }

    private void buscarCliente() {

        String documento = entrada.leerTexto(
            "Documento del cliente: "
        );

        System.out.println(servicio.buscarCliente(documento));
    }

    private void registrarVenta() {

        System.out.println("\n--- REGISTRAR VENTA ---");

        String documento = entrada.leerTexto(
            "Documento del cliente: "
        );

        int cantidadProductos = entrada.leerEntero(
            "Cantidad de productos diferentes: ", 1, 100
        );

        String[] productos = new String[cantidadProductos];
        int[] cantidades = new int[cantidadProductos];

        for (int i = 0; i < cantidadProductos; i++) {

            System.out.println("\nProducto " + (i + 1));

            productos[i] = entrada.leerTexto(
                "Nombre del producto: "
            );

            cantidades[i] = entrada.leerEntero(
                "Cantidad: ", 1, Integer.MAX_VALUE
            );
        }

        System.out.println(
            servicio.registrarVenta(documento, productos, cantidades)
        );
    }
}
