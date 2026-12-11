import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar la palabra al usuario
        System.out.print("Introduce una palabra: ");
        String palabra = scanner.nextLine();

        // Obtener los cuatro primeros caracteres
        String primerosCuatro = palabra.substring(0, 4);

        // Obtener los cuatro últimos caracteres
        int longitud = palabra.length();
        String ultimosCuatro = palabra.substring(longitud - 4, longitud);

        // Mostrar resultados
        System.out.println("Cuatro primeros caracteres: " + primerosCuatro);
        System.out.println("Cuatro últimos caracteres: " + ultimosCuatro);

        // Cerrar el scanner
        scanner.close();
    }
}
