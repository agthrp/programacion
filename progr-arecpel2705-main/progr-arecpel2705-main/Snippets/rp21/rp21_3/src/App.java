import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        // 1 cad text y una palabra 
        // ver si acaban por lo mismo

        System.out.println("Dime una cadeta de texto");
        String cad = scanner.nextLine();

        System.out.println("Dime una palabra");
        String pal = scanner.nextLine();

        if (cad.endsWith(pal)) {
            System.out.println("Acaban por lo mismo");
        } else {
            System.out.println("No acaba por lo mismo");
        }
    }
}
