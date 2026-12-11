import java.util.Random;

/**
 * Crea un array de 10 enteros y rellénalo con valores aleatorios. Cuenta
 * cuántos números pares e impares hay e imprime el resultado.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creación del array
        int[] numerosAleatorios = new int[10];

        // Utilizamos la clase Random para generar números aleatorios entre 1 y 100
        // Mejor utilizar el método lenth del array para no tener que cambiar el número 10 en varios sitios
        Random random = new Random();
        for (int i = 0; i < numerosAleatorios.length; i++) {
            numerosAleatorios[i] = random.nextInt(100) + 1;
        }

        // Variables para almacenar la cantidad de números pares e impares
        int numerosPares = 0;
        int numerosImpares = 0;

        // Recorremos, comprobamos e incrementamos nuestros contadores
        for (int i = 0; i < numerosAleatorios.length; i++) {
            if (numerosAleatorios[i] % 2 == 0) {
                numerosPares++;
            } else {
                numerosImpares++;
            }
        }

        // Se imprimen cuantos pares e impares hubo
        System.out.println("Pares: " + numerosPares);
        System.out.println("Impares: " + numerosImpares);
    }
}
