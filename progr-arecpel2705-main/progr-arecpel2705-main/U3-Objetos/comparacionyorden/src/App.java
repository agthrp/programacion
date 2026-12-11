/*Escribe un programa que pida al usuario dos palabras por teclado. El programa debe:
● Indicar si ambas palabras son iguales.
● Determinar cuál de las dos palabras va antes alfabéticamente.
● Mostrar el resultado utilizando un mensaje correctamente formateado.
En este ejercicio deberás utilizar métodos de la clase String que permiten:
● Comparar el contenido de dos cadenas.
● Comparar dos cadenas según su orden alfabético.
● Crear cadenas de texto formateadas */
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime la primera palabra");
        String palabra1 = sc.nextLine();

        System.out.println("Dime la segunda palabra");
        String palabra2 = sc.nextLine();

        // Comparamos alfabeticamente
        int comparacion = palabra1.compareTo(palabra2);

        // Como son con cadenas de texto formateadas, hay que crear una variable
        String resultado;

        if (comparacion == 0){
            resultado = String.format("Las palabras \"%s\" y \"%s\" son iguales", palabra1, palabra2);
        }  else if (comparacion < 0) {
            resultado =  String.format("La palabra \"%s\" va antes que la palabra \"%s\"", palabra1, palabra2);
        } else {
            resultado =  String.format("La palabra \"%s\" va después que la palabra \"%s\"", palabra1, palabra2);
        }

        System.out.println(resultado);

        sc.close();
    }
}
