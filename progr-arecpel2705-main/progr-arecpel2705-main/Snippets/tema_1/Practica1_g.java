package tema_1;

import java.util.Scanner;

public class Practica1_g {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dime un numero");
        int num = scanner.nextInt();
        scanner.nextLine();
        
        // if = Sii tal....
        if (num > 5) {
            System.out.println("El numero es mayor que 5"); // atajo escribir sou + tab
        }

        else if (num == 5) {
            System.out.println("El numero es igual a 5");
        }

        else {
            System.out.println("El numero no es mayor que 5");
        }

        System.out.println("Fin del programa");
    }
}
