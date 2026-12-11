import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        
        /*
         * ¿Qué ocurre si al solicitar datos de entrada al usuario pedimos primero un
         * número (nextInt) y después una cadena (nextLine)?
         * Si haces la prueba verás que no acaba de funcionar correctamente, no nos
         * permite introducir ningún texto. Como si un genio maligno hubiera pulsado
         * ENTER antes de que nos diera tiempo a escribir.
         * Esto tiene una explicación, pero de momento vamos a ponerle solución. Para
         * hacer lo más genérica posible la solución a partir de ahora siempre que
         * solicitemos un valor numérico (int, float...) lo haremos de la siguiente
         * forma:
         */

        // Solicito el valor
        int numero = scanner.nextInt();
        // Limpio el buffer (no se asigna a ninguna variable)
        scanner.nextLine();
        // Ahora ya puedes solictar al usuario una cadena de texto

        scanner.close();
    }
}
