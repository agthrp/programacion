import java.time.format.SignStyle;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // 2 cad de texto, comparar longitud
        // mensaje de cual es mas larga o si son del mismo tamaño
        System.out.println("Dame la primera cadena de texto");
        String cad1 = scanner.nextLine();

        System.out.println("Dame la segunda cadena de texto");
        String cad2 = scanner.nextLine();

        int cad1tam = cad1.length();
        int cad2tam = cad2.length();

        if (cad1tam > cad2tam) {
            System.out.println("La primera cadena de texto es mas grande");
        } else if (cad2tam > cad1tam) {
            System.out.println("La segunda cadena de texto es mas grande");
        } else {
            System.out.println("Son iguales de grande");
        }
    }
}
