package rp2;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp2_6{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1 cad texto y 1 num
        // debe poner los 1os caracteres y el ultimo segun como el valor del numero
        System.out.println("Dame una cadena de texto");
        String cad = scanner.nextLine();

        System.out.println("Dime un numero");
        int num = scanner.nextInt();
        scanner.nextLine();

        String prefijo = cad.substring(0, num);
        String sufijo = cad.substring(cad.length() - num, cad.length());


        System.out.println("El prefijo es: " + prefijo + " el sufijo es: " + sufijo);
    }
}