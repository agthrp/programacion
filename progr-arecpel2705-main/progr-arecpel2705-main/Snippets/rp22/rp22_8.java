package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nombre clint y total gastado
        System.out.println("Dime tu nombre");
        String nombre = scanner.nextLine();

        System.out.println("Dime el total gastado");
        int total = scanner.nextInt();
        scanner.nextLine();

        // ponemos q sea siempre mayor q 0
        if (total >= 0) {
            if (total >= 1000) {
                System.out.println("Cliente Premium");
                System.out.println("Cuantos puntos tienes?");
                int puntos = scanner.nextInt();
                scanner.nextLine();

                if (puntos > 500) {
                    System.out.println("Has ganado un viaje");
                } else {
                    System.out.println("Sigue comprando para alcanzar el viaje");
                }
            } else if (total >= 500) {
                System.out.println("Ciete oro");
            } else if (total >= 100) {
                System.out.println("Cliente plata");
            } else {
                System.out.println("Cliente regular");
            }
        } else {
            System.out.println("Introduzca un valor válido");
        }
    }
}