/*

Desde la gerencia de un centro comercial se han puesto en contacto con nosotros 
para implementar una pequeña aplicación que facilite la gestión de su parking. 
En esta primera prueba piloto de la aplicación el número de plazas será de 10 
(numeradas del 1 al 10), y se pretende que sea capaz de realizar las siguientes 
funciones:

Inicialización. Al iniciar el aplicativo se asume que el parking estará vacío. 
Además debe permitirse la opción de inicializar el parking.

Entrada de vehículo. Se solicitará la matrícula, marca y color del vehículo, 
así como si dispone de tarjeta descuento. Además de lo anterior, el sistema 
almacenará también la hora de entrada (sólo la hora, sin minutos). A continuación 
el sistema mostrará la lista de plazas disponibles, eligiendo el usuario la 
que prefiera y quedando registrado en el sistema. Si la matrícula ya 
existe en el parking o bien se ha indicado una plaza que no está disponible 
el vehículo no podrá acceder al parking, informando el sistema apropiadamente 
en cada caso.

Salida de vehículo. Se solicitará la matrícula del vehículo y la hora actual, mostrando por 
pantalla la información de dicho vehículo y el precio a pagar por el cliente de forma detallada, 
quedando a partir de ese momento la plaza disponible. Si la matrícula no existe o la hora 
es incorrecta (no está entre 0 y 23 o bien es menor que la hora de entrada) se informará con 
un mensaje apropiado para cada caso. El precio/hora asciende a 1,50€.

Búsqueda de vehículo por matrícula. Se solicitará la matrícula del vehículo y el sistema mostrará 
la información completa del mismo. Si no existe informará con el mensaje adecuado.

Búsqueda de vehículo por marca y/o color. En primer lugar el sistema preguntará si se desea buscar 
por marca, por color o por ambos, solicitando la información correspondiente en función de la opción 
seleccionada. Se mostrarán todos los vehículos (con su información completa) que cumplan las condiciones 
y si no hay ninguno informará con el mensaje adecuado.

Estado del parking. El sistema mostrará toda la información del parking, esto es, toda la información 
de todos los vehículos estacionados y del número de plazas disponibles.

*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Número total de plazas
        final int TOTAL_PLAZAS = 10;

        // arrays nuevos de plaza (la clase)
        Plaza[] plazas = new Plaza[TOTAL_PLAZAS];

        // QUITAMOS LO DE ABAJO CON LA CLASE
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
                    entradaVehiculo(scanner, plazas);
                    break;
                case 2:
                    salidaVehiculo(scanner, plazas);
                    break;
                case 3:
                    busquedaMatricula
                    break;
                case 4:
                    BusquedaMarcaColorplazas
                    break;
                case 5:
                    estadoParking(plazas);
                    break;
                default:
                    // Mensaje de error
                    break;
            }
        } while (opcion > 0);
    }

    private static void entradaVehiculo(Scanner scanner, Plaza[] plazas) {
        // Se comprueba si hay plazas libres
        if (hayPlazasLibres(plazas)) {
            // Solicita la matrícula
            System.out.print("Introduzca la matrícula... ");
            String matricula = scanner.nextLine();

            // Comprobar si la matrícula ya está en el parking
            int posicion = buscaMatricula2(matricula, plazas);

            if (posicion > plazas.length) {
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
                muestraPlazasLibres(plazas);

                // Solicita el número de plaza
                System.out.print("Introduzca qué número de plaza desea... ");
                int plazaElegida = scanner.nextInt();

                if (plazas[plazaElegida - 1] == null) {
                // if (matriculas[plazaElegida - 1].equals("")) {
                    Plaza nuevaPlaza = new Plaza(matricula, color, marca, tarjetaDescuento, horaEntrada);
                    plazas[plazaElegida - 1] = nuevaPlaza;
                    System.out.println("Se ha registrado el vehículo en el parking.");
                } else {
                    System.out.println("La plaza indicada ya está ocupada.");
                }
            }
        } else {
            System.out.println("El parking está lleno.");
        }
    }

    private static void salidaVehiculo (Scanner sc, Plaza[] plazas) {
        System.out.println("Que vehiculo saldra");
        String matricula = sc.nextLine();
        int matriculaExistente = buscaMatricula2(matricula, plazas);
        if (matriculaExistente != 0) {
            System.out.println("Se ha retirado su vehiculo");
        } else {
            System.out.println("Matricula no valida");
        }
    }

    private static void estadoParking(Plaza[] plazas) {
        int numeroPlazasLibres = 0;
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] == null) {
                // Libre
                numeroPlazasLibres++;
            } else {
                // Ocupada
                String linea = String.format("Plaza: %d - Matrícula %s", i + 1, plazas[i].info());
                System.out.println(linea);
            }
        }
        System.out.println(numeroPlazasLibres + " plazas libres.");
    }

    private static boolean hayPlazasLibres(Plaza[] plazas) {
        boolean encontrado = false;
        int i = 0;
        while (i < plazas.length && !encontrado) {
            if (plazas[i] == null) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return encontrado;
    }

    private static boolean buscaMatricula(String matricula, Plaza[] plazas) {
        boolean encontrado = false;
        int i = 0;
        while (i < plazas.length && !encontrado) {
            Plaza plazaCandidata = plazas[i];

            if (plazaCandidata.getMatricula().equals(matricula)) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return encontrado;
    }

    private static int buscaMatricula2(String matricula, Plaza[] plazas) {
        boolean encontrado = false;
        int i = 0;
        while (i < plazas.length && !encontrado) {
            Plaza plazaCandidata = plazas[i];

            if (plazaCandidata.getMatricula().equals(matricula)) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return i;
    }

    private static void muestraPlazasLibres(Plaza[] plazas) {
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] == null) {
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