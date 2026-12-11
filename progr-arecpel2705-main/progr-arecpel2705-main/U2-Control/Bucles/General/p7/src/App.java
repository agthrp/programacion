import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
                Scanner scanner = new Scanner(System.in);

        // Realiza el control de acceso a una caja fuerte. La combinación será un
        // número de 4 cifras. El programa nos pedirá la combinación para abrirla. Si no
        // acertamos, se nos mostrará el mensaje “Lo siento, esa no es la combinación”
        // y si acertamos se nos dirá “La caja fuerte se ha abierto satisfactoriamente”.
        // Tendremos cuatro oportunidades para abrir la caja fuerte.

        int numero = 0;
        int combinacion = 1234;
        int i = 4;

        while (numero != combinacion && i > 0) {
            System.out.println("Ingrese la combinación de 4 dígitos");
            numero = scanner.nextInt();
            scanner.nextLine();

            if (numero < 1000 || numero > 10000) {
                i = i - 1;
                System.out.println("El número debe de tener 4 dígitos, te quedan " + i + " intentos");
            } else if (numero != combinacion && numero > 1000 && numero < 10000) {
                i = i - 1;
                System.out.println("Lo siento, esa no es la combinación, te quedan " + i + " intentos");

            } else if (i == 0) {
                System.out.println("Se acabaron tus intentos");
            }
        }
        
        System.out.println("La caja fuerte se ha abierto satisfactoriamente");

        scanner.close();
        }
}
