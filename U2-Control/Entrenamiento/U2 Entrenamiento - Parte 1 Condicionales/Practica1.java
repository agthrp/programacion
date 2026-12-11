import java.util.Scanner;

public class Practica1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduce la calificación de Programación:");
        int calificacion = scanner.nextInt();
        scanner.nextLine();

        if (calificacion >= 0 && calificacion < 5) {
            System.out.println("SUSPENSO");
        } else if (calificacion >= 5 && calificacion < 6) {
            System.out.println("APROBADO");
        } else if (calificacion >= 6 && calificacion < 7) {
            System.out.println("BIEN");
        } else if (calificacion >= 7 && calificacion < 9) {
            System.out.println("NOTABLE");
        } else if (calificacion >= 9 && calificacion <= 10) {
            System.out.println("SOBRESALIENTE");
        } else {
            System.out.println("ERROR");
        }

        scanner.close();
    }
}
