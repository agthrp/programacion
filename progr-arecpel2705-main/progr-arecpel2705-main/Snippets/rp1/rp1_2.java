package rp1;
import java.util.Scanner;

public class rp1_2 {
    public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);

                // Solicitamos numeros
                System.out.println("Dime un número");
                int num1 = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Dime otro número");
                int num2 = scanner.nextInt();
                scanner.nextLine();
                
                // Hacemos la suma
                int suma = num1 + num2;
                System.out.println("La suma es " + suma);
    }
}
