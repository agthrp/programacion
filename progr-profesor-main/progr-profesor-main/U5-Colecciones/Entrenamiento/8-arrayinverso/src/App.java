import java.util.Random;

/**
 * Crea un array de 6 enteros con valores aleatorios e imprime los elementos en
 * orden inverso.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creación del array
        int[] numerosAleatorios = new int[6];

        // Utilizamos la clase Random para generar números aleatorios entre 1 y 100 y los imprimimos
        // Mejor utilizar la propiedad length del array para no tener que cambiar el número de iteraciones si el tamaño del array cambia
        Random random = new Random();
        for (int i = 0; i < numerosAleatorios.length; i++) {
            numerosAleatorios[i] = random.nextInt(100) + 1;
            System.out.println(numerosAleatorios[i]);
        }

        // Recorremos el bucle comenzando desde el final e imprimimos
        for (int j = numerosAleatorios.length - 1; j >= 0; j--) {
            System.out.println(numerosAleatorios[j]);
        }
    }
}
