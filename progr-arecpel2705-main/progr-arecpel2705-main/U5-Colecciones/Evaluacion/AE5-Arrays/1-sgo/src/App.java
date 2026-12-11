import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // COMPLETAR
        // Inicialización de estructuras de datos.
        int[] maximoOcupaciones = new int[5];

        String[] codigoHabitacion = codigos();
        String[] descipcionHabitacion = descripciones();
        double[] precioActual = precios();
        boolean[] ocupadoHabitacion = new boolean[5];
        int[] descuentoActual = new int[5];

        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int opcion;
        do {
            opcion = menu(scanner);
            switch (opcion) {
                case 1:
                    // COMPLETAR
                    // Búsquedad de habitación por código
                    busquedaHabitacionCodigo(scanner, codigoHabitacion);
                    break;
                case 2:
                    // COMPLETAR
                    // Búsqueda de ocupación por DNI
                    busquedaHabitacionDNI(scanner, maximoOcupaciones, opcion);
                    break;
                case 3:
                    // COMPLETAR
                    // Modificación de descripción
                    modificacionDescripcion(scanner, codigoHabitacion, descipcionHabitacion);
                    break;
                case 4:
                    // COMPLETAR
                    // Modificación de precio
                    modificacionPrecio(scanner, codigoHabitacion, precioActual);
                    break;
                case 5:
                    // COMPLETAR
                    // Ocupación
                    ocupacion(scanner, codigoHabitacion, descipcionHabitacion, ocupadoHabitacion, descuentoActual);
                    break;
                case 6:
                    // COMPLETAR
                    // Estado actual del sistema
                    estadoActual(codigoHabitacion, codigoHabitacion, null, ocupadoHabitacion, descipcionHabitacion,
                            descuentoActual);
                default:
                    // COMPLETAR
                    // Mensaje de error
                    break;
            }
        } while (opcion > 0);
    }

    // iniciaizar el codigo de habitaciones
    private static String[] codigos() {
        String[] codigo = new String[5];
        codigo[0] = "NOR";
        codigo[1] = "DOB";
        codigo[2] = "TRI";
        codigo[3] = "SUI";
        codigo[4] = "DEL";
        return codigo;
    }

    // inicializar las descripciones
    private static String[] descripciones() {
        String[] descripcion = new String[5];
        descripcion[0] = "Normal";
        descripcion[1] = "Doble";
        descripcion[2] = "Triple";
        descripcion[3] = "Suite";
        descripcion[4] = "Deluxe";
        return descripcion;
    }

    // inicializar los precios
    private static double[] precios() {
        double[] precio = new double[5];
        precio[0] = 130;
        precio[1] = 260;
        precio[2] = 320;
        precio[3] = 490;
        precio[4] = 660;
        return precio;
    }

    // el menu
    private static int menu(Scanner scanner) {
        // COMPLETAR
        System.out.println("---MENU---");
        System.out.println("1. Búsqueda de habitación por código");
        System.out.println("2. Búsqueda de ocupación por DNI");
        System.out.println("3. Modificación de descripción");
        System.out.println("4. Modificación de precio");
        System.out.println("5. Ocupación");
        System.out.println("6. Estado actual del sistema");
        System.out.print("Introduzca su opción...");
        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    // busqueda de habitacion por codigo
    private static boolean busquedaHabitacionCodigo(Scanner sc, String codigo[]) {
        System.out.print("Introduzca el codigo de la habitación...");
        String codigoUsu = sc.nextLine();
        sc.nextLine();

        boolean encontrado = false;
        int i = 0;
        while (i < codigo.length && !encontrado) {
            if (codigo[i] == codigoUsu) {
                encontrado = true;
                System.out.println("Habitación disponible");
                estadoActual(codigo, codigo, null, null, codigo, null);
            } else {
                i++;
                System.out.println("Habitación NO existente");
            }
        }

        // infocompleta de la habitación
        estadoActual(codigo, codigo, null, null, codigo, null);

        return encontrado;
    }

    // busqueda de habitacion por dni
    private static boolean busquedaHabitacionDNI(Scanner sc, int[] numeroHabitacion, int DNI) {
        System.out.print("Introduzca su DNI...");
        DNI = sc.nextInt();
        sc.nextLine();

        // realizamos la búsqueda
        boolean encontrado = false;
        int i = 0;
        while (i < numeroHabitacion.length && !encontrado) {
            if (numeroHabitacion[i] == DNI) {
                encontrado = true;
                System.out.println("Habitación disponible");
            } else {
                i++;
                System.out.println("Habitación NO disponible");
            }
        }

        // info completa de la habitación
        estadoActual(null, null, null, null, null, numeroHabitacion);

        return encontrado;
    }

    // realizamos la modificación de la descripción
    private static String[] modificacionDescripcion(Scanner sc, String codigo[], String descripcion[]) {
        System.out.print("Introduzca el código de su habitación...");
        String codigoUsu = sc.nextLine();

        // buscar codigo
        boolean encontrado = false;
        int i = 0;
        while (i < codigo.length && !encontrado) {
            if (codigo[i] == codigoUsu) {
                encontrado = true;
                System.out.println("La descripcion actual es: " + descripcion);
                System.out.print("Añada la nueva descripción: ");
                String descripcionNueva = sc.nextLine();

            } else {
                i++;
                System.out.println("La habitación se encuentra ocupada o no existe");
            }
        }
        return descripcion;
    }

    // realizamos la modificacion deprecio
    private static void modificacionPrecio(Scanner sc, String codigo[], double precio[]) {
        System.out.print("Introduzca el código de su habitación...");
        String codigoUsu = sc.nextLine();

        // buscamos el codigo
        boolean encontrado = false;
        int i = 0;
        while (i < codigo.length && !encontrado) {
            if (codigo[i] == codigoUsu) {
                encontrado = true;
                System.out.println("El precio actual es: " + precio);
                System.out.print("Añada el nuevo precio: ");
                double precioNuevo = sc.nextDouble();
                sc.nextLine();

                if (precioNuevo > precio.length) {
                    System.out.println("No se puede exceder el doble del actual");
                } else {
                    // añadir precio al array
                }
            } else {
                i++;
                System.out.println("La habitación se encuentra ocupada o no existe");
            }
        }
    }

    // realizamos la ocupacion
    private static void ocupacion(Scanner sc, String[] codigo, String[] dni, boolean[] ocupacion, int[] descuento) {
        System.out.print("Introduzca su código de habitación...");
        String codigoUsu = sc.nextLine();

        // buscamos el codigo
        boolean encontrado = false;
        int i = 0;
        while (i < codigo.length && !encontrado) {
            if (codigo[i] == codigoUsu) {
                encontrado = true;
                System.out.println("La habitacion se encuentra disponible");

                // seguimos con lo que nos pide
                System.out.print("Ingrese su DNI...");
                String dniUsu = sc.nextLine();
                System.out.print("Ingrese el descuento a aplicar...");
                int descuentoUsu = sc.nextInt();
            } else {
                i++;
            }
        }
    }

    // mostramos el estado actual de lashabitaciones
    private static void estadoActual(String[] codigo, String[] descripcion, double[] precio,
            boolean[] ocupado, String[] dni, int[] descuento) {
        for (int i = 0; i < codigo.length; i++) {
            String linea = String.format("Código: %s - Descripción: %s - Precio: %s - Ocupado: %s - Descuento: %s",
                    codigo[i],
                    descripcion[i], precio[i], ocupado[i], descuento[i]);
            System.out.println(linea);
        }
    }

    // buscar solo el codigo
    private static String buscarCodigo(String codigoBuscar, String codigo[]) {
        boolean encontrado = false;
        int i = 0;
        while (i < codigo.length && !encontrado) {
            if (codigo[i] == codigoBuscar) {
                encontrado = true;
                System.out.println("La habitacion está disponible");
            } else {
                i++;
                System.out.println("La habitación se encuentra ocupada o no existe");
            }
        }
        return codigoBuscar;
    }

    /*
     * 
     * AYUDA PARA BÚSQUEDAS
     * 
     * boolean encontrado = false;
     * int i = 0;
     * while (i < array.length && !encontrado) {
     * if (array[i] == valor) {
     * encontrado = true;
     * } else {
     * i++;
     * }
     * }
     */
}