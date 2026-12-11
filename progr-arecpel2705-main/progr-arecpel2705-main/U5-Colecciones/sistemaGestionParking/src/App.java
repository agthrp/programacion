/* SGP: Sistema de Gestión de Parking */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        final int numeroPlazas = 10;

        String[] matriculas = creaEInicializa();
        String[] marcas = creaEInicializa();
        String[] colores = creaEInicializa();
        boolean[] tarjetasDescuento = new boolean[numeroPlazas];
        int[] horasEntrada = new int[numeroPlazas];

        boolean salir = true;
        int opcion;

        while(salir) {
            opcion = menu(sc, opcion);

            switch (opcion) {
                case 1:
                    
                    break;
                case 2:
                    entradaVehiculo(sc, matriculas, marcas, colores, salir, horasEntrada);
                    break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                case 5:
                    
                    break;
                case 6:
                    
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    salir = false;
                    break;
                default:
                    System.out.println("Opción no valida");
                    salir = false;
                    break;
            }
        }
    }

    private static int menu(Scanner sc, int opcion) {
        System.out.println("---MENU---");
        System.out.println("1.Inicialización");
        System.out.println("2.Entrada de vehículo");
        System.out.println("3.Salida de vehículo");
        System.out.println("4.Busqueda por matricula");
        System.out.println("5.Busqueda marca y/o color");
        System.out.println("6.Estado parking");
        System.out.println("0.Salir");

        System.out.println("Elige la opcion que desee");
        opcion = sc.nextInt();
        sc.nextLine();

        return opcion;
    }

    private static void creaEInicializa(int total) {
        String[] datos = new String[total];
        for (int i = 0; i < datos.length; i++) {
            datos[i] = "";
        }
    }

    private static void entradaVehiculo(Scanner sc, String[] matriculas, String[] marcas, String[] colores, 
        boolean tarjetasDescuento, int[] horasEntrada
    ) {
        System.out.println("Dime su matricula");
        String matricula = sc.nextLine();
        System.out.println("Dime su marca");
        String marca = sc.nextLine();
        System.out.println("Dime tu color");
        String color = sc.nextLine();
        System.out.println("Tiene tarjeta de descuento? (si/no)");
        String tarjetaDescueno = sc.nextLine();
        System.out.println("Dime la hora de entrada");
        int horaEntrada = sc.nextInt();
        sc.nextLine();

        while () {

        }
    }

    // busqueda de vehiculo por matricula
    private static void busquedaMatricula() {

    }

    // busqueda de vehiculo por marca y/o color
    private static void busquedaMarcaColor() {

    }

    // mostrar los sitios libres
    private static void muestraSitiosLibres() {

    }

    // decir si esta todo ocupado o no
    private static void ocupado() {
        
    }

    private static void estadoParking(tring[] matriculas, String[] marcas, String[] colores, 
        boolean tarjetasDescuento, int[] horasEntrada) {
            int numeroPlazasLibres = 0;
            for(int i = 0; i < matriculas.length; i++) {
                if (matriculas[i].equals("")) {
                    // libre
                    numeroPlazasLibres++;
                } else {
                    // ocupado
                    String linea = String.format("Plaza: %d - Matricula %s", i + 1, matriculas[i]);
                    System.out.println(linea);
                }
            }
        }

}
