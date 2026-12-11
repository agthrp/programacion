/* Proyecto 8-arrayinverso
Crea un array de 6 enteros con valores aleatorios e imprime los elementos en orden
inverso. */

import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        int[] array = new int[6];
        Random random = new Random();
        for (int x = 0; x < array.length; x++) {
            array[x] = random.nextInt(50) + 1;
        }
    
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " - ");

        }
    }
}
