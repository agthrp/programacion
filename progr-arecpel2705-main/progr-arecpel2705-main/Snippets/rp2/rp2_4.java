package rp2;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp2_4{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1 cadena de texto y 2 num enteros, extraer la subcadenas comprendida entre las 2
        System.out.println("Dame una cadena de texto");
        String cadt = scanner.nextLine();

        System.out.println("Dime un numero");
        int cadn1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime otro numero");
        int cadn2 = scanner.nextInt();
        scanner.nextLine();

        //ponemos la obtencion de subcadenas
        String cadena = cadt;
        int inicio = cadn1;
        int fin = cadn2;
        String caderes = cadena.substring(inicio, fin);

        System.out.println(caderes);
    }
}