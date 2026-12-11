import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // cad texto, y ver si tne @ o # y mensaje
        System.out.println("Dame una cadena de texto");
        String cad = scanner.nextLine();

        if (cad.contains("@")) {
            System.out.println("La cadena de texto contiene @");
        } else if (cad.contains("#")) {
            System.out.println("La cadena de texto contiene #");
        } else {
            System.out.println("la cadena de texto no contiene @ ni #");
        }
    }
}
