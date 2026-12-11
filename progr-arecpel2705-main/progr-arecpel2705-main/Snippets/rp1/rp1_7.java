package rp1;
import java.util.Scanner;

public class rp1_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Pedimos minutos
        System.out.println("Dime los minutos de duración");
        int min = scanner.nextInt();
        scanner.nextLine();

        // Calculamos min a horas
        int horas = min / 60;
        // Para calcular el resto de miin si no es exacto
        int minsobra = min % 60;

        System.out.println(min + " minutos son " + horas + "horas" + " y " + minsobra + " minutos");
    }
}
