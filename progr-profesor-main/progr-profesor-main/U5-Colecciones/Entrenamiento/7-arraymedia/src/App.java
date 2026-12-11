import java.util.Random;

/**
 * Crea un array de 5 números enteros y rellénalo con valores aleatorios.
 * Calcula e imprime la media de los valores.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creación del array
        int[] numerosAleatorios = new int[5];

        // Utilizamos la clase Random para generar números aleatorios entre 1 y 100 y los imprimimos
        // Mejor utilizar el atributo length del array para recorrerlo, así no dependemos de su tamaño
        Random random = new Random();
        for (int i = 0; i < numerosAleatorios.length; i++) {
            numerosAleatorios[i] = random.nextInt(100) + 1;
            System.out.println(numerosAleatorios[i]);
        }

        // Calculamos la suma de todos los valores
        int suma = 0;
        for (int i = 0; i < numerosAleatorios.length; i++) {
            suma += numerosAleatorios[i];
        }

        // Calculamos la media y la imprimimos (ya sabemos hacer conversiones de tipo)
        float media = (float) suma / numerosAleatorios.length;
        System.out.println("La media es: " + media);
    }
}
