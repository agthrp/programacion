/*Implementa un programa que solicite nums al usu (hasta que indique 0) y que muestre para cada num
si es par o impar. Para ello implementa y usa una funcion que acepte un num entero y que 
indique si es par */
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        boolean salir = true;

        while (salir) {
            System.out.print("Dime un numero (0 parasalir)....s");
            int num = sc.nextInt();
            sc.nextLine();

            if (num != 0) {
                if(esPar(num)) {
                    System.out.println("Par");
                }
            } else {
                System.out.println("Impar");
            }
        }
    }
    private static boolean esPar(int num) {
        boolean esPar;
        if (num % 2 == 0) {
            esPar = true;
        } else {
            esPar = false;
        }
        return esPar;
    }
}
