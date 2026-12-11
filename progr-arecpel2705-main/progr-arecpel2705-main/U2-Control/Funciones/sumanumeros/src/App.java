/*Implementa un programa qque calcule la suma de los n primeros num. Para ello implementa y 
usa una funcion que dado un num entero devuelva la suma de los numeros desde1 hasta el num */
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime un numero...");
        int num = sc.nextInt();
        sc.nextLine();

        int resultado = sumaNum(num);

        System.out.println(resultado);

        sc.close();
    }
    private static int sumaNum (int num){
        int suma = 0;
        for (int i = 1; i <= num; i++) {
            suma += i;
        }

        return suma;
    }
}
