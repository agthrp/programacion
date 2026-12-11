package rp2;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp2_2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // cadena de texto y luego que muestre el num de caracteres q tiene

        System.out.println("Dame una cadena de texto");
        String cad = scanner.nextLine();

        int larg = cad.length();

        System.out.println("La cadena de texto ocupa: " + larg);
    }
}