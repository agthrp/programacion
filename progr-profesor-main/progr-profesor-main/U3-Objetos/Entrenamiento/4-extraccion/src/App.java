import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar texto al usuario
        System.out.print("Introduce una palabra o texto: ");
        String texto = scanner.nextLine();

        // Obtener los tres primeros caracteres
        String primerosTres = texto.substring(0, 3);

        // Obtener los tres últimos caracteres
        int longitud = texto.length();
        String ultimosTres = texto.substring(longitud - 3, longitud);

        // Mostrar resultados
        System.out.println("Tres primeros caracteres: " + primerosTres);
        System.out.println("Tres últimos caracteres: " + ultimosTres);

        // Cerrar el scanner
        scanner.close();
    }
}
