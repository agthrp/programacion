package rp1;
import java.util.Scanner;

public class rp1_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedimos los valores
        System.out.println("Dame el primer valor");
        int val1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dame el segundo valor");
        int val2 = scanner.nextInt();
        scanner.nextLine();

        int v1 = val2;
        int v2 = val1;
        // int temporal
        //temporal= valor1
        // valor1 = valor2
        // valor2=temporal

        // Resultado
        System.out.println("El primer valor es: " + v1 + " y el segundo es:" + v2);
    }
}
