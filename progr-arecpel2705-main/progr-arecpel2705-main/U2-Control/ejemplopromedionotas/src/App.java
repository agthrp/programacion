import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in) ;
            
        // solicita 5 num al usu e imprimir la nota media

        int sumaNotas = 0;


        for (int i = 0; i < 5; i++) {
            System.out.println("Dame la tu nota");
            int nota = scanner.nextInt();
            scanner.nextLine();

            sumaNotas = sumaNotas + nota;
        }

        int promedio = sumaNotas / 5;
        System.out.println("La nota media es " + promedio);

        scanner.close();
    }
}
