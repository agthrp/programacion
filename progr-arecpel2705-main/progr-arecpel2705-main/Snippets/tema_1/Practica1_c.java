package tema_1;

import java.util.Scanner;

public class Practica1_c {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //ejerciceo de poner una serie de numeros y que los saque sume y tdo
        System.out.println("Dime un numero");
        int num1 = scanner.nextInt();
        System.out.println("Dime un segundo número");
        int num2 = scanner.nextInt();
        // Creamos la variable de cada operacion
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        int division = num1 / num2;
        System.out.println("Su suma es = " + suma);
        System.out.println("Su resta es = " + resta);
        System.out.println("Su multiplicacion es = " + multiplicacion);
        System.out.println("Su division es = " + division);
    }
}
