package tema_1;

import java.util.Scanner;

public class Practica2_c {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //hacer 2 cadenas de texto
        System.out.println("Introduce la primera cadena");
        String cad1 = scanner.nextLine();

        System.out.println("Introduce la segunda cadena");
        String cad2 = scanner.nextLine();

        // Para comparar cadenas (texto), es cad1.equals(otraczdena)
        if (cad1.equals(cad2)) {
            System.out.println("Las cadenas son iguales");
        }
        else {
            System.out.println("El texto es distinto");
        }
        System.out.println("Fin del programa");
    }
}
