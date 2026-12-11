import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar las dos palabras
        System.out.print("Introduce la primera palabra: ");
        String palabra1 = scanner.nextLine();

        System.out.print("Introduce la segunda palabra: ");
        String palabra2 = scanner.nextLine();

        // Comparar el contenido de las cadenas
        // Son dos objetos diferentes en memoria, por lo que '==' no es adecuado
        if (palabra1.equals(palabra2)) {
            System.out.println("Las dos palabras son IGUALES.");
        } else {
            System.out.println("Las dos palabras son DIFERENTES.");
        }

        // Cerrar el scanner
        scanner.close();
    }
}
