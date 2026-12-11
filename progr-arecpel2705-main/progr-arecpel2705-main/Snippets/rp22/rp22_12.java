package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp22_12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // tiempo, costo y complejidad (1-10)
        System.out.println("Dime el tiempo que has dedicado");
        int temp = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el costo");
        int cost = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime la complejidad del 1 al 10");
        int comp = scanner.nextInt();
        scanner.nextLine();

        // ponemos los valores
        if (cost > 5000 && comp > 8) {
            if (temp < 200) {
                System.out.println("Proyecto de alto riesgo");
            } else if (temp >= 200 && temp <= 400) {
                System.out.println("Proyecto riesgoso");
            }
        } else if (cost > 3000 && cost < 5000) {
            if (comp > 5) {
                System.out.println("Proyecto moderado");
            } else {
                System.out.println("Proyecto económico");
            }
        }else {
            if (temp < 100) {
                System.out.println("Proyecto ideal");
            } else if (temp >= 100 && temp < 300) {
                System.out.println("Proyecto asequible");
            } else {
                System.out.println("Proyecto demasiado largo");
            }
        }
    }
}
