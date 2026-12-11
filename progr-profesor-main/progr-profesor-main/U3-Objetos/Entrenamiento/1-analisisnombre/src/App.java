import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar el nombre al usuario
        System.out.print("Introduce tu nombre... ");
        String nombre = scanner.nextLine();

        // Número total de caracteres
        int longitudNombre = nombre.length();

        // Nombre en mayúsculas
        String nombreMayusculas = nombre.toUpperCase();

        // Primer y último carácter
        char primerCaracter = nombre.charAt(0);
        char ultimoCaracter = nombre.charAt(nombre.length() - 1);

        // Alternativamente, usando substring:
        //String primerCaracter = nombre.substring(0, 1);
        //String ultimoCaracter = nombre.substring(nombre.length() - 1, nombre.length());

        // Mostrar resultados
        System.out.println("Número total de caracteres: " + longitudNombre);
        System.out.println("Nombre en mayúsculas: " + nombreMayusculas);
        System.out.println("Primer carácter: " + primerCaracter);
        System.out.println("Último carácter: " + ultimoCaracter);

        scanner.close();
    }
}
