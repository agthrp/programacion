import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar texto al usuario
        System.out.print("Introduce un texto: ");
        String texto = scanner.nextLine();

        // Solicitar patrón de búsqueda
        System.out.print("Introduce un patrón de búsqueda: ");
        String patron = scanner.nextLine();

        // Convertir ambos a minúsculas para ignorar mayúsculas/minúsculas
        String textoMinusculas = texto.toLowerCase();
        String patronMinusculas = patron.toLowerCase();

        // Comprobar si el texto contiene el patrón
        boolean contiene = textoMinusculas.contains(patronMinusculas);

        // Mostrar resultado
        if (contiene) {
            System.out.println("El texto contiene el patrón de búsqueda.");
        } else {
            System.out.println("El texto NO contiene el patrón de búsqueda.");
        }

        scanner.close();
    }
}
