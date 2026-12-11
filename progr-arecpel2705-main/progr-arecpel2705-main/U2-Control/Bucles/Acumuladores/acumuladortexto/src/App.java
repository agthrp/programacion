/* Escribe un programa que solicite al usu un lote de palabras (una a una). Cuando el usuario
introduzca un retorno de carro sin texto, entonces se mostrará por pantalla la concatecación
de todas las palabras introducidas.
 */
import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        String acumulador = "";

        boolean primeravuelta = true; // esto "enciende" la primera vuelta

        System.out.print("Introduzca una palabra: ");
        String palabra = sc.nextLine();

        while (!palabra.equals("")) {
            if (primeravuelta) {
                acumulador = palabra;
                primeravuelta = false; // esto hace que cuando se haga esta condicion no se haga a las siguientes vueltas
            } else {
                acumulador = acumulador + " " + palabra;
            }
            acumulador = acumulador + " " + palabra;

            System.out.print("Introduzca una palabra: ");
            palabra = sc.nextLine();
        }

        System.out.println(acumulador);

        sc.close();
    }
}
