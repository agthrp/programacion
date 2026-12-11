package tema_2;

import java.time.format.SignStyle;

import java.util.Scanner;

public class prac6_a {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            // calculadora

            System.out.println("Dime un operador");
            int opera = scanner.nextInt();
            scanner.nextLine();

            boolean valido = opera == 1 || opera == 2 || opera == 3 || opera == 4 || opera == 5;

            if (!valido) {
                System.out.println("Opción invalida");
            } else {
                System.out.println("Partida valida");

                System.out.println("Dime un numero");
            int num1 = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Dime otro número");
            int num2 = scanner.nextInt();
            scanner.nextLine();

            if (opera == 1) {
                System.out.println("La suma es " + (num1 + num2));
            }

            else if (opera == 2) {
                System.out.println("La resta es " + (num1 - num2));
            }

            else if (opera == 3) {
                System.out.println("La multiplicacion es " + (num1 * num2));
            }

            else if (opera == 4) {
                System.out.println("La division es" + (num1 / num2));
            }

            else if (opera == 5) {
                System.out.println("El resto de la division es " + (num1 % num2));
            }

            }  
    }
}
