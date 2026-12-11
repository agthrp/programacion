package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // pedimos el nombre y su nota final
        System.out.println("Dime tu nombre");
        String nombre = scanner.nextLine();

        System.out.println("Dime tu nota final");
        int nota = scanner.nextInt();
        scanner.nextLine();

        // si nota => 5 preguntar (1 si 0 no)
        if (nota >= 5) {
            System.out.println("Has participado en actividades extracurriculares?");
            int resp = scanner.nextInt();
            scanner.nextLine();
            
            if (resp == 1) {
                System.out.println("Estudiante activo y aprobado");
            } else if (resp == 0) {
                System.out.println("Estudiante aprobado");
            } else {
                System.out.println("Introduzca un valor valido");
            }
        } else {
            System.out.println("Estudiante suspendo");
        }
    }
}