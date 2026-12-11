package rp23;

import java.time.format.SignStyle;

import java.util.Scanner;

public class rp23_7{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // control de acceso
        // abre todos dias menos lunes, de 9 a 20h (finde 8 a 22h)
        // solicitar dia y hora pa ve si tne acceso

        System.out.println("Dime que dia de la semana quieres entrar");
        String dia = scanner.nextLine();

        boolean diaval = dia.equals("martes") || dia.equals("miercoles") || dia.equals("jueves") || dia.equals("viernes");
        boolean diafinval= dia.equals("sabado") || dia.equals("domingo");
        // ponemos para ahora preguntar la hora

        if (!diaval) {
            System.out.println("Dime un valor valido");
        } else {
            System.out.println("Dime la hora a la que entras");
            int hora = scanner.nextInt();
            scanner.nextLine();

            if (dia.equals(diaval) && hora >= 9 && hora <= 20) {
                System.out.println("Se te permite el acceso");
            } else if (dia.equals(diafinval) && hora >= 8 && hora <= 22) {
                System.out.println("Se te permite el acceso");
            } else {
                System.out.println("No se te permite el acceso");
            }
        }

        

    }
}
