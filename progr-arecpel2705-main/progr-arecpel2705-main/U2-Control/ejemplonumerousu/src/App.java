import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        // pedirle valores al usuario hasta que escriba 0, y los otros se suman

        // inicializamos num con un valor cualquiea
        // luego se actualiza con el valor introducido por el usuario
        int num = 666;

        int suma = 0;

        while (num != 0) {
            System.out.print("Dame un numero... ");
            num = scanner.nextInt();
            scanner.nextLine();
            suma = suma + num;
        }

        System.out.println("La suma de los valores es: " + suma);

        scanner.close();
    }
}
