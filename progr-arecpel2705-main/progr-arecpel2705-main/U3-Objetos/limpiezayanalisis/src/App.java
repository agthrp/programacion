import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * Desarrolla un programa que solicite al usuario un texto por teclado. El
         * programa debe:
         * ● Eliminar los espacios en blanco al principio y al final del texto.
         * ● Comprobar si el texto está vacío tras eliminar los espacios.
         * ● Mostrar la posición de la primera y de la última aparición de la letra 'a'.
         * ● Mostrar la longitud final del texto.
         * Cada resultado debe mostrarse con un mensaje claro por pantalla.
         * Para resolver este ejercicio deberás utilizar métodos de la clase String que
         * permiten:
         * ● Eliminar espacios en blanco iniciales y finales.
         * ● Comprobar si una cadena está vacía.
         * ● Obtener la longitud de una cadena.
         * ● Localizar la primera y la última aparición de un carácter dentro de un
         * texto
         */

        System.out.println("Dime un texto");
        String texto = sc.nextLine();

        // limpiar el texto de espacios vacios
        String textoLimpio =  texto.trim();

        if (textoLimpio.isEmpty()) {
            System.out.println("El texto está vacío (o solo contenía espacios).");
        } else {
            System.out.println("--- Resultados del Análisis ---");
        }
            
            // Mostrar longitud final
            System.out.println("Longitud del texto (sin espacios extra): " + textoLimpio.length());

            // Localizar la primera y última aparición de la letra 'a'
            // Nota: Se busca tanto 'a' minúscula como 'A' opcionalmente, pero el estándar pide 'a'.
            int primeraA = textoLimpio.indexOf('a');
            int ultimaA = textoLimpio.lastIndexOf('a');

            if (primeraA != -1) {
                System.out.println("La primera 'a' aparece en la posición: " + primeraA);
                System.out.println("La última 'a' aparece en la posición: " + ultimaA);
            } else {
                System.out.println("La letra 'a' no se encuentra en el texto.");
            }

        sc.close();
    }
}
