package rp2;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp2_1{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 2 cadenas texto y q salga 1
        System.out.println("Dame la 1a cadena de texto");
        String cad1 = scanner.nextLine();

        System.out.println("Dame la 2a cadena de texto");
        String cad2 = scanner.nextLine();

        // ponemos las cadenas con char
        char espacio = ' ';

        System.out.println(cad1 + espacio + cad2);
    }
}
