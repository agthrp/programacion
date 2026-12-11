import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * Implementa un pequeño programa que solicite al usuario dos palabras por
         * teclado y que
         * indique si son iguales o diferentes.
         * Para resolver correctamente este ejercicio deberás utilizar el método
         * adecuado de la clase
         * String para comparar el contenido de dos cadenas de texto, evitando el uso
         * del operador
         * ==.
         */

        System.out.println("Dime la primera palabra");
        String palabra1 = sc.nextLine();

        System.out.println("Dime la segunda palabra");
        String palabra2 = sc.nextLine();

        if (palabra1.equals(palabra2)) {
            System.out.println("Las palabras son iguales");
        } else {
            System.out.println("Las palabras no son iguales");
        }

        sc.close();
    }
}
