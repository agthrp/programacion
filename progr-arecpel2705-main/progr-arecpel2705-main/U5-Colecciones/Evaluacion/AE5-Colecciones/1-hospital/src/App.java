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
                    pasoAlta(scanner, hospital);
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
         * 001 - Juan Fernández Alba
         * 002 - Ana Blanco Pérez
         * 003 - José Manuel Moreno Delgado
         * 004 - María Díaz Martín
         * 005 - Antonio Muñoz López
         */


        hospital.añadirMedico(new Medico("001", "Juan Fernández Alba"));
        hospital.añadirMedico(new Medico("002", "Ana Blanco Pérez"));
        hospital.añadirMedico(new Medico("003", "José Manuel Moreno Delgado"));
        hospital.añadirMedico(new Medico("004", "María Díaz Martín"));
        hospital.añadirMedico(new Medico("005", "Antonio Muñoz López"));

        System.out.println("OK: Sistema inicializado con éxito");
    }

    private static void pasoAdmision(Scanner scanner, Hospital hospital) {
        // Implementar
        System.out.println("Introduzca su DNI...");
        String dni = scanner.nextLine();

        if (hospital.existePaciente(dni)) {
            System.out.println("Nombre completo:");
            String nombreCompleto = scanner.nextLine();

            System.out.println("Año de nacimiento:");
            int año = scanner.nextInt();
            scanner.nextLine();

            hospital.altaPaciente(dni, nombreCompleto, año);
        }
        hospital.pasoAdmision(dni);
        System.out.println("OK: El paciente ha pasado el paso de Admision");
    }

    private static void pasoTriaje(Scanner scanner, Hospital hospital) {
        // Implementar
        if (!hospital.pasoTriajePosible()) {
            System.out.println("ERROR: No hay urgencias en admisión o la sala de triaje está llena");
            return;
        }
        System.out.println(hospital.catalogoMedicos());
        System.out.println("Introduzca el codigo del medico para realizar el triaje");
        String codigo = scanner.nextLine();

        if (hospital.pasoTriaje(codigo)) {
            System.out.println("OK: Urgencia asignada a triaje");
        } else {
            System.out.println("ERROR: Médico inexistente u ocupado");
        }
    }

    private static void pasoEspera(Scanner scanner, Hospital hospital) {
        // Implementar
        System.out.println("Introduzca su código de la urgencia");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Breve descripcion de la dolencia");
        String dolencia = scanner.nextLine();

        if(hospital.pasoEspera(codigo, dolencia)) {
            System.out.println("OK: La urgencia ha finalizado el triaje y pasa a sala de espera");
        } else {
            System.out.println("ERROR: No se encontró la urgencia en las salas de triaje");
        }
    }

    private static void pasoConsulta(Scanner scanner, Hospital hospital) {
        // Implementar
        if (hospital.hayUrgenciasEnEspera()) {
            System.out.println("La sala de esperas de Urgencias está vacia");
        } else {
            System.out.println(hospital.catalogoMedicos());
            System.out.println("Introduzca el codigo del medico para la consulta");
            String codigo = scanner.nextLine();

            if (hospital.pasoConsulta(codigo)) {
                System.out.println("Urgencia pasada a consulta");
            } else {
                System.out.println("ERROR: Médico inexistente o ocupado");
            }
        }
    }

    private static void pasoAlta(Scanner scanner, Hospital hospital) {
        // Implementar
        System.out.println("Introduzca el codigo de la urgencia a dar de alta");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Escriba el diagnóstico final:");
        String diagnostico = scanner.nextLine();

        if (hospital.pasoAlta(codigo, diagnostico)) {
            System.out.println("OK: La urgencia ha sido dada de alta con exito");
        } else {
            System.out.println("ERROR: No se encontró la urgencia en consulta");
        }
    }

    private static void informacionCompleta(Hospital hospital) {
        // Implementar
        System.out.println(hospital.info());
    }
}
