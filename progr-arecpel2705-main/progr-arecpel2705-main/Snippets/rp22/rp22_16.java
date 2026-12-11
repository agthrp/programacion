package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp22_16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nombre, duracion meses, coste mensual, satisfaccion (1-10)
        System.out.println("Dime el nombre del servicio");
        String nombre = scanner.nextLine();
        
        System.out.println("Dime la duracion en meses");
        int dura = scanner.nextInt();
        scanner.nextInt();

        System.out.println("Dime el coste mensual");
        int coste = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime la satisfacción del 1 al 10");
        int satis = scanner.nextInt();
        scanner.nextLine();

        // determinamos la categoria
        if (dura > 12) {
            if (coste > 1000) {
                if (satis >= 8) {
                    System.out.println("Servicio premium a largo plazo");
                } else if (satis > 5 && satis < 8) {
                    System.out.println("Servicio aceptable a largo plazo");
                }
            } else if (coste <= 1000) {
                    System.out.println("Servicio economico a largo plazo");
            }
        } else {
            if (coste > 500) {
                System.out.println("Servicio corto y costoso");
            } else {
                if (satis >= 7) {
                    System.out.println("Servicio corto y satisfactorio");
                } else {
                    System.out.println("Servicio corto y requiere mejora");
                }
            }
        }
    }
}