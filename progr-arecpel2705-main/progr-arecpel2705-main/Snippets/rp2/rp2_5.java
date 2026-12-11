package rp2;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp2_5{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 2 cadenas texto y comprobar si la 2a esta en la 1a
        System.out.println("Dime la 1a cadena de texto");
        String cad1 = scanner.nextLine();

        System.out.println("Dame la 2a cadena de texto");
        String cad2 = scanner.nextLine();

        if (cad1.equals(cad2)) {
            System.out.println("Son iguales");
        } else {
            System.out.println("No son iguales");
        }
    }
}
