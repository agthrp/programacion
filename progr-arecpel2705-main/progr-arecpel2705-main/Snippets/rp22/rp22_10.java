package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // clasificar vehiculos segun edad
        // pedir tipo,edad en años
        System.out.println("Dime tu tipo de vehículo");
        String tipo = scanner.nextLine();
        System.out.println("Dime la edad del vehículo");
        int edad = scanner.nextInt();
        scanner.nextLine();

        // hacemos los casos segun la edad
        if (edad > 15) {
            System.out.println("Vehículo Clásico");
            if (tipo.equals("coche")) {
                System.out.println("Cobertura especial para coches clásicos");
            } else if (tipo.equals("moto")) {
                System.out.println("Cobertura especial para motos clásicas");
            } else {
                System.out.println("No cobertura");
            }
        } else if (edad > 5 && edad < 15) {
            System.out.println("Vehículo moderno");
        } else {
            System.out.println("Vehículo nuevo");
        }
    }
}
