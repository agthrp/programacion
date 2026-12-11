package rp22;

import java.util.Scanner;

public class pruebas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedimos nombre y calificación
        System.out.print("Dime el nombre del empleado: ");
        String nombre = scanner.nextLine();

        System.out.print("Dime la calificación de " + nombre + " (1-10): ");
        int calif = scanner.nextInt();

        // Validamos la calificación
        if (calif < 1 || calif > 10) {
            System.out.println("La calificación no es válida. Debe estar entre 1 y 10.");
        } else {
            if (calif > 5) {
                // Si tiene buena calificación, preguntamos años de experiencia
                System.out.print("¿Cuántos años ha trabajado en la empresa? ");
                int añosEm = scanner.nextInt();

                if (añosEm > 5) {
                    System.out.println("Empleado valioso");
                } else {
                    System.out.println("Empleado regular");
                }
            } else {
                // Si la calificación es baja
                System.out.println("Empleado deficiente");
            }
        }

        scanner.close();
    }
}
