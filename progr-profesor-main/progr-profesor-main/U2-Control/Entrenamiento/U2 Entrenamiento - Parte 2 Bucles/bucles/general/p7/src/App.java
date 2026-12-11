import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int combinacion = 1234;
        int totalIntentos = 4;
        int intentoActual = 1;

        boolean acierto = false;

        do {
            System.out.println("Introduzca el número de la combinación: ");
            int numero = scanner.nextInt();
            scanner.nextLine();

            if (numero == combinacion) {
                System.out.println("Has acertado!!!");
                acierto = true;
            }
            else {
                System.out.println("No has acertado.");
                intentoActual++;
            }
        } while (intentoActual <= totalIntentos && !acierto);

        /*
        while (intentoActual <= totalIntentos && !acierto) {
            System.out.println("Introduzca el número de la combinación: ");
            int numero = scanner.nextInt();
            scanner.nextLine();

            if (numero == combinacion) {
                System.out.println("Has acertado!!!");
                acierto = true;
            }
            else {
                System.out.println("No has acertado.");
                intentoActual++;
            }
        }
        */

        /*
         * 
         * System.out.println("Introduzca el número de la combinación: ");
         * int numero = scanner.nextInt();
         * scanner.nextLine();
         * 
         * while (intentoActual <= totalIntentos && numero != combinacion) {
         * 
         * if (numero != combinacion) {
         * System.out.println("No has acertado.");
         * intentoActual++;
         * 
         * if (intentoActual <= totalIntentos) {
         * System.out.println("Introduzca el número de la combinación: ");
         * numero = scanner.nextInt();
         * scanner.nextLine();
         * }
         * } else {
         * System.out.println("Has acertado!!!");
         * }
         * }
         * 
         * if (intentoActual <= totalIntentos) {
         * System.out.println("Has acertado en " + intentoActual + " intentos.");
         * }
         * 
         */
        scanner.close();
    }
}
