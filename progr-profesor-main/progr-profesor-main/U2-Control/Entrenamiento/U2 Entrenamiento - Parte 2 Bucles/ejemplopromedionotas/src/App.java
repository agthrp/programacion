// Solicita 5 calificaciones al usuario e imprime la nota media.

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int sumaCalificaciones = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Introduzca una calificación: ");
            int calificacion = scanner.nextInt();
            scanner.nextLine();
            sumaCalificaciones = sumaCalificaciones + calificacion;
        }

        int promedio = sumaCalificaciones / 5;
        System.out.println("La nota media es " + promedio);

        scanner.close();
    }
}
