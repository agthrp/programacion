/* Desarrolla un programa que solicite al usuario tres palabras por teclado. El programa debe:
● Unir las palabras en una única cadena separadas por espacios.
● Sustituir una palabra concreta por otra (por ejemplo, "error" por "aviso").
● Mostrar el mensaje final en mayúsculas.
En este ejercicio deberás utilizar métodos de la clase String que permiten:
● Unir varias cadenas usando un separador común.
● Sustituir partes de una cadena por otro texto.
● Convertir una cadena a mayúsculas. */
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime la primera palabra");
        String palabra1 = sc.nextLine();

        System.out.println("Dime la segunda palabra");
        String palabra2 = sc.nextLine();

        System.out.println("Dime la tercera palabra");
        String palabra3 = sc.nextLine();
    }
}
