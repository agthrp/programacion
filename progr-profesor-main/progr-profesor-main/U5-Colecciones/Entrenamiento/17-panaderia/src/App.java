/*
 * Un familiar nos ha pedido encarecidamente que le implementemos
un aplicativo para la gestión de su panadería. En este primer prototipo sólo
contemplaremos el nombre del producto, su precio unitario, las unidades vendidas y
las unidades disponibles. Inicialmente el catálogo de productos estará vacío siempre
tendrá un tamaño de 5.
Las opciones que debe contemplar el aplicativo son las siguientes:
● Añadir producto. Se introducirá el nombre del nuevo producto, su precio
unitario y el total de unidades disponibles. Si el producto ya existe no podrá
ser añadido de nuevo. Siempre se imprimirá un mensaje con el resultado.
● Registrar venta. Se solicitará un producto y un número de unidades,
verificando si la venta es posible (el producto existe y hay unidades de ese
producto). Siempre se imprimirá un mensaje con el resultado.
● Reponer producto. Se solicitará un producto y el número de unidades
repuestas, comprobando que el producto existe y quedan menos de 5
unidades en ese momento. Siempre se imprimirá un mensaje con el
resultado.
● Actualizar precio. Se solicitará un producto y se indicará el nuevo precio. Si el
producto no existe o ya se ha vendido alguna unidad entonces se denegará
la operación. Siempre se imprimirá un mensaje con el resultado.
● Mostrar informe. Se imprimirá por pantalla toda la información disponible,
incluido el total facturado.
● Salir. Finaliza el aplicativo con un mensaje de despedida.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Empezamos a utilizar constantes
        final int TAMAÑO_CATALOGO = 5;

        // Creamos los arrays para almacenar la información indicada
        // Los nombres los inicializamos para evitar los valores null
        String[] nombres = inicializaProductos(TAMAÑO_CATALOGO);
        float[] preciosUnitarios = new float[TAMAÑO_CATALOGO];
        int[] unidadesVendidas = new int[TAMAÑO_CATALOGO];
        int[] unidadesDisponibles = new int[TAMAÑO_CATALOGO];

        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int opcion;
        do {
            opcion = menu(scanner);
            switch (opcion) {
                case 1:
                    // Añadir producto
                    añadirProducto(scanner, nombres, preciosUnitarios, unidadesVendidas, unidadesDisponibles);
                    break;
                case 2:
                    // Registrar venta
                    registrarVenta(scanner, nombres, preciosUnitarios, unidadesVendidas, unidadesDisponibles);
                    break;
                case 3:
                    // Reponer producto
                    reponerProducto(scanner, nombres, preciosUnitarios, unidadesVendidas, unidadesDisponibles);
                    break;
                case 4:
                    // Actualizar precio
                    actualizarPrecio(scanner, nombres, preciosUnitarios, unidadesVendidas, unidadesDisponibles);
                    break;
                case 5:
                    // Mostrar informe
                    mostrarInforme(nombres, preciosUnitarios, unidadesVendidas, unidadesDisponibles);
                    break;
                default:
                    // Mensaje de error
                    break;
            }
        } while (opcion > 0);
    }

    /**
     * Crea un array para los nombres de los productos con "" por defecto.
     * 
     * @param tamañoCatalog Tamaño del array.
     * @return Array inicializado a "".
     */
    private static String[] inicializaProductos(int tamañoCatalog) {
        String[] nombres = new String[tamañoCatalog];
        for (int i = 0; i < tamañoCatalog; i++) {
            nombres[i] = "";
        }
        return nombres;
    }

    /**
     * Muestra el menú y recoge la opción seleccionada por el usuario.
     * 
     * @param scanner Escáner para lectura desde teclado.
     * @return Opción seleccionada.
     */
    private static int menu(java.util.Scanner scanner) {
        System.out.println("PANADERÍA");
        System.out.println("1. Añadir producto");
        System.out.println("2. Registrar venta");
        System.out.println("3. Reponer producto");
        System.out.println("4. Actualizar precio");
        System.out.println("5. Mostrar informe");
        System.out.println("0. Salir");
        System.out.print("Introduzca una opción... ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    /**
     * Gestiona la opción para añadir producto.
     * 
     * @param scanner             Escáner para lectura desde teclado.
     * @param nombres             Nombres de productos.
     * @param preciosUnitarios    Precios unitarios de productos.
     * @param unidadesVendidas    Unidades vendidas de productos.
     * @param unidadesDisponibles Unidades disponibles de productos.
     */
    private static void añadirProducto(java.util.Scanner scanner, String[] nombres, float[] preciosUnitarios,
            int[] unidadesVendidas, int[] unidadesDisponibles) {
        // Solicitamos la información al usuario
        System.out.print("Nombre del producto... ");
        String nombre = scanner.nextLine();
        System.out.print("Precio unitario del producto... ");
        float precioUnitario = scanner.nextFloat();
        System.out.print("Unidades disponibles del producto... ");
        int unidades = scanner.nextInt();

        // Limpiamos buffer de teclado
        scanner.nextLine();

        if (buscaNombre(nombre, nombres)) {
            // El nombre de producto ya existe
            System.out.println("ERROR: el producto ya existe.");
        } else {
            int posicionLibre = buscaPosicionLibre(nombres);
            if (posicionLibre == nombres.length) {
                // No hay posiciones libres
                System.out.println("ERROR: no hay posiciones libres en el catálogo.");
            } else {
                nombres[posicionLibre] = nombre;
                preciosUnitarios[posicionLibre] = precioUnitario;
                unidadesVendidas[posicionLibre] = 0;
                unidadesDisponibles[posicionLibre] = unidades;
                System.out.println("OK: producto añadido satisfactoriamente.");
            }
        }
    }

    /**
     * Gestiona la opción de registrar venta.
     * 
     * @param scanner             Escáner para lectura desde teclado.
     * @param nombres             Nombres de productos.
     * @param preciosUnitarios    Precios unitarios de productos.
     * @param unidadesVendidas    Unidades vendidas de productos.
     * @param unidadesDisponibles Unidades disponibles de productos.
     */
    private static void registrarVenta(java.util.Scanner scanner, String[] nombres, float[] preciosUnitarios,
            int[] unidadesVendidas, int[] unidadesDisponibles) {
        // Solicitamos la información al usuario
        System.out.print("Nombre del producto... ");
        String nombre = scanner.nextLine();
        System.out.print("Unidades para vender... ");
        int unidades = scanner.nextInt();

        int posicion = buscaNombreParaPosicion(nombre, nombres);

        if (posicion < nombres.length) {
            // El nombre de producto ya existe
            if (unidadesDisponibles[posicion] >= unidades) {
                unidadesDisponibles[posicion] -= unidades;
                unidadesVendidas[posicion] += unidades;
                System.out.println("OK: producto vendido satisfactoriamente.");
            } else {
                System.out.println("ERROR: no hay suficientes unidades disponibles.");
            }
        } else {
            // El nombre de producto no existe
            System.out.println("ERROR: el producto no existe.");
        }
    }

    /**
     * Gestiona la opción de reponer producto.
     * 
     * @param scanner             Escáner para lectura desde teclado.
     * @param nombres             Nombres de productos.
     * @param preciosUnitarios    Precios unitarios de productos.
     * @param unidadesVendidas    Unidades vendidas de productos.
     * @param unidadesDisponibles Unidades disponibles de productos.
     */
    private static void reponerProducto(java.util.Scanner scanner, String[] nombres, float[] preciosUnitarios,
            int[] unidadesVendidas, int[] unidadesDisponibles) {
        // Solicitamos la información al usuario
        System.out.print("Nombre del producto... ");
        String nombre = scanner.nextLine();
        System.out.print("Unidades a reponer... ");
        int unidades = scanner.nextInt();

        int posicion = buscaNombreParaPosicion(nombre, nombres);

        if (posicion < nombres.length) {
            // El nombre de producto ya existe
            if (unidadesDisponibles[posicion] < 5) {
                unidadesDisponibles[posicion] += unidades;
                System.out.println("OK: producto repuesto satisfactoriamente.");
            } else {
                System.out.println("ERROR: hay demasiadas unidades disponibles.");
            }
        } else {
            // El nombre de producto no existe
            System.out.println("ERROR: el producto no existe.");
        }
    }

    /**
     * Gestiona la opción de actualizar precio.
     * 
     * @param scanner             Escáner para lectura desde teclado.
     * @param nombres             Nombres de productos.
     * @param preciosUnitarios    Precios unitarios de productos.
     * @param unidadesVendidas    Unidades vendidas de productos.
     * @param unidadesDisponibles Unidades disponibles de productos.
     */
    private static void actualizarPrecio(java.util.Scanner scanner, String[] nombres, float[] preciosUnitarios,
            int[] unidadesVendidas, int[] unidadesDisponibles) {
        // Solicitamos la información al usuario
        System.out.print("Nombre del producto... ");
        String nombre = scanner.nextLine();
        System.out.print("Precio a actualizar... ");
        float precioUnitario = scanner.nextFloat();

        int posicion = buscaNombreParaPosicion(nombre, nombres);

        if (posicion < nombres.length) {
            // El nombre de producto ya existe
            if (unidadesVendidas[posicion] == 0) {
                preciosUnitarios[posicion] = precioUnitario;
                System.out.println("OK: precio actualizado satisfactoriamente.");
            } else {
                System.out.println("ERROR: ya se han vendido unidades del producto.");
            }
        } else {
            // El nombre de producto ya existe
            System.out.println("ERROR: el producto no existe.");
        }
    }

    /**
     * Gestiona la opción de mostrar informe.
     * 
     * @param nombres             Nombres de productos.
     * @param preciosUnitarios    Precios unitarios de productos.
     * @param unidadesVendidas    Unidades vendidas de productos.
     * @param unidadesDisponibles Unidades disponibles de productos.
     */
    private static void mostrarInforme(String[] nombres, float[] preciosUnitarios,
            int[] unidadesVendidas, int[] unidadesDisponibles) {

        System.out.println("PRODUCTO\tPRECIO/U\tVENTAS\tDISPONIBLES");
        for (int i = 0; i < nombres.length; i++) {
            if (!nombres[i].equals("")) {
                System.out.println(nombres[i] + "\t" + preciosUnitarios[i] + "\t" + unidadesVendidas[i] + "\t"
                        + unidadesDisponibles[i]);
            }
        }
        System.out.println("TOTAL FACTURADO: " + calculaTotalFacturado(preciosUnitarios, unidadesVendidas));
    }

    /**
     * Calcula el total facturado.
     * 
     * @param preciosUnitarios Precios unitarios de los productos.
     * @param unidadesVendidas Unidades vendidas de los productos.
     * @return Total facturado.
     */
    private static float calculaTotalFacturado(float[] preciosUnitarios, int[] unidadesVendidas) {
        float totalFacturado = 0;
        for (int i = 0; i < preciosUnitarios.length; i++) {
            totalFacturado += preciosUnitarios[i] * unidadesVendidas[i];
        }
        return totalFacturado;
    }

    /**
     * Comprueba si un producto ya existe.
     * 
     * @param nombre  Nombre de producto.
     * @param nombres Nombres de todos los productos.
     * @return Verdadero si el nombre de producto ya existe. Falso en caso
     *         contrario.
     */
    private static boolean buscaNombre(String nombre, String[] nombres) {
        boolean encontrado = false;
        int i = 0;
        while (i < nombres.length && !encontrado) {
            if (nombres[i].equals(nombre)) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return encontrado;
    }

    /**
     * Comprueba si un producto la existe.
     * 
     * @param nombre  Nombre del producto.
     * @param nombres Nombres de todos los productos.
     * @return La posición del producto si ya existe. El tamaño del array en caso
     *         contrario.
     */
    private static int buscaNombreParaPosicion(String nombre, String[] nombres) {
        boolean encontrado = false;
        int i = 0;
        while (i < nombres.length && !encontrado) {
            if (nombres[i].equals(nombre)) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return i;
    }

    /**
     * Busca la primera posición libre.
     * 
     * @param nombres Nombres de productos.
     * @return Primera posición libre.
     */
    private static int buscaPosicionLibre(String[] nombres) {
        boolean encontrado = false;
        int i = 0;
        while (i < nombres.length && !encontrado) {
            if (nombres[i].equals("")) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return i;
    }
}
