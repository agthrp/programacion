import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Dime un número... ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        int suma = sumaHasta(numero);
        System.out.println("La suma de los números desde 1 hasta " + numero + " es " + suma);

        scanner.close();
    }

    private static int sumaHasta(int numero) {
        int suma = 0;
        for (int i = 1; i <= numero; i++) {
            suma += i;
        }
        return suma;
    }
}
