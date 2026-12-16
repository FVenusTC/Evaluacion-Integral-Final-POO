package vista;

import java.util.Scanner;

public class EntradaConsola {

    private final Scanner scanner = new Scanner(System.in);

    // Validacion de textos
    public String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();

            if (!texto.isEmpty()) {
                return texto;
            }

            System.out.println("Error: el campo no puede estar vacio.");
        }
    }

    // Validacion de numeros enteros
    public int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            try {
                System.out.print(mensaje);
                int numero = Integer.parseInt(
                    scanner.nextLine().trim()
                );

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }

                System.out.println("Error: numero fuera del rango permitido.");

            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un numero entero valido.");
            }
        }
    }

    // Validacion de precios
    public double leerPrecio(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);

                double precio = Double.parseDouble(
                    scanner.nextLine().trim().replace(',', '.')
                );

                if (Double.isFinite(precio) && precio > 0) {
                    return precio;
                }

                System.out.println("Error: el precio debe ser mayor a cero.");

            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un precio valido.");
            }
        }
    }

    public void cerrar() {
        scanner.close();
    }
}
