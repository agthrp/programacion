/* Solicita al usuario la capacidad de la jarra y llénala completamente.
A continuación solicita el número de vasos y su capacidad (todos tienen
la misma). Finalmente trata de llenar todos los vasos completamente, indicando
si se ha rellenado todos, si ha quedado alguno pendiente y si
ha quedado algo en la jarra */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime la capacidad de la jarra");
        double capacidadJarra = sc.nextDouble();
        sc.nextLine();

        Jarra j = new Jarra(capacidadJarra);
        j.rellenar();

        System.out.println("Dime el número de vasos");
        int numeroVasos = sc.nextInt();
        sc.nextLine();

        System.out.println("Dimela capacidad de los vasos");
        double capacidadVasos = sc.nextDouble();
        sc.nextLine();

        int vasoNumero = 0;
        while (vasoNumero < numeroVasos && j.getContenidoActual() > 0) {
            vasoNumero++;
            Vaso v = new Vaso(capacidadVasos);
            if (j.getContenidoActual() >= v.getCapacidad()) {
                j.vertir(capacidadVasos);
                v.rellenar();
                System.out.println("Vaso" + v + " relleno");
            }
        }

        System.out.println("Se han llenado un total de " + vasoNumero + " vasos");
        System.out.println("La jarra tiene " + j.getContenidoActual() + " litros");

        sc.close();
    }
}
