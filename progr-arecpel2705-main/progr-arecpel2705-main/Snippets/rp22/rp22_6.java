package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nombre del proyect y puntuacion del 1-10
        System.out.println("Dime el nombre del proyecto");
        String nombre = scanner.nextLine();

        System.out.println("Dime la puntuacion del 1 al 10");
        int punt = scanner.nextInt();
        scanner.nextLine();

        // Segun la puntuacion
        if (punt >= 0 && punt <= 10) {
            if (punt > 8 && punt <= 10) {
                System.out.println("Proyecto excelente");
            } else if (punt > 5 && punt < 8) {
                System.out.println("Proyecto bueno");
            } else if (punt > 3 && punt < 5) {
                System.out.println("Proyecto regular");
            } else if (punt < 3 && punt >= 0) {
                System.out.println("Proyecto rechazado");
            } 
        } else {
            System.out.println("Introduzca un valor válido");
        }
    }
}