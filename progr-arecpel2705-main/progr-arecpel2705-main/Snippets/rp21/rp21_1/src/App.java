import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // 2 cadenas de texto, comparar si son iguales y mensaje si si o no
        System.out.println("Dame la primera cadena de texto");
        String cad1 = scanner.nextLine();

        System.out.println("Dame la segunda cadena de texto");
        String cad2 = scanner.nextLine();

        if (cad1.equals(cad2)) {
            System.out.println("Son iguales");
        } else {
            System.out.println("No son iguales");
        }
    }
}
