/* Proyecto 11-cuadradoscubos
Define tres arrays de 20 números enteros cada uno, con nombres numero, cuadrado y
cubo. Carga el array numero con valores aleatorios entre 0 y 100. En el array cuadrado se
deben almacenar los cuadrados de los valores que hay en el array numero. En el array cubo
se deben almacenar los cubos de los valores que hay en numero. A continuación, muestra
el contenido de los tres arrays dispuestos en tres columnas. Usa al menos 3 funciones. */

import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[20];
        int[] cuadrado = new int[20];
        int[] cubo = new int[20];
        Random random = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100) + 1;
            cuadrado[i] = numeros[i] * numeros[i];
            cubo[i] = numeros[i] * numeros[i] * numeros[i];

            System.out.println(numeros[i] + " " + cuadrado[i] + " " + cubo[i]);
        }
    }
}
