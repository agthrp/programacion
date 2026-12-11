import java.util.ArrayList;
import java.util.Random;

/**
 * Crea una lista de 10 enteros con valores aleatorios. Pide al usuario un número
 * e indica si está presente en la lista.
 */
public class App {
    public static void main(String[] args) throws Exception {

        final int NUMEROS = 10;

        // Escáner para lectura
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Creación de la lista
        ArrayList<Integer> numerosAleatorios = new ArrayList<>();

        // Utilizamos la clase Random para generar números aleatorios entre 1 y 100
        Random random = new Random();
        for (int i = 0; i < NUMEROS; i++) {
            int aleatorio = random.nextInt(100) + 1;
            numerosAleatorios.add(aleatorio);
        }

        for (Integer valor : numerosAleatorios) {
            System.out.println(valor);
        }

        // Solicitamos un número
        System.out.print("Por favor introduzca un número entero entre 1 y 100... ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        // Si se ha encontrado mostramos su posición en el array
        if (numerosAleatorios.contains(numero)) {
            System.out.println("El número SÍ se encuentra en la lista.");
        } else {
            System.out.println("El número NO se encuentra en la lista.");
        }        

        scanner.close();
    }
}
