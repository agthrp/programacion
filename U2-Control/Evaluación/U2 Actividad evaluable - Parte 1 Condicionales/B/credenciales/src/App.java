import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Escáner para entrada de datos
        Scanner scanner = new Scanner(System.in);

        // Solicita el nombre de usuario
        System.out.print("Introduzca el nombre de usuario... ");
        String login = scanner.nextLine();

        // Solicita la contraseña de usuario
        System.out.print("Introduzca la contraseña de usuario... ");
        String password = scanner.nextLine();

        boolean passwordContieneAlgunSimboloEspecial = password.contains("*") || password.contains("-") || password.contains("_") || password.contains("&");

        if (login.length() < 9 || login.length() > 13) {
            // El nombre de usuario no cumple con la longitud requerida
            System.out.println("El nombre de usuario debe tener entre 9 y 13 caracteres.");
        }
        else if (password.length() < 9 || password.length() > 17) {
            // La contraseña de usuario no cumple con la longitud requerida
            System.out.println("La contraseña de usuario debe tener entre 9 y 17 caracteres.");
        }
        else if (!passwordContieneAlgunSimboloEspecial) {
            // La contraseña de usuario no contiene ningún símbolo especial requerido
            System.out.println("La contraseña de usuario debe contener al menos uno de los siguientes símbolos especiales: '*', '-', '_' o '&'.");
        }
        else {
            // Las credenciales son seguras
            System.out.println("Las credenciales son seguras.");
        }

        // Cierre del escáner
        scanner.close();
    }
}
