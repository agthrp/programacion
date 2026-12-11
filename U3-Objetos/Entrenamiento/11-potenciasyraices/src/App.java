import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar los números
        System.out.print("Introduce el valor de a... ");
        double a = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Introduce el valor de b... ");
        double b = scanner.nextDouble();
        scanner.nextLine();

        // Potencia
        double potencia = Math.pow(a, b);
        System.out.println("a elevado a b: " + potencia);

        // Raíces cuadradas
        calculaRaizCuadrada(a);
        calculaRaizCuadrada(b);

        // Cerrar el Scanner
        scanner.close();
    }

    private static void calculaRaizCuadrada(double numero) {
        if (numero >= 0) {
            System.out.println("Raíz cuadrada de " + numero + ": " + Math.sqrt(numero));
        } else {
            System.out.println("No se puede calcular la raíz cuadrada de " + numero + " (valor negativo).");
        }
    }
}
