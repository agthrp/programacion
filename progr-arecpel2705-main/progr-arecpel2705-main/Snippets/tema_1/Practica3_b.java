package tema_1;

import java.util.Scanner;

public class Practica3_b {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 3 notas, nombre alumno, y si la nota supera 5 aprueba y sino suspende

        System.out.println("Dime un nombre");
        String nombre = scanner.nextLine();

        System.out.println("Introduza su primera nota");
        int nota1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Introduza su segunda nota");
        int nota2 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Introduza su tercera nota");
        int nota3 = scanner.nextInt();
        scanner.nextLine();

        int media = (nota1 + nota2 + nota3) / 3;

        if (media >= 5 && media <= 10) {
            System.out.println(nombre + " ha aprobado");
        }

        else if (media < 5 && media >= 0) {
            System.out.println(nombre + " ha suspendido");
        }

        else {
            System.out.println("Error");
        }
    }
}