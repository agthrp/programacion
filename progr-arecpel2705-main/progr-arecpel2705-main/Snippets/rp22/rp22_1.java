package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_1 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            //ej 1 del pdf "U2 RP22"

            // pedimos el nombre y calificacion de los empleados
            System.out.println("Dime el nombre del empleado");
            String nombre = scanner.nextLine();

            System.out.println("Dime la calificación de " + nombre);
            int calif = scanner.nextInt();
            scanner.nextLine();

            boolean valido = calif >= 0 && calif <= 10;

            // si no es correcto
            if (!valido) {
                System.out.println("Dime una calificacion valida");
            }    else {
                    if (calif > 5) {
                    System.out.println("¿Cuantos años ha trabajado en la empresa?");
                    int añosEm = scanner.nextInt();
                    scanner.nextLine();
                    
                    // trabajo empresa mayor a 5 entonces
                    if (añosEm > 5) {
                    System.out.println("Empleado valioso");
                    }

                    // si es menor que 5 entonces
                    else if (añosEm <= 5) {
                    System.out.println("Empleado regular");
                    }
                
                    // pero si la cali es menor o igual a 5 entonces
                }   else {
                    System.out.println("Empleado deficiente");
                } 
            }                                                  
    }
}