package tema_1;

import java.util.Scanner;

public class Practica1_e {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ejerciceo de que con scaner consigamos el nombre completo
        System.out.println("Dime tu nombre");
        String nombre = scanner.nextLine();

        System.out.println("Dime tu primer apellido");
        String apellido1 = scanner.nextLine();

        System.out.println("Dime tu segundo apellido");
        String apellido2 = scanner.nextLine();

        // importante el ";"
        //Preguntamos la edad
        System.out.println("Dime tu edad");
        int edad = scanner.nextInt();

        // Hay que tener cuidado con los espacios y los +
        System.out.println("Tu nombre completo es " + nombre + " " + apellido1 + " " + apellido2 + " " + "y tu edad es" + " " + edad);
    }
}