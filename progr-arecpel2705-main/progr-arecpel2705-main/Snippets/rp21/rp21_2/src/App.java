package rp21.rp21_2.src;
import java.util.Scanner;

import javax.sound.midi.SysexMessage;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // 1 cadena texto 1 palabra
        // Ver si la cad empieza por la letra de la que empieza la palabra
        // mostrar mensaje si si o no
        System.out.println("Dame una cadena de texto");
        String cad = scanner.nextLine();

        System.out.println("Dame una palabra");
        String pal = scanner.nextLine();

        if (cad.startsWith(pal)) {
            System.out.println("Empiezan por la misma letra");
        } else {
            System.out.println("No empiezan por la misma letra");
        }
    }
}
