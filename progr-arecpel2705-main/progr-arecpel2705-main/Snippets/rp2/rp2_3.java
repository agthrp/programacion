package rp2;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp2_3{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // cad texto y luego eso en minus y mayus
        System.out.println("Dame una cadena de texto");
        String cad = scanner.nextLine();

        String cadmin = cad.toLowerCase();
        String cadmay = cad.toUpperCase();

        System.out.println("En minusculas es: " + cadmin + " y en mayusculas: "+ cadmay);
    }
}