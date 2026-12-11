package tema_2;

import java.util.Scanner;

public class prac1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //pedir al usu la temp ambiental
        // en base al valor realizar:

        System.out.println("Dime la temperatura ambiental");
        int temp = scanner.nextInt();
        scanner.nextLine();

        // sugerimos el deporte segun la temp
        if (temp > 30) {
            System.out.println("Natación");
        }

        else if (temp >= 20 || temp <=30 ) {
            System.out.println("Tenis");
        }

        else if (temp >= 5 || temp < 20) {
            System.out.println("Golf");
        }

        else if (temp < 5) {
            System.out.println("Esquí");
        }
    }
}
