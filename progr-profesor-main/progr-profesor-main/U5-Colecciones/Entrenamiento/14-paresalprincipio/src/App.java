import java.util.Random;

/**
 * Escribe un programa que genere 20 números enteros aleatorios
 * entre 0 y 100 y que los almacene en un array. El programa debe ser capaz de
 * pasar todos los números pares a las primeras posiciones del array (del 0 en
 * adelante) y todos los números impares a las celdas restantes. Utiliza arrays
 * auxiliares si es necesario. Usa al menos 3 funciones.
 */

public class App {
    public static void main(String[] args) throws Exception {
        // Array de números aleatorios
        int[] numeros = generaAleatorios(20, 0, 100);
        imprime(numeros);

        // Array sólo con los números pares en las primeras posiciones
        // Vamos a necesitar el total de números pares, por lo que no podemos encapsular
        // este código en una función (con este enfoque para la resolución)
        // El array debe tener la misma longitud que el original (todos podrían ser
        // pares)
        int[] pares = new int[numeros.length];
        int totalPares = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (esPar(numeros[i])) {
                pares[totalPares] = numeros[i];
                totalPares++;
            }
        }
        imprime(pares);

        // Array sólo con los números impares en las primeras posiciones
        // Vamos a necesitar el total de números impares, por lo que no podemos
        // encapsular este código en una función (con este enfoque para la resolución)
        // El array debe tener la misma longitud que el original (todos podrían ser
        // impares)
        int[] impares = new int[numeros.length];
        int totalImpares = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (!esPar(numeros[i])) {
                impares[totalImpares] = numeros[i];
                totalImpares++;
            }
        }
        imprime(impares);

        // Array con los números reorganizados
        int[] paresImpares = combinaParesImpares(pares, totalPares, impares, totalImpares);
        imprime(paresImpares);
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
     * Indica si un numero es par.
     * 
     * @param numero Número.
     * @return Verdadero si es par. Falso en caso contrario.
     */    /**
     * Indica si un numero es par.
     * 
     * @param numero Número.
     * @return Verdadero si es par. Falso en caso contrario.
     */
    private static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    /**
     * Crea un array con los números pares a la izquierda y los impares a la
     * derecha.
     * 
     * @param pares        Array de números pares a la izquierda.
     * @param totalPares   Total de números pares.
     * @param impares      Array de números impares a la izquierda.
     * @param totalImpares Total de números impares.
     * @return Array con los pares a la izquierda y los impares a la derecha.
     */
    private static int[] combinaParesImpares(int[] pares, int totalPares, int[] impares, int totalImpares) {
        int[] paresImpares = new int[pares.length];

        // Volcamos todos los pares el en array reorganizado
        // Topamos el bucle para no dar vueltas innecesarias
        for (int i = 0; i < totalPares; i++) {
            paresImpares[i] = pares[i];
        }

        // Aquí está la dificultad
        // Tenemos que iterar sobre dos arrays (esto ya le hemos hecho muchas veces),
        // pero en este caso los índices no coinciden (cada array va por su cuenta):
        // El array de impares debe comenzar en 0 (los números están en la izquierda)
        // El array reorganizado no empieza en 0, ya que tiene los pares
        // Una solución sería utilizar dos contadores diferentes, uno para cada array
        // Otra solución sería encontrar la relación entre los dos contadores, que
        // existe:
        for (int i = 0; i < totalImpares; i++) {
            paresImpares[i + totalPares] = impares[i];
        }

        return paresImpares;
    }

    /**
     * Imprime por pantalla un array.
     * 
     * @param numeros Array de números enteros.
     */
    private static void imprime(int[] numeros) {
        // Pintamos el array entre corchetes, es su típica representación
        System.out.print("[");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i]);
            if (i < numeros.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println("]");
    }
}
