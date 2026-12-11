/* Proyecto 6-arraycalculos
Crea un array de 10 enteros y rellénalo con valores aleatorios. Incrementa los valores en
posiciones pares en una unidad y multiplica por 3 los valores en posiciones impares.
Imprime el resultado */

import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[10];
        Random random = new Random();

            System.out.println("---Array Original---");
        // numeros aleatorios
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(50) + 1;
            System.out.println(numeros[i]);
        }

        System.out.println("---Array Modificado---");
        for (int i = 0; i < numeros.length; i++) {
            if (i % 2 == 0) {
                // Posición par: incrementar en 1
                numeros[i] += 1;
                System.out.println(numeros[i]);
            } else {
                // Posición impar: multiplicar por 3
                numeros[i] *= 3;
                System.out.println(numeros[i]);
            }
        }

    }
}
