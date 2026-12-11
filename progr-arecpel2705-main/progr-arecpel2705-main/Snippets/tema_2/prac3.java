package tema_2;

import java.util.Scanner;

public class prac3 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // pedir un numero y decir si es positivo par, negativo impar...
            System.out.println("Dame un numero");
            int num = scanner.nextInt();
            scanner.nextLine();

            // creamos una division entre 2 para ver si es par ono
            int modulo = num % 2;
            
            if (num > 0 && modulo == 0) {
                System.out.println("Positivo y par");
            }

            else if (num > 0 && modulo != 0) {
                System.out.println("Positivo e impar");
            }

            else if (num < 0) {
                System.out.println("Negativo");
            }

            else if (num == 0 && modulo == 0) {
                System.out.println("Cero");
            }
    }
}
