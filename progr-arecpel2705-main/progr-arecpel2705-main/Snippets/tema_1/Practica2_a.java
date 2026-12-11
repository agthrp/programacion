package tema_1;

import java.util.Scanner;

public class Practica2_a {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Decir si es + - o 0+
        System.out.println("Dime un numero");
        int num = scanner.nextInt();
        scanner.nextLine();

        if (num > 0) {
            System.out.println("El numero es positivo");
        }
        else if (num == 0) {
            System.out.println("El numero es 0");
        }
        else {
            System.out.println("El numero es negativo");
        }
        System.out.println("Fin del programa");
    }
}
