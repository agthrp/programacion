package rp23;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp23_3{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 3 num que sean dia, mes y año
        System.out.println("Dime el dia");
        int dia = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el mes");
        int mes = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el año");
        int año = scanner.nextInt();
        scanner.nextLine();

        boolean mesesval = mes == 1 && dia >= 1 && dia <= 31 || mes == 2 && dia >= 1 && dia <= 28 || mes == 3 && dia >= 1 && dia <= 31 || mes == 4 && dia >= 1 && dia <= 30 || mes == 5 && dia >= 1 && dia <= 31 || mes == 6 && dia >= 1 && dia <= 30 || mes == 7 && dia >= 1 && dia <= 31 || mes == 8 && dia >= 1 && dia <= 31 || mes == 9 && dia >= 1 && dia <= 30 || mes == 10 && dia >= 1 && dia <= 31 || mes == 1 && dia >= 11 && dia <= 30 || mes == 12 && dia >= 1 && dia <= 31;
        
        if (!mesesval) {
            System.out.println("Pon valores validos");
        } else {
            System.out.println("Bien la fecha es: " + dia + "/" + mes + "/" + año);
        }

    }
}