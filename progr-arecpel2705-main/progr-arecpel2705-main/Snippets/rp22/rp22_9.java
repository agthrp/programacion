package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // solicitar ºcelsius
        System.out.println("Dime los grados Celsius");
        int grados = scanner.nextInt();
        scanner.nextLine();

        // ponemos los casos de la temp
        if (grados >= 30 && grados <= 39.9) {
            System.out.println("Clima caliente");
        } else if (grados >= 40) {
            System.out.println("hace mucho calor");
        } else if (grados >= 20 && grados <= 29.9) {
            System.out.println("Clima templado");
        } else if (grados >= 10 && grados <= 19.9) {
            System.out.println("Clima fresco");
        } else {
            System.out.println("Clima frio");
        }
    }
}
