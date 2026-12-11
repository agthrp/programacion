import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Número total de plazas
        final int TOTAL_PLAZAS = 10;

        // Arrays necesarios para almacenar toda la información
        // Los arrays de cadenas se inicializan para evitar el nulo
        String[] matriculas = creaAndInicializa(TOTAL_PLAZAS);
        String[] marcas = creaAndInicializa(TOTAL_PLAZAS);
        String[] colores = creaAndInicializa(TOTAL_PLAZAS);
        boolean[] tarjetasDecuento = new boolean[TOTAL_PLAZAS];
        int[] horasEntrada = new int[TOTAL_PLAZAS];

        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int opcion;
        do {
            opcion = menu(scanner);
            switch (opcion) {
                case 1:
                    entradaVehiculo(scanner, matriculas, marcas, colores, tarjetasDecuento, horasEntrada);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    estadoParking(matriculas, marcas, colores, tarjetasDecuento, horasEntrada);
                    break;
                default:
                    // Mensaje de error
                    break;
            }
        } while (opcion > 0);
    }

    private static void entradaVehiculo(Scanner scanner, String[] matriculas, String[] marcas,
            String[] colores, boolean[] tarjetasDescuento, int[] horasEntrada) {

        // Se comprueba si hay plazas libres                
        if (hayPlazasLibres(matriculas)) {
            // Solicita la matrícula
            System.out.print("Introduzca la matrícula... ");
            String matricula = scanner.nextLine();

            // Comprobar si la matrícula ya está en el parking
            boolean encontrado = buscaMatricula(matricula, matriculas);

            if (encontrado) {
                // La matrícula ya está registrada
                System.out.println("La matrícula ya está registrada en el parking.");
            } else {
                // Solicita el resto de datos
                System.out.print("Introduzca la marca... ");
                String marca = scanner.nextLine();
                System.out.print("Introduzca el color... ");
                String color = scanner.nextLine();
                System.out.print("¿Tiene tarjeta de descuento? 1: Sí - 2: No... ");
                boolean tarjetaDescuento = scanner.nextInt() == 1;
                System.out.print("Introduzca la hora de entrada... ");
                int horaEntrada = scanner.nextInt();

                // Muestra las plazas libres
                muestraPlazasLibres(matriculas);

                // Solicita el número de plaza
                System.out.print("Introduzca qué número de plaza desea... ");
                int plazaElegida = scanner.nextInt();

                if (matriculas[plazaElegida - 1].equals("")) {
                    // La plaza está disponible
                    matriculas[plazaElegida - 1] = matricula;
                    marcas[plazaElegida - 1] = marca;
                    colores[plazaElegida - 1] = color;
                    tarjetasDescuento[plazaElegida - 1] = tarjetaDescuento;
                    horasEntrada[plazaElegida - 1] = horaEntrada;
                    System.out.println("Se ha registrado el vehículo en el parking.");
                } else {
                    System.out.println("La plaza indicada ya está ocupada.");
                }
            }
        } else {
            System.out.println("El parking está lleno.");
        }
    }

    private static void estadoParking(String[] matriculas, String[] marcas,
            String[] colores, boolean[] tarjetasDescuento, int[] horasEntrada) {
        int numeroPlazasLibres = 0;
        for (int i = 0; i < matriculas.length; i++) {
            if (matriculas[i].equals("")) {
                // Libre
                numeroPlazasLibres++;
            } else {
                // Ocupada
                String linea = String.format("Plaza: %d - Matrícula %s", i + 1, matriculas[i]);
                System.out.println(linea);
            }
        }
        System.out.println(numeroPlazasLibres + " plazas libres.");
    }

    private static boolean hayPlazasLibres(String[] matriculas) {
        boolean encontrado = false;
        int i = 0;
        while (i < matriculas.length && !encontrado) {
            if (matriculas[i].equals("")) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return encontrado;
    }

    private static boolean buscaMatricula(String matricula, String[] matriculas) {
        boolean encontrado = false;
        int i = 0;
        while (i < matriculas.length && !encontrado) {
            if (matriculas[i].equals(matricula)) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return encontrado;
    }

    private static void muestraPlazasLibres(String[] matriculas) {
        for (int i = 0; i < matriculas.length; i++) {
            if (matriculas[i].equals("")) {
                System.out.print(i + 1 + " ");
            }
        }
    }

    private static String[] creaAndInicializa(int total) {
        String[] datos = new String[total];
        for (int i = 0; i < datos.length; i++) {
            datos[i] = "";
        }
        return datos;
    }

    /**
     * Muestra el menú y recoge la opción seleccionada por el usuario.
     * 
     * @param scanner Escáner para lectura desde teclado.
     * @return Opción seleccionada.
     */
    private static int menu(java.util.Scanner scanner) {
        System.out.println("PARKING");
        System.out.println("1. Entrada de vehículo");
        System.out.println("2. Salida de vehículo");
        System.out.println("3. Búsqueda de vehículo por matrícula");
        System.out.println("4. Búsqueda de vehículo por marca y/o color");
        System.out.println("5. Estado del parking");
        System.out.println("0. Salir");
        System.out.print("Introduzca una opción... ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

}
