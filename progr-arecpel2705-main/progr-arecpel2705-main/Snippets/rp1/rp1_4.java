package rp1;
import java.util.Scanner;

public class rp1_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedimos base y altura
        System.out.println("Dime la base del rectangulo");
        int base = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime la altura del rectangulo");
        int altura = scanner.nextInt();
        scanner.nextLine();

        // Calculamos area
        int area = base * altura;
        
        // Resultado
        System.out.println("El área del rectangulo es:" + area);
    }
}
