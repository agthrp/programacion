package rp23;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp23_4{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nombre y cali (decimal)
        System.out.println("Dime tu nombre");
        String nombre = scanner.nextLine();
        System.out.println("Dime tu calificacion");
        double cali = scanner.nextDouble();
        scanner.nextLine();

        boolean calival = cali >= 0 && cali <= 10;

        if (!calival) {
            System.out.println("Introduzca valor valido");
        } else {
            System.out.println("Tu nota es: " + cali);
        }
    }
}