package rp1;
import java.util.Scanner;

public class rp1_1 {
     public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);

                // Le pedimos el nombre
                System.out.println("Dime tu nombre");
                String nombre = scanner.nextLine();
                
                // Ahora el saludo
                System.out.println("Hola, " + nombre + "!");
     }
}
