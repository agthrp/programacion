import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * Crea un programa que pida al usuario una palabra o texto y muestre por
         * pantalla:
         * ● Los tres primeros caracteres de la palabra.
         * ● Los tres últimos caracteres de la palabra.
         * Puedes asumir que la palabra introducida tendrá al menos tres caracteres.
         * Para este ejercicio deberás utilizar métodos de la clase String que permiten:
         * ● Obtener fragmentos de una cadena a partir de posiciones inicial y final.
         * ● Obtener la longitud total de la cadena para calcular posiciones.
         */

        System.out.println("Dime unapalabra o texto");
        String texto = sc.nextLine();
        System.out.println(texto.substring(0, 3));
        System.out.println(texto.substring(texto.length() - 3, texto.length()));
        
        sc.close();
    }
}
