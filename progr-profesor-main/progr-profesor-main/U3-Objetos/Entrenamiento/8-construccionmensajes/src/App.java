import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar las tres palabras
        System.out.print("Introduce la primera palabra: ");
        String palabra1 = scanner.nextLine();

        System.out.print("Introduce la segunda palabra: ");
        String palabra2 = scanner.nextLine();

        System.out.print("Introduce la tercera palabra: ");
        String palabra3 = scanner.nextLine();

        // Unir las palabras separadas por espacios
        String textoUnido = String.join(" ", palabra1, palabra2, palabra3);

        // Sustituir una palabra por otra
        String textoModificado = textoUnido.replace("error", "aviso");

        // Convertir el resultado a mayúsculas
        String textoFinal = textoModificado.toUpperCase();

        // Mostrar resultado
        System.out.println("Mensaje final:");
        System.out.println(textoFinal);

        // Cerrar el scanner
        scanner.close();
    }
}
