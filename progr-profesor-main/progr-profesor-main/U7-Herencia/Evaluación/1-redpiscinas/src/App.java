import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {

        // Scanner y red se crean en main y se pasan como parámetros
        Scanner scanner = new Scanner(System.in);
        RedPiscinas redPiscinas = new RedPiscinas("AquaMunicipal");

        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {
                case 1 -> registraPiscinaCubierta(scanner, redPiscinas);
                case 2 -> registraPiscinaAlAireLibre(scanner, redPiscinas);
                case 3 -> registraPiscinaOlimpica(scanner, redPiscinas);
                case 4 -> listaPiscinas(redPiscinas);
                case 5 -> buscaPiscina(scanner, redPiscinas);
                case 6 -> registraAbonado(scanner, redPiscinas);
                case 7 -> listaAbonados(scanner, redPiscinas);
                case 8 -> consultaRecaudacionPiscina(scanner, redPiscinas);
                case 9 -> consultaRecaudacionTotal(redPiscinas);
                case 0 -> System.out.println("Hasta pronto.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    // Muestra el menú principal
    private static void mostrarMenu() {
        System.out.println("\n=== RED DE PISCINAS MUNICIPALES ===");
        System.out.println("1. Registrar piscina cubierta");
        System.out.println("2. Registrar piscina al aire libre");
        System.out.println("3. Registrar piscina olímpica");
        System.out.println("4. Listar todas las piscinas");
        System.out.println("5. Buscar piscina por nombre");
        System.out.println("6. Registrar abonado en una piscina");
        System.out.println("7. Listar abonados de una piscina");
        System.out.println("8. Consultar recaudación mensual de una piscina");
        System.out.println("9. Consultar recaudación total de la red");
        System.out.println("0. Salir");
    }

    // Registra una piscina cubierta en la red
    private static void registraPiscinaCubierta(Scanner scanner,
            RedPiscinas redPiscinas) {
        System.out.println("\n-- Registrar piscina cubierta --");
        String nombre = leeTexto(scanner, "Nombre: ");
        String direccion = leeTexto(scanner, "Dirección: ");
        String telefono = leeTexto(scanner, "Teléfono: ");
        int aforo = leeEnteroLimpiaBuffer(scanner, "Aforo máximo: ");
        redPiscinas.agregaPiscinaCubierta(nombre, direccion, telefono, aforo);
        System.out.println("Piscina cubierta registrada correctamente.");
    }

    // Registra una piscina al aire libre en la red
    private static void registraPiscinaAlAireLibre(Scanner scanner,
            RedPiscinas redPiscinas) {
        System.out.println("\n-- Registrar piscina al aire libre --");
        String nombre = leeTexto(scanner, "Nombre: ");
        String direccion = leeTexto(scanner, "Dirección: ");
        String telefono = leeTexto(scanner, "Teléfono: ");
        int aforo = leeEnteroLimpiaBuffer(scanner, "Aforo máximo: ");
        int plazasTemporada = leeEnteroLimpiaBuffer(scanner, "Plazas de temporada: ");
        redPiscinas.agregaPiscinaAlAireLibre(nombre, direccion, telefono,
                aforo, plazasTemporada);
        System.out.println("Piscina al aire libre registrada correctamente.");
    }

    // Registra una piscina olímpica en la red
    private static void registraPiscinaOlimpica(Scanner scanner,
            RedPiscinas redPiscinas) {
        System.out.println("\n-- Registrar piscina olímpica --");
        String nombre = leeTexto(scanner, "Nombre: ");
        String direccion = leeTexto(scanner, "Dirección: ");
        String telefono = leeTexto(scanner, "Teléfono: ");
        int aforo = leeEnteroLimpiaBuffer(scanner, "Aforo máximo: ");
        redPiscinas.agregaPiscinaOlimpica(nombre, direccion, telefono, aforo);
        System.out.println("Piscina olímpica registrada correctamente.");
    }

    // Lista todas las piscinas de la red
    private static void listaPiscinas(RedPiscinas redPiscinas) {
        System.out.println("\n-- Listar piscinas --");
        System.out.println(redPiscinas.muestraPiscinas());
    }

    // Busca una piscina por nombre y muestra su descripción.
    // Comprobación previa en App antes de llamar al método.
    private static void buscaPiscina(Scanner scanner,
            RedPiscinas redPiscinas) throws Exception {
        System.out.println("\n-- Buscar piscina --");
        String nombre = leeTexto(scanner, "Nombre de la piscina: ");
        if (!redPiscinas.existePiscina(nombre)) {
            System.out.println(String.format(
                    "La piscina %s no existe en la red.", nombre));
        } else {
            System.out.println(redPiscinas.descripcionPiscina(nombre));
        }
    }

    // Registra un abonado en una piscina.
    // Comprobación previa en App antes de llamar al método.
    private static void registraAbonado(Scanner scanner,
            RedPiscinas redPiscinas) throws Exception {
        System.out.println("\n-- Registrar abonado --");
        String nombrePiscina = leeTexto(scanner, "Nombre de la piscina: ");
        if (!redPiscinas.existePiscina(nombrePiscina)) {
            System.out.println(String.format(
                    "La piscina %s no existe en la red.", nombrePiscina));
        } else if (!redPiscinas.piscinaAdmiteAbonados(nombrePiscina)) {
            System.out.println(String.format(
                    "La piscina %s no admite más abonados.", nombrePiscina));
        } else {
            String numeroAbono = leeTexto(scanner, "Número de abono: ");
            if (redPiscinas.existeAbonadoEnPiscina(nombrePiscina, numeroAbono)) {
                System.out.println(String.format(
                        "El abonado con número %s ya está registrado en esta piscina.",
                        numeroAbono));
            } else {
                String nombre = leeTexto(scanner, "Nombre: ");
                String apellidos = leeTexto(scanner, "Apellidos: ");
                String fechaAlta = leeTexto(scanner, "Fecha de alta: ");
                boolean tieneClases = leeBooleano(scanner,
                        "¿Tiene servicio de clases dirigidas? (s/n): ");
                redPiscinas.registraAbonadoEnPiscina(nombrePiscina, numeroAbono,
                        nombre, apellidos, fechaAlta, tieneClases);
                System.out.println("Abonado registrado correctamente.");
            }
        }
    }

    // Lista los abonados de una piscina.
    // Comprobación previa en App antes de llamar al método.
    private static void listaAbonados(Scanner scanner,
            RedPiscinas redPiscinas) throws Exception {
        System.out.println("\n-- Listar abonados --");
        String nombre = leeTexto(scanner, "Nombre de la piscina: ");
        if (!redPiscinas.existePiscina(nombre)) {
            System.out.println(String.format(
                    "La piscina %s no existe en la red.", nombre));
        } else {
            System.out.println(redPiscinas.muestraAbonadosDePiscina(nombre));
        }
    }

    // Consulta la recaudación mensual de una piscina.
    // Comprobación previa en App antes de llamar al método.
    private static void consultaRecaudacionPiscina(Scanner scanner,
            RedPiscinas redPiscinas) throws Exception {
        System.out.println("\n-- Consultar recaudación mensual --");
        String nombre = leeTexto(scanner, "Nombre de la piscina: ");
        if (!redPiscinas.existePiscina(nombre)) {
            System.out.println(String.format(
                    "La piscina %s no existe en la red.", nombre));
        } else {
            System.out.println(redPiscinas.consultaRecaudacionDePiscina(nombre));
        }
    }

    // Consulta la recaudación total de la red
    private static void consultaRecaudacionTotal(RedPiscinas redPiscinas) {
        System.out.println("\n-- Consultar recaudación total --");
        System.out.println(redPiscinas.consultaRecaudacionTotal());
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