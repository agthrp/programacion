package rp22;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp22_3 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // nombre y puntuacion
            System.out.println("Dime el nombre");
            String nombre = scanner.nextLine();

            System.out.println("Dime la puntuacion");
            int puntos = scanner.nextInt();
            scanner.nextLine();
            
            // puntos > 7,preguntar si tiene financiacion (1-SI 0-NO)
            if (puntos > 7) {
                System.out.println("Tiene financiacion?");
                int finan = scanner.nextInt();
                scanner.nextLine();
                    
                if (finan == 1) {
                    // aprobado si es 1 // pediente si es 0
                    System.out.println("Proyecto aprobado");
                } else if (finan == 0){
                    System.out.println("Proyecto pendiente de financiacion");
                } 
            } else {
                System.out.println("Proyecto rechazado");
            }
            // puntuacion <7 rechazado
            
            
            
            
    }
}
