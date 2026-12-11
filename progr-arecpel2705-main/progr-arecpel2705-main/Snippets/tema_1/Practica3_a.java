package tema_1;

import java.util.Scanner;

public class Practica3_a {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // poner dias de la semana y decir si es festivo

        System.out.println("Dime un dia de la semana");
        String dia = scanner.nextLine();

        // Ahora los dias de la semana
        if (dia.equals("Lunes")) {
            System.out.println("Dia lectivo");
        }

        // Si ponemos if en todo, es que son 2 condicionales separados
        // y si la 1a falla, ira a la siguiente

        // if (dia.equals("Martes")) {
        else if (dia.equals("Martes")) {
            System.out.println("Dia lectivo");
        }

        else if (dia.equals("Miércoles")) {
            System.out.println("Dia lectivo");
        }

        else if (dia.equals("Jueves")) {
            System.out.println("Dia lectivo");
        }

        else if (dia.equals("Viernes")) {
            System.out.println("Dia lectivo");
        }

        else if (dia.equals("Sábado")) {
            System.out.println("Dia no lectivo");
        }

        else if (dia.equals("Domingo")) {
            System.out.println("Dia no lectivo");
        }

        else {
            System.out.println("Error");
        }
    }
}
