package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp22_13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // clas segun años old
        // nombre, antiguedad,gasto y tipo

        System.out.println("Dime tu nombre ");
        String nombre = scanner.nextLine();

        System.out.println("Dime tu antigüedad en años");
        int antig = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime tu gasto total");
        int gast = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime que tipo de cliente eres (Vip, Regular o Potencial)");
        String tipo = scanner.nextLine();


        // ahora los clasificamos
        if (tipo.equals("vip") && antig > 5) {
            if (gast > 10000) {
                System.out.println("Cliente vip preferencial");
            } else if (gast > 5000 && gast < 10000) {
                System.out.println("Cliente vip estandar");
            }
        } else if (tipo.equals("regular")) {
            if (antig > 3) {
                System.out.println("Cliente regular antiguo");
            } else {
                System.out.println("Cliente regular nuevo");
            }
        } else if (tipo.equals("potencial")) {
            if (gast > 2000) {
                System.out.println("Cliente potencial interesado");
            } else {
                System.out.println("Cliente potencial por evaluar");
            }
        } else {
            System.out.println("Introduce un valor válido");
        }
    }
}