package rp1;
import java.util.Scanner;

public class rp1_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Pedimos numero
        System.out.println("Dime el primer número");
        int num1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el segundo número");
        int num2 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el tercer número");
        int num3 = scanner.nextInt();
        scanner.nextLine();
        
        // Calculamos el promedio
        int promedio = (num1 + num2 + num3) / 3;
        System.out.println("El promedio es:" + promedio);
    }
}
