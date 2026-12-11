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
        System.out.println("PANADERÍA");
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
        distribuidora.inicializar(listaConductores(), listaProductos());
    }

    private static List<Conductor> listaConductores() {
        List<Conductor> conductores = new ArrayList<>();
        conductores.add(new Conductor(1, "Arturo"));
        conductores.add(new Conductor(2, "Paco"));
        conductores.add(new Conductor(3, "Marta"));
        conductores.add(new Conductor(4, "Loli"));
        conductores.add(new Conductor(5, "Juan"));
        return conductores;
    }

    private static List<Producto> listaProductos() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("A1", "Cocacola", 12, 20));
        productos.add(new Producto("B2", "Cerveza", 5, 30));
        productos.add(new Producto("C3", "Agua", 20, 32));
        productos.add(new Producto("D4", "Vino", 3, 10));
        productos.add(new Producto("E5", "Fanta", 30, 45));
        productos.add(new Producto("F6", "Batido", 15, 24));
        productos.add(new Producto("G7", "Leche", 2, 8));
        productos.add(new Producto("H8", "Licor", 4, 14));
        return productos;
    }

    private static void altaDeRepartoPendiente(Scanner scanner, Distribuidora distribuidora) {
        System.out.print("Introduzca el código de producto... ");
        String codigoProducto = scanner.nextLine();
        Producto producto = distribuidora.buscarProductoPorCodigo();
        if (producto == null) {
            // Producto no encontrado
            System.out.println("ERROR: Producto no encontrado.");
        } else {
            distribuidora.nuevoRepartoPendiente(producto);
            System.out.println("OK: Nuevo reparto pendiente creado satisfactoriamente.");
        }
    }

    private static void altaDeRepartoPendientePrioritario(Scanner scanner, Distribuidora distribuidora) {
        // Implementar
        System.out.print("Introduzca el código de producto... ");
        String codigoProducto = scanner.nextLine();
        Producto producto = distribuidora.buscarProductoPorCodigo();
        if (producto == null) {
            // Producto no encontrado
            System.out.println("ERROR: Producto no encontrado.");
        } else {
            distribuidora.nuevoRepartoPendiente(producto);
            System.out.println("OK: Nuevo reparto pendiente prioritario creado satisfactoriamente.");
        }
    }

    private static void altaDeRepartoEnTransito(Scanner scanner, Distribuidora distribuidora) {
        // Implementar
        System.out.print("Introduzca el código de conductor... ");
        int codigoConductor = scanner.nextInt();
        scanner.nextLine();
        Conductor conductor = distribuidora.buscaConductorActivoLibrePorCodigo();
        if (conductor == null) {
            // Producto no encontrado
            System.out.println("ERROR: Conductor no encontrado.");
        } else {
            System.out.print("Introduzca la hora prevista de llegada... ");
            int horaPrevistaLlegada = scanner.nextInt();
            scanner.nextLine();
            distribuidora.nuevoRepartoEnTransito(conductor, horaPrevistaLlegada);
            System.out.println("OK: Nuevo reparto pendiente prioritario creado satisfactoriamente.");
        }
    }

    private static void altaDeRepartoFinalizado(Scanner scanner, Distribuidora distribuidora) {
        // Implementar
    }

    private static void descansoPorBuenRendimiento(Distribuidora distribuidora) {
        // Implementar
    }

    private static void informacionCompletaDelSistema(Distribuidora distribuidora) {
        // Implementar
    }
}
