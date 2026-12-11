import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // variables
        boolean salir = true;
        int depositoActual = 60;
        boolean salir1 = true;
        boolean salir2 = true;

        // empezamos el bucle
        while (salir) {
            // realizamos el meú
            System.out.println("---MENÚ DE COMBUSTIBLE---");
            System.out.println("1.Rellenar Depósito");
            System.out.println("2.Realizar Repostaje");
            System.out.println("0.Salir");
            System.out.print("Seleccione un número: ");
            int numero = sc.nextInt();
            sc.nextLine();

            // caso para cada numero
            if (numero == 0) { // salir
                System.out.println("Adios");
                salir = false;
            } else if (numero == 1) { // rellenar
                System.out.println("---Estado del depósito " + depositoActual + " litros de 120---");

                while (salir1) {
                    System.out.print("Indica la cantidad de litros que desea cargar: ");
                    int litrosCargar = sc.nextInt();
                    sc.nextLine();

                    int sumaLitros = litrosCargar + depositoActual;

                    if (sumaLitros <= 120) {
                        System.out.println("Sus litros caben en el depósito!");
                        depositoActual = depositoActual + litrosCargar;
                        System.out.println("---Estado del depósito " + depositoActual + " litros de 120---");
                        salir1 = false; // salir del bicle
                    } else {
                        System.out.println("Sus litros no caben en el depósito.");
                        salir1 = false; // salir del bucle este y hacer el menu
                    }
                }
            } else if (numero == 2) { // repostaje
                while (salir2) {
                    System.out.print("Introduzca su nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Introduzca la cantidad de litros que quiere repostar: ");
                    int litrosRepostar = sc.nextInt();
                    sc.nextLine();

                    System.out.print("¿Con cuánto dinero dispone?: ");
                    int dinero = sc.nextInt();
                    sc.nextLine();

                    double precioLitros = litrosRepostar * 1.65;

                    // ponemos el ticket si cumple laas condiciones
                    if (litrosRepostar <= depositoActual && dinero >= precioLitros) {
                        System.out.println("---TICKET---");
                        System.out.println("Nombre: " + nombre);
                        System.out.println("Cantidad repostada: " + litrosRepostar);
                        System.out.println("Coste: " + precioLitros);
                        System.out.println("------------");
                        salir2 = false;
                    } else { // sino el porque y al menu
                        if (litrosRepostar > depositoActual) {
                            System.out.println("No se puede repostar porque no hay suficientes litros");
                            System.out.println("---Estado del depósito " + depositoActual + " litros de 120---");
                        } else {
                            System.out.println("No tiene suficiente dinero");
                        }
                        salir2 = false; // para salir al menu
                    }
                }
                salir = false; // despues del if se va a aqui y se cierra el bucle
            }
        }

    }
}
