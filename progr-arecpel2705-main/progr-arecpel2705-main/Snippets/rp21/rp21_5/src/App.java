import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // 1 cad texto, determinat long y par o impar

        System.out.println("Dime una cadena de texto");
        String cad = scanner.nextLine();

        int cadtam = cad.length();

        int resto = cadtam%2;

        if (resto == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("Es impar");
        }
        }
}
