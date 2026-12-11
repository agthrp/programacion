/* Crea un programa que solicite al usuario el nombre de un archivo. El programa debe:
● Comprobar si el nombre comienza por un prefijo concreto (por ejemplo, "doc").
● Comprobar si el nombre termina con la extensión .txt.
● Indicar la posición del primer y del último punto (.) dentro del nombre.
● Mostrar el nombre del archivo sin la extensión.
Para resolver este ejercicio deberás utilizar métodos de la clase String que permiten:
● Comprobar si una cadena comienza o termina por un texto determinado.
● Localizar la posición de un carácter dentro de una cadena.
● Extraer fragmentos de una cadena a partir de posiciones calculadas.*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime el nombre de un archivo");
        String nombre = sc.nextLine();

         // Comprobar prefijo y extensión
        boolean empiezaPorDoc = nombre.startsWith("doc");
        boolean terminaEnTxt = nombre.endsWith(".txt");

        // Localizar puntos
        int primerPunto = nombre.indexOf('.');
        int ultimoPunto = nombre.lastIndexOf('.');

        // Obtener nombre sin extensión (si existe punto). Por defecto el nombre tal y como llega
        String nombreSinExtension = nombre;
        if (ultimoPunto != -1) {
            nombreSinExtension = nombre.substring(0, ultimoPunto);
        }

        // Mostrar resultados
        System.out.println("Empieza por \"doc\": " + (empiezaPorDoc ? "Sí" : "No"));
        System.out.println("Termina en .txt: " + (terminaEnTxt ? "Sí" : "No"));
        System.out.println("Posición del primer punto: " + (primerPunto != -1 ? primerPunto : "No encontrado"));
        System.out.println("Posición del último punto: " + (ultimoPunto != -1 ? ultimoPunto : "No encontrado"));
        System.out.println("Nombre sin extensión: " + nombreSinExtension);

        // Cerrar el scanner
        sc.close();
    }
}
