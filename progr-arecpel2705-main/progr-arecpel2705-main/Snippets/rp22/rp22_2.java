package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_2 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            // tienda para calificar sus productos
            // nombre, precio y cantidad stock

            System.out.println("Dime el nombre del producto");
            String nombre = scanner.nextLine();

            System.out.println("Dame el precio");
            int precio = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Dame la cantidad");
            int stock = scanner.nextInt();
            scanner.nextLine();

            // si precio <= 100 entonces: producto economico
            if (precio <= 100) {
                System.out.println("Producto economico");
            }

            // sino, verificar menor stock 10 : caro y poco stock
            else {
                if (stock < 10) {
                    System.out.println("Producto caro y poco stock");
                } else {
                    System.out.println("Producto caro y bien abastecido");
                }
            }
            // pero si es 10 o mas : caro y abastecido

    }
}
