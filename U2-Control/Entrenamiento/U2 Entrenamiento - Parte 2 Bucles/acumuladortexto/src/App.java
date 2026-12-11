/* Escribe un programa que solicite al usuario un lote de palabras (una a una). Cuando el usuario
 * introduzca un salto de línea sin texto entonces se mostrará por pantalla la concatenación
 * de todas las palabras introducidas.
 */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        
        String acumulador = "";

        boolean primeraVuelta = true;

        System.out.println("Introduzca una palabra: ");
        String palabra = scanner.nextLine();
        
        while (!palabra.equals("")) {
            if (primeraVuelta) {
                acumulador = palabra;
                primeraVuelta = false;
            }
            else {
                acumulador = acumulador + " " + palabra;
            }
            
            System.out.println("Introduzca una palabra: ");
            palabra = scanner.nextLine();
        }

        System.out.println(acumulador);

        scanner.close();
    }
}
