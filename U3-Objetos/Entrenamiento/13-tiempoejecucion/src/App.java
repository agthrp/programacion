import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar el valor de n
        System.out.print("Introduce un número entero positivo: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        // el tipo básico long es un int muy grande
        // Lo utilizamos tanto para medir el tiempo (el método currentTimeMillis devuelve un long)
        // como para almacenar la suma (que puede ser un número muy grande)
        
        long inicio = System.currentTimeMillis();

        // Cálculo de la suma
        long suma = 0;
        for (int i = 1; i <= numero; i++) {
            suma += i;
        }

        long fin = System.currentTimeMillis();

        // Mostrar resultados
        System.out.println("Suma de los números del 1 al " + numero + ": " + suma);
        System.out.println("Tiempo empleado (ms): " + (fin - inicio));

        // Cerrar el Scanner
        scanner.close();
    }
}
