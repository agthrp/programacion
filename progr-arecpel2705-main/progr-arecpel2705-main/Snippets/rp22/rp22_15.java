package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp22_15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nombre, cantidad, precio y tipo (electronico, ropa, alimento)
        System.out.println("Dime el nombre del producto");
        String nombre = scanner.nextLine();

        System.out.println("Dame el cantidad vendida");
        int cant = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dame el precio del producto");
        int prec = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime el tipo de producto (Electronico, ropa o alimento)");
        String tipo = scanner.nextLine();

        // calculamos el ingreso
        int ingre = cant * prec;

        // ahora clasificamos
        if (ingre > 5000) {
            if (tipo.equals("electronico")) {
                System.out.println("Producto premium");
            } else if (tipo.equals("ropa") || tipo.equals("alimento") && cant > 100) {
                System.out.println("Producto de alta demanda");
            }
        } else if (ingre > 2000 && ingre < 5000) {
            System.out.println("Producto en buen rendimiento");
        } else {
            if (cant < 50) {
                System.out.println("Producto de bajo rendimiento");
            } else if (cant > 50 && cant < 100) {
                System.out.println("Producto en promocion");
            }
        } 
    }
}