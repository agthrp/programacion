import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar las dos palabras
        System.out.print("Introduce la primera palabra... ");
        String palabra1 = scanner.nextLine();

        System.out.print("Introduce la segunda palabra... ");
        String palabra2 = scanner.nextLine();

        // Comparar alfabéticamente
        int comparacion = palabra1.compareTo(palabra2);

        String resultado;

        // Mostrar resultados
        if (comparacion == 0) {
            // Las palabras son iguales
            resultado = String.format("Las palabras \"%s\" y \"%s\" son iguales.", palabra1, palabra2);
        } else if (comparacion < 0) {
            // La primera palabra va antes alfabéticamente
            resultado = String.format("La palabra \"%s\" va antes alfabéticamente que \"%s\".", palabra1, palabra2);
        } else {
            // La primera palabra va después alfabéticamente
            resultado = String.format("La palabra \"%s\" va después alfabéticamente que \"%s\".", palabra1, palabra2);
        }

        // Imprimir el resultado
        System.out.println(resultado);

        // Cerrar el scanner
        scanner.close();
    }
}