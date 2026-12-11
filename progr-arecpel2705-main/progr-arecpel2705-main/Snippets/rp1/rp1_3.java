package rp1;
import java.util.Scanner;

public class rp1_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Solicitamos el nombre y edad
        System.out.println("Dime tu nombre");
        String nombre = scanner.nextLine();

        System.out.println("Dime tu edad");
        int edad = scanner.nextInt();
        scanner.nextLine();

        // Edad del año que viene
        int proxedad = edad + 1;
        
        // Ahora el resultado
        System.out.println("Hola " + nombre + " el proximo año tendrás " + proxedad + " años");
    }
}
