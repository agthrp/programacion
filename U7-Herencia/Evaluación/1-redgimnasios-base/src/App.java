import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {

        // Scanner y red se crean en main y se pasan como parámetros
        Scanner scanner = new Scanner(System.in);
        RedGimnasios redGimnasios = new RedGimnasios("Olimpo");

        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {
                case 1 -> registraGimnasioEstandar(scanner, redGimnasios);
                case 2 -> registraGimnasioBoutique(scanner, redGimnasios);
                case 3 -> registraGimnasio24Horas(scanner, redGimnasios);
                case 4 -> listaGimnasios(redGimnasios);
                case 5 -> buscaGimnasio(scanner, redGimnasios);
                case 6 -> registraSocio(scanner, redGimnasios);
                case 7 -> listaSocios(scanner, redGimnasios);
                case 8 -> consultaRecaudacionGimnasio(scanner, redGimnasios);
                case 9 -> consultaRecaudacionTotal(redGimnasios);
                case 0 -> System.out.println("Hasta pronto.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    // Muestra el menú principal
    private static void mostrarMenu() {
        System.out.println("\n=== RED DE GIMNASIOS ===");
        System.out.println("1. Registrar gimnasio estándar");
        System.out.println("2. Registrar gimnasio boutique");
        System.out.println("3. Registrar gimnasio 24 horas");
        System.out.println("4. Listar todos los gimnasios");
        System.out.println("5. Buscar gimnasio por nombre");
        System.out.println("6. Registrar socio en un gimnasio");
        System.out.println("7. Listar socios de un gimnasio");
        System.out.println("8. Consultar recaudación mensual de un gimnasio");
        System.out.println("9. Consultar recaudación total de la red");
        System.out.println("0. Salir");
    }

    // Registra un gimnasio estándar en la red
    private static void registraGimnasioEstandar(Scanner scanner, RedGimnasios redGimnasios) {
        System.out.println("\n-- Registrar gimnasio estándar --");

        String nombre = leeTexto(scanner, "Nombre: ");
        String direccion = leeTexto(scanner, "Dirección: ");
        String telefono = leeTexto(scanner, "Teléfono: ");
        int aforo = leeEnteroLimpiaBuffer(scanner, "Aforo máximo: ");

        redGimnasios.agregaGimnasioEstandar(nombre, direccion, telefono, aforo);

        System.out.println("Gimnasio estándar registrado correctamente.");
    }

    // Registra un gimnasio boutique en la red
    private static void registraGimnasioBoutique(Scanner scanner, RedGimnasios redGimnasios) {
        System.out.println("\n-- Registrar gimnasio boutique --");

        String nombre = leeTexto(scanner, "Nombre: ");
        String direccion = leeTexto(scanner, "Dirección: ");
        String telefono = leeTexto(scanner, "Teléfono: ");

        int aforo = leeEnteroLimpiaBuffer(scanner, "Aforo máximo: ");
        String disciplina = leeTexto(scanner, "Disciplina: ");
        int plazas = leeEnteroLimpiaBuffer(scanner, "Plazas disponibles: ");

        redGimnasios.agregaGimnasioBoutique(nombre, direccion, telefono, aforo, disciplina, plazas);

        System.out.println("Gimnasio boutique registrado correctamente.");
    }

    // Registra un gimnasio 24 horas en la red
    private static void registraGimnasio24Horas(Scanner scanner, RedGimnasios redGimnasios) {
        System.out.println("\n-- Registrar gimnasio 24 horas --");

        String nombre = leeTexto(scanner, "Nombre: ");
        String direccion = leeTexto(scanner, "Dirección: ");
        String telefono = leeTexto(scanner, "Teléfono: ");
        int aforo = leeEnteroLimpiaBuffer(scanner, "Aforo máximo: ");

        redGimnasios.agregaGimnasio24Horas(nombre, direccion, telefono, aforo);

        System.out.println("Gimnasio 24 horas registrado correctamente.");
    }

    // Lista todos los gimnasios de la red
    private static void listaGimnasios(RedGimnasios redGimnasios) {
        System.out.println("\n-- Listar gimnasios --");
        System.out.println(redGimnasios.muestraGimnasios());
    }

    // Busca un gimnasio por nombre y muestra su descripción.
    // Comprobación previa en App antes de llamar al método.
    private static void buscaGimnasio(Scanner scanner, RedGimnasios redGimnasios) throws Exception {
        System.out.println("\n-- Buscar gimnasio --");
        String nombre = leeTexto(scanner, "Nombre del gimnasio: ");
        if (!redGimnasios.existeGimnasio(nombre)) {
            System.out.println(String.format("El gimnasio %s no existe en la red.", nombre));
        } else {
            System.out.println(redGimnasios.descripcionGimnasio(nombre));
        }
    }

    // Registra un socio en un gimnasio.
    // Comprobación previa en App antes de llamar al método.
    private static void registraSocio(Scanner scanner, RedGimnasios redGimnasios) throws Exception {
        System.out.println("\n-- Registrar socio --");
        String nombreGimnasio = leeTexto(scanner, "Nombre del gimnasio: ");
        if (!redGimnasios.existeGimnasio(nombreGimnasio)) {
            System.out.println(String.format("El gimnasio %s no existe en la red.", nombreGimnasio));
        } else if (!redGimnasios.gimnasioAdmiteSocios(nombreGimnasio)) {
            System.out.println(String.format("El gimnasio %s no admite más socios.", nombreGimnasio));
        } else {
            String numeroSocio = leeTexto(scanner, "Número de socio: ");
            if (redGimnasios.existeSocioEnGimnasio(nombreGimnasio, numeroSocio)) {
                System.out.println(
                        String.format("El socio con número %s ya está registrado en este gimnasio.", numeroSocio));
            } else {
                String nombre = leeTexto(scanner, "Nombre: ");
                String apellidos = leeTexto(scanner, "Apellidos: ");
                String fechaAlta = leeTexto(scanner, "Fecha de alta: ");
                boolean nutricion = leeBooleano(scanner, "¿Tiene servicio de nutrición? (s/n): ");

                redGimnasios.registraSocioEnGimnasio(nombreGimnasio, numeroSocio, nombre, apellidos, fechaAlta,
                        nutricion);

                System.out.println("Socio registrado correctamente.");
            }
        }
    }

    // Lista los socios de un gimnasio.
    // Comprobación previa en App antes de llamar al método.
    private static void listaSocios(Scanner scanner, RedGimnasios redGimnasios) throws Exception {
        System.out.println("\n-- Listar socios --");
        String nombre = leeTexto(scanner, "Nombre del gimnasio: ");
        if (!redGimnasios.existeGimnasio(nombre)) {
            System.out.println(String.format("El gimnasio %s no existe en la red.", nombre));
        } else {
            System.out.println(redGimnasios.muestraSociosDeGimnasio(nombre));
        }
    }

    // Consulta la recaudación mensual de un gimnasio.
    // Comprobación previa en App antes de llamar al método.
    private static void consultaRecaudacionGimnasio(Scanner scanner, RedGimnasios redGimnasios) throws Exception {
        System.out.println("\n-- Consultar recaudación mensual --");
        String nombre = leeTexto(scanner, "Nombre del gimnasio: ");
        if (!redGimnasios.existeGimnasio(nombre)) {
            System.out.println(String.format("El gimnasio %s no existe en la red.", nombre));
        } else {
            System.out.println(redGimnasios.consultaRecaudacionDeGimnasio(nombre));
        }
    }

    // Consulta la recaudación total de la red
    private static void consultaRecaudacionTotal(RedGimnasios redGimnasios) {
        System.out.println("\n-- Consultar recaudación total --");
        System.out.println(redGimnasios.consultaRecaudacionTotal());
    }

    // Lee una cadena de texto por consola
    private static String leeTexto(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    // Lee un entero por consola
    private static int leeEnteroLimpiaBuffer(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        int valor = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea
        return valor;
    }

    // Lee un valor booleano por consola (s/n)
    private static boolean leeBooleano(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().equalsIgnoreCase("s");
    }
}