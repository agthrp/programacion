package rp1;
import java.util.Scanner;

public class rp1_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dime un numero");
        int num1 = scanner.nextInt();
        scanner.nextLine();

        int doble = num1 * 2;
        int triple = num1 * 3;

        System.out.println("El doble de " + num1 + " es " + doble + " y el triple es " + triple);
    }
}
