package tema_2;

import java.time.format.SignStyle;

import java.util.Scanner;

public class prac6 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            // calculadora

            System.out.println("Dime un numero");
            int num1 = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Dime otro número");
            int num2 = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Dime un operador");
            String opera = scanner.nextLine();

            String suma = "suma";
            String resta = "resta";
            String multi = "multiplica";
            String div = "divide";
            String modulo = "resto";

            boolean noValido = !opera.equals(suma) || !opera.equals(resta) || !opera.equals(multi) || !opera.equals(div) || !opera.equals(modulo);

            if (opera.equals(suma)) {
                System.out.println("La suma es " + (num1 + num2));
            }

            else if (opera.equals(resta)) {
                System.out.println("La resta es " + (num1 - num2));
            }

            else if (opera.equals(multi)) {
                System.out.println("La multiplicacion es " + (num1 * num2));
            }

            else if (opera.equals(div)) {
                System.out.println("La division es" + (num1 / num2));
            }

            else if (opera.equals(modulo)) {
                System.out.println("El resto de la division es " + (num1 % num2));
            }
            
            else if (noValido) {
                System.out.println("Opción invalida");
            }
    }
}
