import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        // Creamos el scanner (mejor aquí, dentro de main)
        Scanner scanner = new Scanner(System.in);

        Hospital hospital = new Hospital();
        inicializa(hospital);

        int opcion;
        do {
            opcion = menu(scanner);
            switch (opcion) {
                case 1:
                    inicializa(hospital);
                    break;
                case 2:
                    pasoAdmision(scanner, hospital);
                    break;
                case 3:
                    pasoTriaje(scanner, hospital);
                    break;
                case 4:
                    pasoEspera(scanner, hospital);
                    break;
                case 5:
                    pasoConsulta(scanner, hospital);
                    break;
                case 6:
                    pasoAlta(hospital);
                    break;
                case 7:
                    informacionCompleta(hospital);
                    break;
                case 0:
                    // Salir
                    System.out.println("Saliendo...");
                    break;
                default:
                    // Mensaje de error
                    System.out.println("Opción no válida.");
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
        System.out.println("Hospital Comarcal de la Axarquía - Urgencias");
        System.out.println("1. Inicialización del sistema");
        System.out.println("2. Paso a admisión");
        System.out.println("3. Paso a triaje");
        System.out.println("4. Paso a espera");
        System.out.println("5. Paso a consulta");
        System.out.println("6. Paso a alta");
        System.out.println("7. Información completa del sistema");
        System.out.println("0. Salir");
        System.out.print("Introduzca una opción... ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    private static void inicializa(Hospital hospital) {

        // Implementar

        // Lista de médicos
        /*
        001 - Juan Fernández Alba
        002 - Ana Blanco Pérez
        003 - José Manuel Moreno Delgado
        004 - María Díaz Martín
        005 - Antonio Muñoz López
         */
    }

    private static void pasoAdmision(Scanner scanner, Hospital hospital) {
        // Implementar
    }

    private static void pasoTriaje(Scanner scanner, Hospital hospital) {
        // Implementar
    }

    private static void pasoEspera(Scanner scanner, Hospital hospital) {
        // Implementar
    }

    private static void pasoConsulta(Scanner scanner, Hospital hospital) {
        // Implementar
    }

    private static void pasoAlta(Hospital hospital) {
        // Implementar
    }

    private static void informacionCompleta(Hospital hospital) {
        // Implementar
    }
}
