// Solicita al usuario el número de calificaciones a introducir.
// Posteriormente introduce las calificaciones e imprime la nota media.

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduzca el número de calificaciones: ");
        int numeroCalificaciones = scanner.nextInt();
        scanner.nextLine();

        int sumaCalificaciones = 0;

        for (int i = 1; i <= numeroCalificaciones; i++) {
            System.out.print("Introduzca una calificación: ");
            int calificacion = scanner.nextInt();
            scanner.nextLine();
            sumaCalificaciones = sumaCalificaciones + calificacion;
        }

        int promedio = sumaCalificaciones / numeroCalificaciones;
        System.out.println("La nota media es " + promedio);

        scanner.close();
    }
}
