/**
 * Escribe un programa que lea 6 números por teclado y que los
 * almacene en un array. Crea un nuevo array rotando los elementos del array
 * original, es decir, el elemento de la posición 0 debe pasar a la posición 1,
 * el de la 1 a la 2, etc. El número que se encuentra en la última posición debe
 * pasar a la posición 0. Finalmente, muestra el contenido del array. Usa al
 * menos 3 funciones.
 */
public class App {

    public static void main(String[] args) throws Exception {
        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Array con los números introducidos por teclado
        int[] numeros = generaNumerosPorTeclado(6, scanner);

        // A partir del array anterior generamos el rotado
        int[] numerosRotados = rota(numeros);

        // Imprime por pantalla
        imprime(numerosRotados);

        // Cerramos el scanner
        scanner.close();
    }

    /**
     * Devuelve un array con valores generados por teclado.
     * @param totalNumeros Tamaño del array.
     * @param scanner Scanner para teclado.
     * @return Array de números enteros.
     */
    private static int[] generaNumerosPorTeclado(int totalNumeros, java.util.Scanner scanner) {
        int[] numeros = new int[totalNumeros];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Introduzca un número... ");
            numeros[i] = scanner.nextInt();
        }
        return numeros;
    }

    /**
     * Devuelve un array rotado a un array dado.
     * @param numeros Array de números enteros.
     * @return Array de números enteros rotado.
     */
    private static int[] rota(int[] numeros) {
        // Creamos el array rotado que tendrá el mismo tamaño que el original
        int[] numerosRotado = new int[numeros.length];
        // Adelantamos el fin del bucle, ya que si no lo hacemos desborda
        // Lo gestionamos después del bucle
        for (int i = 0; i < numeros.length - 1; i++) {
            numerosRotado[i + 1] = numeros[i];
        }
        // El último valor del array lo sacamos del bucle porque si no desbordaría
        numerosRotado[0] = numeros[numeros.length - 1];

        return numerosRotado;
    }

    /**
     * Imprime por pantalla un array.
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
