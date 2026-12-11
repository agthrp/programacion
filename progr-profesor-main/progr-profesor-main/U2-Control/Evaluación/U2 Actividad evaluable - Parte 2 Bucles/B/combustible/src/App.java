import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        // Constantes
        final int CAPACIDAD_MAXIMA_DEPOSITO = 100;
        final double PRECIO_LITRO = 1.55;

        int cantidadActualDeposito = CAPACIDAD_MAXIMA_DEPOSITO / 2;

        int opcion;

        do {
            // Mostrar menú
            System.out.println("MENÚ");
            System.out.println("1. Rellenar depósito");
            System.out.println("2. Realizar repostaje");
            System.out.println("0. Salir");

            // Leer opción
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                // Rellenar depósito
                System.out.println("El depósito contiene " + cantidadActualDeposito + " litros");
                System.out.println("Qué cantidad desea rellenar?");
                int cantidadSolicitadaRelleno = scanner.nextInt();
                scanner.nextLine();
                if (CAPACIDAD_MAXIMA_DEPOSITO - cantidadActualDeposito >= cantidadSolicitadaRelleno) {
                    // Relleno realizado con éxito
                    cantidadActualDeposito += cantidadSolicitadaRelleno;
                    System.out.println("Operación de relleno concluida.");
                    System.out.println("El depósito contiene " + cantidadActualDeposito + " litros");
                } else {
                    // Error exceso del límite del depósito
                    System.out.println("No se puede realizar la operación: exceso del límite del depósito.");
                }
            } else if (opcion == 2) {
                // Realizar repostaje
                // Solicitar datos
                System.out.print("Nombre: ");
                String nombre = scanner.nextLine();
                System.out.print("Cantidad: ");
                int cantidad = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Dinero disponible: ");
                int dinero = scanner.nextInt();
                scanner.nextLine();
                if (cantidadActualDeposito < cantidad) {
                    // Error litros
                    System.out.println("No hay litros suficientes en el depósito.");
                } else if (PRECIO_LITRO * cantidad > dinero) {
                    // Error dinero
                    System.out.println("No tiene dinero para pagar el respostaje.");
                } else {
                    // Repostaje realizado con éxito
                    cantidadActualDeposito -= cantidad;

                    // Mostrar ticket
                    System.out.println("TICKET");
                    System.out.println("Nombre: " + nombre);
                    System.out.println("Cantidad repostada: " + cantidad + " litros");
                    System.out.println("Precio por litro: " + PRECIO_LITRO + " euros");
                    System.out.println("Precio total: " + (PRECIO_LITRO * cantidad) + " euros");
                }

            } else if (opcion == 0) {
                System.out.println("ADIÓS");
            } else {
                // No se debe dar
            }

        } while (opcion != 0);

        scanner.close();
    }
}
