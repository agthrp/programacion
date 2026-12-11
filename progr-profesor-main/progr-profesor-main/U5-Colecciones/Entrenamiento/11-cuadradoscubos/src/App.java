import java.util.Random;

/**
 * Define tres arrays de 20 números enteros cada uno, con nombres numero,
 * cuadrado y cubo. Carga el array numero con valores aleatorios entre 0
 * y 100. En el array cuadrado se deben almacenar los cuadrados de los valores
 * que hay en el array numero. En el array cubo se deben almacenar los cubos de
 * los valores que hay en numero. A continuación, muestra el contenido de los
 * tres arrays dispuestos en tres columnas. Usa al menos 3 funciones.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Array de números aleatorios
        int[] numeros = generaAleatorios(20, 0, 100);

        // Array de cuadrados
        int[] cuadrados = generaCuadrados(numeros);

        // Array de cubos
        int[] cubos = generaCubos(numeros);

        // Imprime por pantalla
        imprimeResultados(numeros, cuadrados, cubos);
    }

    /**
     * Devuelve un array de números aleatorios dado un intervalo.
     * 
     * @param totalNumeros El tamaño del array
     * @param desde        Límite inferior del intervalo.
     * @param hasta        Límite superior del intervalo.
     * @return Array de números aleatorios.
     */
    private static int[] generaAleatorios(int totalNumeros, int desde, int hasta) {
        int[] numeros = new int[totalNumeros];
        Random random = new Random();
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(hasta - desde + 1) + desde;
        }
        return numeros;
    }

    /**
     * Devuelve un array con los cuadrados de los valores de un array.
     * 
     * @param numeros Array de valores enteros.
     * @return Array de cuadrados.
     */
    private static int[] generaCuadrados(int[] numeros) {
        int[] cuadrados = new int[numeros.length];
        for (int i = 0; i < cuadrados.length; i++) {
            cuadrados[i] = numeros[i] * numeros[i];
        }
        return cuadrados;
    }

    /**
     * Devuelve un array con los cubos de los valores de un array.
     * 
     * @param numeros Array de valores enteros.
     * @return Array de cubos.
     */
    private static int[] generaCubos(int[] numeros) {
        int[] cubos = new int[numeros.length];
        for (int i = 0; i < cubos.length; i++) {
            cubos[i] = numeros[i] * numeros[i] * numeros[i];
        }
        return cubos;
    }

    /**
     * Muestra el contenido de tres arrays dispuestos en tres columnas.
     * 
     * @param numeros   Números.
     * @param cuadrados Cuadrados.
     * @param cubos     Cubos.
     */
    private static void imprimeResultados(int[] numeros, int[] cuadrados, int[] cubos) {
        // Podríamos utilizar length de cualquier array, ya que coinciden en tamaño
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i] + "\t\t\t" + cuadrados[i] + "\t\t\t" + cubos[i]);
        }
    }
}
