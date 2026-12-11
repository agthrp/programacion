package tema_1;

import java.util.Scanner;

public class Practica2_e {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // poner 3 numeros y que diga cual es el mayor

        System.out.println("Dime el primer numero");
        int num1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el segundo numero");
        int num2 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el tercer numero");
        int num3 = scanner.nextInt();
        scanner.nextLine();

        if (num1 > num2 && num1 > num3) {
            System.out.println("El primer numero es mayor");
        }
        else if (num2 > num1 && num2 > num3) {
            System.out.println("El segundo numero es mayor");
        }
        else if (num3 > num1 && num3 > num2) {
            System.out.println("El tercer numero es mayor");
        }
        else {
            System.out.println("Error");
        }
    }
}
