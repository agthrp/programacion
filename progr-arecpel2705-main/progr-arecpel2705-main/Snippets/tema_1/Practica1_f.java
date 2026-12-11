package tema_1;

import java.util.Scanner;

public class Practica1_f {
    public static void main(String[] args) {
        // Ejerciceo de 3 numeros por teclado , pregunte dia mes año y que pregunte el signo zodiacal
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dime tu dia de nacimiento");
        int dia = scanner.nextInt();
        scanner.nextLine(); //siempre que hagamos un nextInt ponemos luego SIEMPRE un nextLine

        System.out.println("Dime tu mes de nacimiento");
        int mes = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime tu año de nacimiento");
        int año = scanner.nextInt();
        scanner.nextLine(); 

        System.out.println("Dime tu signo zodiacal");
        String zodiaco = scanner.nextLine();

        System.out.println("Tu fecha de nacimiento es " + dia + "/" + mes + "/" + año + " " + "y tu signo zodiacal es " + zodiaco);
        // Si no lo separamos bien se juntan los numeros
    }
}
