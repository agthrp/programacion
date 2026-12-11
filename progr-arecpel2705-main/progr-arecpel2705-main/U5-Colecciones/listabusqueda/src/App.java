/* Proyecto 9-arraybusqueda
Crea un array de 10 enteros con valores aleatorios. Pide al usuario un número e indica si
está presente en el array. */

import java.util.ArrayList;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        final int numeros = 10;
        // escaner para lectura
        java.util.Scanner sc = new java.util.Scanner(System.in);

        // creación de la lista
        ArrayList<Integer> numerosAleatorios = new ArrayList<>();

        // utilizamos random para generar aleatorios
        Random random = new Random();
        for (int i = 0; i < numeros; i++) {
            int aleatorio = random.nextInt(i) + 1;
            numerosAleatorios.add(aleatorio);
        }

        for (Integer valor : numerosAleatorios) {
            System.out.println(valor);
        }

        // solicitamos un numnero
        System.out.println("Dime un numero");
        int num = sc.nextInt();
        sc.nextLine();

        if (numerosAleatorios.contains(num)) {
            // si
            System.out.println("El numero esta en la lista");
        } else {
            // no
            System.out.println("El numero no esta en la lista");
        }

        sc.close();
    }
}
