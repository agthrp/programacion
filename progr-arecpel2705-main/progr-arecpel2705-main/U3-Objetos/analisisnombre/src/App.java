/* Proyecto 1-analisisnombre
Desarrolla una pequeña aplicación que solicite al usuario su nombre por teclado para a
continuación mostrar por pantalla:
● El número total de caracteres que tiene el nombre.
● El nombre completo escrito en mayúsculas.
● El primer y el último carácter del nombre.
El programa debe mostrar cada resultado en una línea distinta y con un mensaje
descriptivo.
Para resolver este ejercicio deberás utilizar métodos propios de la clase String que
permiten:
● Obtener la longitud de una cadena de texto.
● Convertir una cadena a mayúsculas.
● Acceder a un carácter concreto de la cadena a partir de su posición. */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime tu nombre");
        String nombre = sc.nextLine();

        System.out.println("La longitud es de: " + nombre.length());
        System.out.println("El nombre todo en mayusculas es: " + nombre.toUpperCase());
        System.out.println("El primer caracter es: " + nombre.substring(0, 1) + " y acaba en: " + nombre.substring(nombre.length() - 1, nombre.length()));

        sc.close();
    }
}
