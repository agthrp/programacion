import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // Escribe un programa q muestre en tres columnas, el cuadrado y el cubo de
        // los 5 primeros núm enteros a partir de uno que se introduce por teclado

        int num = 0;
        

        System.out.print("Dime un número cualquiera: ");
        num = sc.nextInt();
        sc.nextLine();

        int cuadrado = num * num;
        int cubo = num *  num * num;

        System.out.println(num + "  " + cuadrado + "  " + cubo);

        
        for (int i = 0; i < 5; i++) {
        num++;
        cuadrado = num * num;
        cubo = num *  num * num;
        System.out.println(num + "  " + cuadrado + "  " + cubo);
        }

    }
}
