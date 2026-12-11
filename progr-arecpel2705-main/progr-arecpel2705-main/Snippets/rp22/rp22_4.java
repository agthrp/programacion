package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nombre evento, num asistentes
        // asistentes > 50 entonces horas duracion
        // duracion > 3h entonces evento grande y largo
        // duracion 3 =< evento grande corto
        // asistentes < 50 evento peqe

        System.out.println("Dime el nombre del evento");
        String event = scanner.nextLine();

        System.out.println("Dime el numero de asistentes");
        int asis = scanner.nextInt();
        scanner.nextLine();

        if (asis > 50) {
            System.out.println("Dime las horas de duración");
            int hora = scanner.nextInt();
            scanner.nextLine();

            if (hora > 3) {
                System.out.println("Evento grande y largo");
            } else {
                System.out.println("Evento grande y corto");
            }
        } else {
            System.out.println("Evento pequeño");
        }
    }
}