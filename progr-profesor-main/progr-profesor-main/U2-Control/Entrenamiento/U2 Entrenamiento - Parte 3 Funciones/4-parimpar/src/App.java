import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int numero;

        do {
            System.out.print("Indique un número (o 0 para terminar)... ");
            numero = scanner.nextInt();
            scanner.nextLine();

            if (numero != 0) {
                if (esPar(numero)) {
                    System.out.println("PAR");
                }
                else {
                    System.out.println("IMPAR");
                }
            }

        } while (numero != 0);
        scanner.close();
    }

    private static boolean esPar(int numero) {
        boolean esPar;
        if (numero % 2 == 0) {
            esPar = true;
        }
        else {
            esPar = false;
        }
        return esPar;
    }
}
