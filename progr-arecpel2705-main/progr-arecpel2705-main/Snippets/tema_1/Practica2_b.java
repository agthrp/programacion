package tema_1;

import java.util.Scanner;

public class Practica2_b {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dime un numero");
        int num = scanner.nextInt();
        scanner.nextLine();

        // tenemos que poner un && que es como un "Y" para que cumpla varias condiciones
        if (num > 10 && num < 20) {
            System.out.println("El numero es mayor que 10");
        }
        else if (num > 20) {
            System.out.println("El numero es mayor que 20");
        }
        else {
            System.out.println("Error");
        }
        System.out.println("Fin del programa");
    }
}