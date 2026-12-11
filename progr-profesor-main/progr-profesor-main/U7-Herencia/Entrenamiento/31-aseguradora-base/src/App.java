import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {

        // Scanner y empresa se crean en main y se pasan como parámetros
        Scanner scanner = new Scanner(System.in);
        Aseguradora aseguradora = new Aseguradora("SegurTotal");

        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {
                case 1 -> creaPolizaHogar(scanner, aseguradora);
                case 2 -> creaPolizaVida(scanner, aseguradora);
                case 3 -> creaPolizaAutomovil(scanner, aseguradora);
                case 4 -> listaPolizas(aseguradora);
                case 5 -> buscaPoliza(scanner, aseguradora);
                case 6 -> contrataPoliza(scanner, aseguradora);
                case 7 -> listaAsegurados(scanner, aseguradora);
                case 8 -> consultaPrimaAnual(scanner, aseguradora);
                case 9 -> consultaRecaudacion(scanner, aseguradora);
                case 0 -> System.out.println("Hasta pronto.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    // Muestra el menú principal
    private static void mostrarMenu() {
        System.out.println("\n=== GESTIÓN DE EMPRESA DE SEGUROS ===");
        System.out.println("1. Crear póliza de hogar");
        System.out.println("2. Crear póliza de vida");
        System.out.println("3. Crear póliza de automóvil");
        System.out.println("4. Listar todas las pólizas");
        System.out.println("5. Buscar póliza por número");
        System.out.println("6. Contratar póliza (añadir asegurado)");
        System.out.println("7. Listar asegurados de una póliza");
        System.out.println("8. Consultar prima anual de un asegurado");
        System.out.println("9. Consultar recaudación total de una póliza");
        System.out.println("0. Salir");
    }

    // Crea una póliza de hogar
    private static void creaPolizaHogar(Scanner scanner,
            Aseguradora aseguradora) {
        System.out.println("\n-- Crear póliza de hogar --");
        String numero = leeTexto(scanner, "Número de póliza: ");
        String descripcion = leeTexto(scanner, "Descripción: ");
        System.out.print("Capital asegurado (€): ");
        double capital = scanner.nextDouble();
        scanner.nextLine();
        aseguradora.agregaPolizaHogar(numero, descripcion, capital);
        System.out.println("Póliza de hogar creada correctamente.");
    }

    // Crea una póliza de vida
    private static void creaPolizaVida(Scanner scanner,
            Aseguradora aseguradora) {
        System.out.println("\n-- Crear póliza de vida --");
        String numero = leeTexto(scanner, "Número de póliza: ");
        String descripcion = leeTexto(scanner, "Descripción: ");
        System.out.print("Capital asegurado (€): ");
        double capital = scanner.nextDouble();
        scanner.nextLine();
        String beneficiario = leeTexto(scanner, "Beneficiario: ");
        aseguradora.agregaPolizaVida(numero, descripcion, capital, beneficiario);
        System.out.println("Póliza de vida creada correctamente.");
    }

    // Crea una póliza de automóvil
    private static void creaPolizaAutomovil(Scanner scanner,
            Aseguradora aseguradora) {
        System.out.println("\n-- Crear póliza de automóvil --");
        String numero = leeTexto(scanner, "Número de póliza: ");
        String descripcion = leeTexto(scanner, "Descripción: ");
        System.out.print("Capital asegurado (€): ");
        double capital = scanner.nextDouble();
        scanner.nextLine();
        String matricula = leeTexto(scanner, "Matrícula del vehículo: ");
        aseguradora.agregaPolizaAutomovil(numero, descripcion, capital, matricula);
        System.out.println("Póliza de automóvil creada correctamente.");
    }

    // Lista todas las pólizas de la empresa
    private static void listaPolizas(Aseguradora aseguradora) {
        System.out.println("\n-- Listar pólizas --");
        System.out.println(aseguradora.muestraPolizas());
    }

    // Busca una póliza por número y muestra su descripción.
    // Comprobación previa en App antes de llamar al método.
    private static void buscaPoliza(Scanner scanner,
            Aseguradora aseguradora) throws Exception {
        System.out.println("\n-- Buscar póliza --");
        String numero = leeTexto(scanner, "Número de póliza: ");
        if (!aseguradora.existePoliza(numero)) {
            System.out.println("La póliza con número " + numero + " no existe.");
        } else {
            System.out.println(aseguradora.descripcionPoliza(numero));
        }
    }

    // Contrata una póliza para un asegurado.
    // Comprobación previa en App antes de llamar al método.
    private static void contrataPoliza(Scanner scanner,
            Aseguradora aseguradora) throws Exception {
        System.out.println("\n-- Contratar póliza --");
        String numero = leeTexto(scanner, "Número de póliza: ");
        if (!aseguradora.existePoliza(numero)) {
            System.out.println("La póliza con número " + numero + " no existe.");
        } else {
            String dni = leeTexto(scanner, "DNI del asegurado: ");
            if (aseguradora.existeAseguradoEnPoliza(numero, dni)) {
                System.out.println("El asegurado con DNI " + dni +
                        " ya tiene contratada esta póliza.");
            } else {
                String nombre = leeTexto(scanner, "Nombre: ");
                String apellidos = leeTexto(scanner, "Apellidos: ");
                String fechaNacimiento = leeTexto(scanner, "Fecha de nacimiento: ");
                String nivelRiesgo = leeTexto(scanner,
                        "Nivel de riesgo (bajo/medio/alto): ");
                aseguradora.contrataPoliza(numero, dni, nombre, apellidos,
                        fechaNacimiento, nivelRiesgo);
                System.out.println("Póliza contratada correctamente.");
            }
        }
    }

    // Lista los asegurados de una póliza.
    // Comprobación previa en App antes de llamar al método.
    private static void listaAsegurados(Scanner scanner,
            Aseguradora aseguradora) throws Exception {
        System.out.println("\n-- Listar asegurados --");
        String numero = leeTexto(scanner, "Número de póliza: ");
        if (!aseguradora.existePoliza(numero)) {
            System.out.println("La póliza con número " + numero + " no existe.");
        } else {
            System.out.println(aseguradora.muestraAseguradosDePoliza(numero));
        }
    }

    // Consulta la prima anual de un asegurado en una póliza.
    // Comprobación previa en App antes de llamar al método.
    private static void consultaPrimaAnual(Scanner scanner,
            Aseguradora aseguradora) throws Exception {
        System.out.println("\n-- Consultar prima anual --");
        String numero = leeTexto(scanner, "Número de póliza: ");
        if (!aseguradora.existePoliza(numero)) {
            System.out.println("La póliza con número " + numero + " no existe.");
        } else {
            String dni = leeTexto(scanner, "DNI del asegurado: ");
            if (!aseguradora.existeAseguradoEnPoliza(numero, dni)) {
                System.out.println("El asegurado con DNI " + dni +
                        " no tiene contratada esta póliza.");
            } else {
                System.out.println(aseguradora.consultaPrimaAnual(numero, dni));
            }
        }
    }

    // Consulta la recaudación total de una póliza.
    // Comprobación previa en App antes de llamar al método.
    private static void consultaRecaudacion(Scanner scanner,
            Aseguradora aseguradora) throws Exception {
        System.out.println("\n-- Consultar recaudación --");
        String numero = leeTexto(scanner, "Número de póliza: ");
        if (!aseguradora.existePoliza(numero)) {
            System.out.println("La póliza con número " + numero + " no existe.");
        } else {
            System.out.println(aseguradora.consultaRecaudacionDePoliza(numero));
        }
    }

    // Lee una cadena de texto por consola
    private static String leeTexto(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
}