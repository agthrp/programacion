/*Proyecto 2-busquedatexto
Escribe un programa que pida al usuario una palabra o conjunto de palabras por teclado. A
continuación debe solicitar un patrón de búsqueda e indicar si el texto introducido
inicialmente contiene el patrón de búsqueda. Ten presente que no se debe diferenciar entre
mayúsculas y minúsculas.
En este ejercicio deberás utilizar métodos de la clase String que permiten:
● Comprobar si una cadena contiene otra cadena.
● Convertir una cadena de texto a minúsculas/mayúsculas */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Pon el texto:");
        String texto = sc.nextLine();

        System.out.println("Pon el patron:");
        String patron = sc.nextLine();

        String minuscula = texto.toLowerCase();
        String minuscula2 = patron.toLowerCase();

        if (minuscula.contains(minuscula2)) {
            System.out.println("Contiene patron");
        } else {
            System.out.println("No tiene patron");
        }

        sc.close();
    }
}
