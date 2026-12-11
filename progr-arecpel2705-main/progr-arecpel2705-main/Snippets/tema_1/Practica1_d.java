package tema_1;

import java.util.Scanner;

public class Practica1_d {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ejerciceo de que con scaner consigamos el nombre completo
        System.out.println("Tu nombre es");
        String nombre = scanner.nextLine();

        System.out.println("Tu primer apellido es");
        String apellido1 = scanner.nextLine();

        System.out.println("Tu segundo apellido es");
        String apellido2 = scanner.nextLine();

        // Hay que tener cuidado con los espacios y los +
        System.out.println("Tu nombre completo es " + nombre + " " + apellido1 + " " + apellido2);
    }
}
