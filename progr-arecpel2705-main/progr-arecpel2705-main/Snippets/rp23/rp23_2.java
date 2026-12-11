package rp23;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp23_2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 3 num q son horas, min y seg e indique si es válido
        System.out.println("Dime la hora");
        int hora = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime los minutos");
        int min = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Dime los segundos");
        int seg = scanner.nextInt();
        scanner.nextLine();

        // ponemos las variables validas
        boolean horaval = hora >= 0 && hora <= 24;
        boolean minval = min >= 0 && min < 60;
        boolean segval = seg >= 0 && seg < 60;

        if (!horaval && !minval && !segval) {
            System.out.println("Introduzca valores válidos");
        } else {
            System.out.println("La hora es: " + hora + ":" + min + ":" + seg);
        }
    }
}
