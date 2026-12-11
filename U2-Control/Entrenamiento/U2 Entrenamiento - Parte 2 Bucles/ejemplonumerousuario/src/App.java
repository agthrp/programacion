// Implementa un programa que solicite números al usuario. Cuando el usuario 
// introduzca 0 el programa finaliza mostrando la suma de todos los valores
// introducidos.

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Inicializamos la variable con un valor cualquiera
        // Posteriormente se actualiza con el valor introducido por el usuario
        int numero = 666;

        int suma = 0;

        while (numero != 0) {
            System.out.print("Dame un número... ");
            numero = scanner.nextInt();
            scanner.nextLine();
            suma = suma + numero;
        }

        System.out.println("La suma de los valores introducidos es " + suma);

        System.out.println("*********************");

        int numero2;
        int suma2 = 0;

        do {
            System.out.print("Dame un número... ");
            numero2 = scanner.nextInt();
            scanner.nextLine();
            suma2 = suma2 + numero2;
        } while (numero2 != 0);

        System.out.println("La suma de los valores introducidos es " + suma);

        scanner.close();
    }
}
