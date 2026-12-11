package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp22_14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nombrecurso, duracion h, calificacion , coste
        System.out.println("Dime el nombre de tu curso");
        String nombre = scanner.nextLine();

        System.out.println("Dime la duración en horas");
        int hora = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el coste");
        int cost = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime tu calificacion promedia");
        int nota = scanner.nextInt();
        scanner.nextLine();

        // clasificamos
        if (hora > 20 && cost > 500) {
            if (nota >= 8) {
                System.out.println("Curso de calidad");
            } else {
                System.out.println("Curso aceptable");
            } 
            } else if ( hora <= 20) {
                if (cost > 300) {
                    System.out.println("Curso corto y costoso");
                } else {
                    System.out.println("Curso corto y economico");
                }
        }
    }
}