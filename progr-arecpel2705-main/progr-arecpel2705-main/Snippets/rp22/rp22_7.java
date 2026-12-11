package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // titulo y num pags del libro
        System.out.println("Dime el titulo del libro");
        String titul = scanner.nextLine();

        System.out.println("Dime el número de páginas");
        int pag = scanner.nextInt();
        scanner.nextLine();

        if (pag > 0)
            if (pag > 500) {
                System.out.println("Libro extenso");
            } else if (pag > 300) {
                System.out.println("Libro largo");
            } else if (pag > 100) {
                System.out.println("Libro corto");
            } else if (pag <= 100) {
                System.out.println("Libro breve");
            } else {
                System.out.println("Ponga un valor valido");
            }
    }
}