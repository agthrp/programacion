import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        
        /*
         * Si queremos detener nuestro programa a la espera de la pulsación de ENTER por
         * parte del usuario podemos añadir a nuestro código las siguientes líneas:
         */

        System.out.print("Pulse ENTER para continuar...");
        scanner.nextLine();

        /*
         * Fijaos que simplemente lo que hacemos es pedir una cadena de caracteres pero
         * no almacenarla en ningún sitio.
         */

         scanner.close();
    }
}
