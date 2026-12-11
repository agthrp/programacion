import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        //Ej.2 Producto de números
        // Escribe un programa que calcule el producto de todos los num del 1 al
        // n (inclusive) ingresado por el usuario

        System.out.println("Dame un nº");
        int num = scanner.nextInt();
        scanner.nextLine();

        int producto = num;

        for (int i = 1; i <= num; i++) {
            producto = i * i;
            System.out.println("El producto de ese numero es: " + producto);
        }

        scanner.close();
    }
}
