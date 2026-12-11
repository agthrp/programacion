import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Ej1. Ejerciceo promedio notas
        // Escribe un programa que lea las calificaciones de tus estudiantes y calcule el
        // promedio utilizando una variable acumuladora

        int sumaNota = 0;

        System.out.print("Dime cuantas notas vas a decir:");
        int num = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < num; i++) {
            System.out.print("Dame tu nota: ");
            int nota = scanner.nextInt();
            scanner.nextLine();

            sumaNota = sumaNota + nota;
        }

        int promedio = sumaNota / num;
        System.out.println("Tu promedio es: " + promedio);
    }
}
