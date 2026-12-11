/* Proyecto 9-arraybusqueda
Crea un array de 10 enteros con valores aleatorios. Pide al usuario un número e indica si
está presente en el array. */

import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        Random random = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(50) + 1;
        }

        System.out.println("Dime un numero");
        int numUsuario = sc.nextInt();
        sc.nextLine();

        int i = 0;
        if (numUsuario == numeros[i]) {
            System.out.println("Acertaste");
        } else {
            System.out.println("Equivocado");

        }
    }
}
