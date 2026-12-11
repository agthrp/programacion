import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar texto al usuario
        System.out.print("Introduce un texto: ");
        String texto = scanner.nextLine();

        // Eliminar espacios en blanco iniciales y finales
        String textoLimpio = texto.trim();

        // Comprobar si el texto está vacío
        if (textoLimpio.isEmpty()) {
            System.out.println("El texto está vacío tras eliminar los espacios.");
        } else {
            // Mostrar resultados
            System.out.println("Texto sin espacios iniciales ni finales: \"" + textoLimpio + "\"");
            System.out.println("Longitud final del texto: " + textoLimpio.length());

            // Buscar la primera y la última aparición de la letra 'a'
            int posicionPrimeraA = textoLimpio.indexOf('a');
            int posicionUltimaA = textoLimpio.lastIndexOf('a');

            if (posicionPrimeraA == -1) {
                // No hay ninguna letra 'a' en el texto
                System.out.println("La letra 'a' no aparece en el texto.");
            } else {
                // Mostrar las posiciones de la primera y última aparición de 'a'
                // Si sólo hay una 'a', ambas posiciones serán iguales
                System.out.println("Primera aparición de 'a': posición " + posicionPrimeraA);
                System.out.println("Última aparición de 'a': posición " + posicionUltimaA);
            }
        }

        // Cerrar el scanner
        scanner.close();
    }
}
