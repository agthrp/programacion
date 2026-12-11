package tema_1;

import java.util.Scanner;

public class Practica2_d {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    
        // pedir calificacion en el modulo de programacion
        // <5 suspenso/// 5-6 aprobado/// 6-7 bien //// 7-9 notable /// 9-10 sobresaliente /// negativo Error /// > 10 ERROR
        System.out.println("Dime tu calificacion");
        int nota = scanner.nextInt();
        scanner.nextLine();

        // el "||" es oooooooo
        if (nota >= 0 && nota < 5) {
            System.out.println("Suspenso");
        }

        else if (nota >= 5 && nota < 6) {
            System.out.println("Aprobado");
        }

        else if (nota >= 6 && nota < 7) {
            System.out.println("Bien");
        }

        else if (nota >= 7 && nota < 9) {
            System.out.println("Notable");
        }

        else if (nota >= 9 && nota < 10 || nota == 10) {
            System.out.println("Sobresaliente");
        }

        else {
            System.out.println("Error");
        }

    }
}
