import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {

        // Scanner y flota se crean en main y se pasan como parámetros
        Scanner scanner = new Scanner(System.in);
        FlotaAlquiler flota = new FlotaAlquiler("AutoRent");

        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {
                case 1 -> añadeTurismo(scanner, flota);
                case 2 -> añadeFurgoneta(scanner, flota);
                case 3 -> añadeMoto(scanner, flota);
                case 4 -> listaVehiculos(flota);
                case 5 -> listaVehiculosDisponibles(flota);
                case 6 -> alquilaVehiculo(scanner, flota);
                case 7 -> devuelveVehiculo(scanner, flota);
                case 8 -> consultaPrecioPorDia(scanner, flota);
                case 9 -> consultaFacturacionTotal(flota);
                case 0 -> System.out.println("Hasta pronto.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    // Muestra el menú principal
    private static void mostrarMenu() {
        System.out.println("\n=== GESTIÓN DE FLOTA DE ALQUILER ===");
        System.out.println("1. Añadir turismo");
        System.out.println("2. Añadir furgoneta");
        System.out.println("3. Añadir moto");
        System.out.println("4. Listar todos los vehículos");
        System.out.println("5. Listar vehículos disponibles");
        System.out.println("6. Alquilar vehículo");
        System.out.println("7. Devolver vehículo");
        System.out.println("8. Consultar precio de alquiler por día");
        System.out.println("9. Consultar facturación total de la flota");
        System.out.println("0. Salir");
    }

    // Añade un turismo a la flota
    private static void añadeTurismo(Scanner scanner, FlotaAlquiler flota) {
        System.out.println("\n-- Añadir turismo --");
        String matricula = leeTexto(scanner, "Matrícula: ");
        String marca = leeTexto(scanner, "Marca: ");
        String modelo = leeTexto(scanner, "Modelo: ");
        System.out.print("Kilómetros actuales: ");
        int kilometros = scanner.nextInt();
        scanner.nextLine();
        flota.agregaTurismo(matricula, marca, modelo, kilometros);
        System.out.println("Turismo añadido correctamente.");
    }

    // Añade una furgoneta a la flota
    private static void añadeFurgoneta(Scanner scanner, FlotaAlquiler flota) {
        System.out.println("\n-- Añadir furgoneta --");
        String matricula = leeTexto(scanner, "Matrícula: ");
        String marca = leeTexto(scanner, "Marca: ");
        String modelo = leeTexto(scanner, "Modelo: ");
        System.out.print("Kilómetros actuales: ");
        int kilometros = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Carga máxima (t): ");
        double cargaMaxima = scanner.nextDouble();
        scanner.nextLine();
        flota.agregaFurgoneta(matricula, marca, modelo, kilometros, cargaMaxima);
        System.out.println("Furgoneta añadida correctamente.");
    }

    // Añade una moto a la flota
    private static void añadeMoto(Scanner scanner, FlotaAlquiler flota) {
        System.out.println("\n-- Añadir moto --");
        String matricula = leeTexto(scanner, "Matrícula: ");
        String marca = leeTexto(scanner, "Marca: ");
        String modelo = leeTexto(scanner, "Modelo: ");
        System.out.print("Kilómetros actuales: ");
        int kilometros = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Cilindrada (cc): ");
        int cilindrada = scanner.nextInt();
        scanner.nextLine();
        flota.agregaMoto(matricula, marca, modelo, kilometros, cilindrada);
        System.out.println("Moto añadida correctamente.");
    }

    // Lista todos los vehículos de la flota
    private static void listaVehiculos(FlotaAlquiler flota) {
        System.out.println("\n-- Listar vehículos --");
        System.out.println(flota.muestraVehiculos());
    }

    // Lista los vehículos disponibles
    private static void listaVehiculosDisponibles(FlotaAlquiler flota) {
        System.out.println("\n-- Vehículos disponibles --");
        System.out.println(flota.muestraVehiculosDisponibles());
    }

    // Alquila un vehículo a un cliente.
    // Comprobación previa en App antes de llamar al método.
    private static void alquilaVehiculo(Scanner scanner,
            FlotaAlquiler flota) throws Exception {
        System.out.println("\n-- Alquilar vehículo --");
        String matricula = leeTexto(scanner, "Matrícula del vehículo: ");
        if (!flota.existeVehiculo(matricula)) {
            System.out.println("El vehículo con matrícula " + matricula +
                    " no existe en la flota.");
        } else if (!flota.vehiculoDisponible(matricula)) {
            System.out.println("El vehículo con matrícula " + matricula +
                    " ya está alquilado.");
        } else {
            String dni = leeTexto(scanner, "DNI del cliente: ");
            String nombre = leeTexto(scanner, "Nombre: ");
            String apellidos = leeTexto(scanner, "Apellidos: ");
            String numeroCarne = leeTexto(scanner, "Número de carné: ");
            flota.alquilaVehiculo(matricula, dni, nombre, apellidos, numeroCarne);
            System.out.println("Vehículo alquilado correctamente.");
        }
    }

    // Devuelve un vehículo actualizando los kilómetros.
    // Comprobación previa en App antes de llamar al método.
    private static void devuelveVehiculo(Scanner scanner,
            FlotaAlquiler flota) throws Exception {
        System.out.println("\n-- Devolver vehículo --");
        String matricula = leeTexto(scanner, "Matrícula del vehículo: ");
        if (!flota.existeVehiculo(matricula)) {
            System.out.println("El vehículo con matrícula " + matricula +
                    " no existe en la flota.");
        } else if (flota.vehiculoDisponible(matricula)) {
            System.out.println("El vehículo con matrícula " + matricula +
                    " no está alquilado.");
        } else {
            System.out.print("Kilómetros actuales: ");
            int kilometrosNuevos = scanner.nextInt();
            scanner.nextLine();
            flota.devuelveVehiculo(matricula, kilometrosNuevos);
            System.out.println("Vehículo devuelto correctamente.");
        }
    }

    // Consulta el precio de alquiler por día de un vehículo.
    // Comprobación previa en App antes de llamar al método.
    private static void consultaPrecioPorDia(Scanner scanner,
            FlotaAlquiler flota) throws Exception {
        System.out.println("\n-- Consultar precio por día --");
        String matricula = leeTexto(scanner, "Matrícula del vehículo: ");
        if (!flota.existeVehiculo(matricula)) {
            System.out.println("El vehículo con matrícula " + matricula +
                    " no existe en la flota.");
        } else {
            System.out.println(flota.consultaPrecioPorDia(matricula));
        }
    }

    // Consulta la facturación total de la flota
    private static void consultaFacturacionTotal(FlotaAlquiler flota) {
        System.out.println("\n-- Consultar facturación total --");
        System.out.println(flota.consultaFacturacionTotal());
    }

    // Lee una cadena de texto por consola
    private static String leeTexto(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
}