import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear objeto Scanner para entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar número decimal
        System.out.print("Introduce un número decimal... ");
        double numero = scanner.nextDouble();
        scanner.nextLine();

        // Cálculos usando la clase Math. Todos los métodos usados son estáticos, fíjate en el uso.
        double valorAbsoluto = Math.abs(numero);
        // El tipo básico long es un int más grande. Lo usamos porque Math.round devuelve un long.
        long redondeado = Math.round(numero);
        double enteroInferior = Math.floor(numero);
        double enteroSuperior = Math.ceil(numero);

        // Mostrar resultados
        System.out.println("Resultados:");
        // Prueba con un negativo, por ejemplo -12,34 para que se vean bien los valores absolutos
        System.out.println("Valor absoluto: " + valorAbsoluto);
        System.out.println("Valor redondeado: " + redondeado);
        System.out.println("Entero inmediatamente inferior: " + enteroInferior);
        System.out.println("Entero inmediatamente superior: " + enteroSuperior);

        // Cerrar el scanner
        scanner.close();
    }
}
