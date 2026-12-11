import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Estructuras de almacenamiento necesarias
        Distribuidora distribuidora = new Distribuidora();

        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int opcion;
        do {
            opcion = menu(scanner);
            switch (opcion) {
                case 1:
                    inicializa(distribuidora);
                    break;
                case 2:
                    altaDeRepartoPendiente(scanner, distribuidora);
                    break;
                case 3:
                    altaDeRepartoPendientePrioritario(scanner, distribuidora);
                    break;
                case 4:
                    altaDeRepartoEnTransito(scanner, distribuidora);
                    break;
                case 5:
                    altaDeRepartoFinalizado(scanner, distribuidora);
                    break;
                case 6:
                    descansoPorBuenRendimiento(distribuidora);
                    break;
                case 7:
                    informacionCompletaDelSistema(distribuidora);
                    break;
                case 0:
                    // Salir
                    break;
                default:
                    // Mensaje de error
                    break;
            }
        } while (opcion > 0);
    }

    /**
     * Muestra el menú y recoge la opción seleccionada por el usuario.
     * 
     * @param scanner Escáner para lectura desde teclado.
     * @return Opción seleccionada.
     */
    private static int menu(java.util.Scanner scanner) {
        System.out.println("DISTRIBUIDORA");
        System.out.println("1. Inicialización del sistema");
        System.out.println("2. Alta de reparto pendiente");
        System.out.println("3. Alta de reparto pendiente prioritario");
        System.out.println("4. Alta de reparto en tránsito");
        System.out.println("5. Alta de reparto finalizado");
        System.out.println("6. Descanso por buen rendimiento");
        System.out.println("7. Información completa del sistema");
        System.out.println("0. Salir");
        System.out.print("Introduzca una opción... ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    private static void inicializa(Distribuidora distribuidora) {
        // Reinicia la distribuidora
        distribuidora.reinicia();

        // Añade los conductores a la distribuidora
        distribuidora.añadeConductor(1, "Arturo");
        distribuidora.añadeConductor(2, "Paco");
        distribuidora.añadeConductor(3, "Marta");
        distribuidora.añadeConductor(4, "Loli");
        distribuidora.añadeConductor(5, "Juan");

        // Añade los productos a la distribuidora
        distribuidora.añadeProducto("A1", "Cocacola", 12, 20);
        distribuidora.añadeProducto("B2", "Cerveza", 5, 30);
        distribuidora.añadeProducto("C3", "Agua", 20, 32);
        distribuidora.añadeProducto("D4", "Vino", 3, 10);
        distribuidora.añadeProducto("E5", "Fanta", 30, 45);
        distribuidora.añadeProducto("F6", "Batido", 15, 24);
        distribuidora.añadeProducto("G7", "Leche", 2, 8);
        distribuidora.añadeProducto("H8", "Licor", 4, 14);

        System.out.println("El sistema se ha inicializado correctamente.");
    }

    private static void altaDeRepartoPendiente(Scanner scanner, Distribuidora distribuidora) {
        // Solicita los datos al usuario
        System.out.print("Introduzca el código del producto... ");
        String codigoProducto = scanner.nextLine();
        if (distribuidora.existeProducto(codigoProducto)) {
            System.out.print("Introduzca la hora de llegada...");
            int horaLlegada = scanner.nextInt();
            scanner.nextLine();

            // Alta de reparto
            distribuidora.altaReparto(codigoProducto, horaLlegada);

            System.out.println("Se ha dado de alta el reparto correctamente.");
        } else {
            System.out.println("No existe ningún producto con el código indicado.");
        }
    }

    private static void altaDeRepartoPendientePrioritario(Scanner scanner, Distribuidora distribuidora) {
        // Solicita los datos al usuario
        System.out.print("Introduzca el código del producto... ");
        String codigoProducto = scanner.nextLine();
        if (distribuidora.existeProducto(codigoProducto)) {
            System.out.print("Introduzca la hora prevista de llegada...");
            int horaPrevistaLlegada = scanner.nextInt();
            scanner.nextLine();

            // Alta de reparto
            distribuidora.altaRepartoPrioritario(codigoProducto, horaPrevistaLlegada);

            System.out.println("Se ha dado de alta el reparto correctamente.");
        } else {
            System.out.println("No existe ningún producto con el código indicado.");
        }
    }

    private static void altaDeRepartoEnTransito(Scanner scanner, Distribuidora distribuidora) {
        // Solicita los datos al usuario
        if (distribuidora.existenRepartosPendientes()) {
            System.out.print("Introduzca el código del conductor... ");
            int codigoConductor = scanner.nextInt();
            scanner.nextLine();
            if (!distribuidora.existeConductor(codigoConductor)) {
                System.out.println("No existe ningún conductor con el código indicado.");
            } else if (!distribuidora.conductorLibre(codigoConductor)) {
                System.out.println("El conductor indicado no está libre en estos momentos.");
            }
            else {
                // Mueve el reparto a en tránsito
                distribuidora.muevePrimerRepartoAEnTransito(codigoConductor);
                System.out.println("Se ha movido el reparto a en tránsito correctamente.");
            }
        } else {
            System.out.println("No existe ningún reparto pendiente.");
        }
    }

    private static void altaDeRepartoFinalizado(Scanner scanner, Distribuidora distribuidora) {
        // Implementar
        // Solicita los datos al usuario
        if (distribuidora.existenRepartosEnTransito()) {
            System.out.print("Introduzca el código del reparto... ");
            int codigoReparto = scanner.nextInt();
            scanner.nextLine();
            if (distribuidora.existeRepartoEnTransito(codigoReparto)) {
                System.out.print("Introduzca la hora real de llegada...");
                int horaRealLlegada = scanner.nextInt();
                scanner.nextLine();

                // Alta de reparto
                distribuidora.mueveRepartoAFinalizado(codigoReparto, horaRealLlegada);

                System.out.println("Se ha movido el reparto a finalizado correctamente.");
            } else {
                System.out.println("No existe ningún reparto en tránsito con el código indicado.");
            }
        } else {
            System.out.println("No existe ningún reparto en tránsito.");
        }
    }

    private static void descansoPorBuenRendimiento(Distribuidora distribuidora) {
        distribuidora.inactivaPorBuenRedimiento();
        System.out.println("Los conductores con 3 o más repartos finalizados han pasado a estado inactivo.");
    }

    private static void informacionCompletaDelSistema(Distribuidora distribuidora) {
        System.out.println(distribuidora.toString());
    }
}
