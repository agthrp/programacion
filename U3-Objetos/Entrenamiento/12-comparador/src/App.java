import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar los tres números
        System.out.print("Introduce el primer número... ");
        double numero1 = scanner.nextDouble();

        System.out.print("Introduce el segundo número... ");
        double numero2 = scanner.nextDouble();

        System.out.print("Introduce el tercer número... ");
        double numero3 = scanner.nextDouble();

        // Calcular el mayor y el menor
        // Los métodos utilizados sólo tienen dos parámetros, por lo que se anidan llamadas
        // (también puede hacerse con condicionales)
        double mayor = Math.max(numero1, Math.max(numero2, numero3));
        double menor = Math.min(numero1, Math.min(numero2, numero3));

        // Mostrar resultados
        System.out.println("El mayor de los tres números es: " + mayor);
        System.out.println("El menor de los tres números es: " + menor);

        // Cerrar el scanner
        scanner.close();
    }
}
