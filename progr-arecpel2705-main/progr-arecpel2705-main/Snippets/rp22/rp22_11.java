package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nombre curso, num creditos y duracion
        System.out.println("Dime el nombre de tu curso");
        String nombre = scanner.nextLine();

        System.out.println("Dime tu número de créditos");
        int cred = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime la duración en semanas");
        int dura = scanner.nextInt();
        scanner.nextLine();

        // clasificamos
        if (cred > 10 && dura > 12) {
            System.out.println("Curso avanzado");
        } else if (cred > 5) {
            System.out.println("Curso intermedio");
        } else if (cred <= 5) {
            System.out.println("Curso básico");
            if (dura < 6) {
                System.out.println("Curso corto");
            } else {
                System.out.println("Curso largo");
            }
        }
    }
}