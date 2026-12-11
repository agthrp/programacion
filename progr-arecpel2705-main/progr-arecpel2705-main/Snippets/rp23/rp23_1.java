package rp23;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp23_1{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // programa dq el num introducido sea entre 1 y 100
        System.out.println("Dime un numero entre el 1 y el 100");
        int num = scanner.nextInt();
        scanner.nextLine();

        boolean numval = num >= 1 && num <= 100;

        if (!numval) {
            System.out.println("Introduce un numero correcto");
        } else {
            System.out.println("Bien hecho!");
        }
    }
}