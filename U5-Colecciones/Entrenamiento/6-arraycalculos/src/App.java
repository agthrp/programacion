import java.util.Random;

/**
 * Crea un array de 10 enteros y rellénalo con valores aleatorios. Incrementa
 * los valores en posiciones pares en una unidad y multiplica por 3 los valores
 * en posiciones impares. Imprime el resultado.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creación del array
        int[] numerosAleatorios = new int[10];

        // NOTA
        // Podríamos haber utilizado menos bucles (incluso sólo uno)

        // Utilizamos la clase Random para generar números aleatorios entre 1 y 100 y los imprimimos
        // Mejor utilizar la propiedad length del array para no tener que cambiar el número de iteraciones si el tamaño del array cambia
        Random random = new Random();
        for (int i = 0; i < numerosAleatorios.length; i++) {
            numerosAleatorios[i] = random.nextInt(100) + 1;
            System.out.println(numerosAleatorios[i]);
        }

        // Recorremos y modificamos los valores según proceda
        for (int i = 0; i < numerosAleatorios.length; i++) {
            if (i % 2 == 0) {
                numerosAleatorios[i]++;
                // También podríamos escribirlo así:
                // numerosAleatorios[i] = numerosAleatorios[i] + 1;
            } else {
                numerosAleatorios[i] *= 3;
                // También podríamos escribirlo así:
                // numerosAleatorios[i] = numerosAleatorios[i] * 3;
            }
        }

        // Recorremos e imprimimos
        System.out.println("NUEVOS VALORES:");
        for (int i = 0; i < numerosAleatorios.length; i++) {
            System.out.println(numerosAleatorios[i]);
        }
    }
}
