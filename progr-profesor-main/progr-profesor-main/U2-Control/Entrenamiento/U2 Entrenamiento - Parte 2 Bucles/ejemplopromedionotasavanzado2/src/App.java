// Solicita al usuario calificaciones hasta que el usuario
// introduzca 0. Imprime la nota media (sin contar el 0).

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int sumaCalificaciones = 0;
        int numeroCalificaciones = 0;

        System.out.println("Introduzca una calificación (0 para terminar): ");
        int calificacion = scanner.nextInt();
        scanner.nextLine();

        while (calificacion > 0) {
            sumaCalificaciones = sumaCalificaciones + calificacion;
            numeroCalificaciones++;
            System.out.println("Acaba de introducir la calificación nº" + numeroCalificaciones);

            System.out.println("Introduzca una calificación (0 para terminar): ");
            calificacion = scanner.nextInt();
            scanner.nextLine();
        }

        if (numeroCalificaciones == 0) {
            System.out.println("No se puede calcular la nota media.");
        } else {
            int notaMedia = sumaCalificaciones / numeroCalificaciones;
            System.out.println("La nota media es " + notaMedia);
        }

        scanner.close();
    }
}
