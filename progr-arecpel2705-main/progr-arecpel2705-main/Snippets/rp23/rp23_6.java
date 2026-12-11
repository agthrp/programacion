package rp23;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp23_6{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // evaluamos el rendimiento de un atleta
        // solicitar puntuación total (que no sea negativa)
        // tipo de competición (velocidad, salto longitud o lanzamieto de peso)
        // segun la cali ver si es aceptable

        System.out.println("Dime la puntuación total del atleta");
        double puntu = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Introduce el tipo de competición");
        String tipo = scanner.nextLine();

        // ponemos las variables de que esta bien
        boolean puntuval = puntu >= 0;
        boolean tipoval = tipo.equals("velocidad") || tipo.equals("salto de longitud") || tipo.equals("lanzamiento de peso");

        if (!puntuval) {
            System.out.println("Introduce una puntuacion valida");
        } else if (!tipoval) {
            System.out.println("Introduce una competicion valida");
        } else {
            if (tipo.equals("velocidad") && puntu > 10 || tipo.equals("salto de longitud") && puntu >= 7 || tipo.equals("lanzamiento de peso") && puntu >  15){
                System.out.println("Puntuación aceptable");
            } else {
                System.out.println("Puntuacion inaceptable");
            }
        }
    }
}
