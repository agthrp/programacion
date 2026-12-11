/* Proyecto 7-arraymedia
Crea un array de 5 números enteros y rellénalo con valores aleatorios. Calcula e imprime la
media de los valores. */

import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[5];
        Random rand = new Random();

        double suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rand.nextInt(50) + 1;
            suma += numeros[i];        
        }

        double media = suma / numeros.length;

        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);
    }
}
