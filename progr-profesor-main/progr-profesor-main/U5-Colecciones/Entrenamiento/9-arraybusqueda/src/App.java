import java.util.Random;

/**
 * Crea un array de 10 enteros con valores aleatorios. Pide al usuario un número
 * e indica si está presente en el array.
 */
public class App {
    public static void main(String[] args) throws Exception {

        // Escáner para lectura
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Creación del array
        int[] numerosAleatorios = new int[10];

        // Utilizamos la clase Random para generar números aleatorios entre 1 y 100 y los imprimimos
        // La longitud del array no la escribimos a mano, sino que la obtenemos con su propiedad length
        Random random = new Random();
        for (int i = 0; i < numerosAleatorios.length; i++) {
            numerosAleatorios[i] = random.nextInt(100) + 1;
            System.out.println(numerosAleatorios[i]);
        }

        // Solicitamos un número
        System.out.print("Por favor introduzca un número entero entre 1 y 100... ");
        int numero = scanner.nextInt();

        // Recorremos el array y nos detenemos si encontramos el número
        int i = 0;
        boolean numeroEncontrado = false;
        while (!numeroEncontrado && i < numerosAleatorios.length) {
            if (numero == numerosAleatorios[i]) {
                numeroEncontrado = true;
            } else {
                i++;
            }
        }

        // Si se ha encontrado mostramos su posición en el array
        if (numeroEncontrado) {
            System.out.println("El número se encuentra en la posición " + i);
        } else {
            System.out.println("El número no se ha encontrado");
        }

        scanner.close();
    }
}
