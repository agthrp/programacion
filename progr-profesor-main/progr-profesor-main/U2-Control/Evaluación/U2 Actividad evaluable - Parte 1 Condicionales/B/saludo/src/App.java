import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Escáner para entrada de datos
        Scanner scanner = new Scanner(System.in);

        // Solicita su nombre al usuario
        System.out.print("Introduzca su nombre... ");
        String nombre = scanner.nextLine();

        // Solicita su apellido al usuario
        System.out.print("Introduzca su apellido... ");
        String apellido = scanner.nextLine();

        if (nombre.equals("") || apellido.equals("") || nombre.equals(apellido)) {
            // Mensaje común para todos los casos de error
            System.out.println("Error: El nombre y el apellido no pueden estar vacíos.");
        } else {
            // Mensaje de bienvenida
            System.out.println("Bienvenido " + nombre + " " + apellido + "!!!");
        }

        // Cierre del escáner
        scanner.close();
    }
}
