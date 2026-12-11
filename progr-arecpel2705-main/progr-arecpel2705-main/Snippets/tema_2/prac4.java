package tema_2;

import java.util.Scanner;

public class prac4 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            // piedra papel o tijera

            System.out.println("Piedra");
            System.out.println("Papel");
            System.out.println("o tijera");
            String mano1 = scanner.nextLine();

            System.out.println("Dime la otra mano");
            String mano2 = scanner.nextLine();


            if (mano1.equals("Piedra") && mano2.equals("Piedra")) {
                System.out.println("Empate");
            }

            else if (mano1.equals("Tijera") && mano2.equals("Tijera")) {
                System.out.println("Empate");
            }

            else if (mano1.equals("Papel") && mano2.equals("Papel")) {
                System.out.println("Empate");
            }

            else if (mano1.equals("Tijera") && mano2.equals("Papel")) {
                System.out.println("Mano1 gana");
            }

            else if (mano1.equals("Piedra") && mano2.equals("Papel")) {
                System.out.println("Mano2 gana");
            }

            else if (mano1.equals("Papel") && mano2.equals("Piedra")) {
                System.out.println("Mano1 gana");
            }

            else if (mano1.equals("Papel") && mano2.equals("Tijera")) {
                System.out.println("Mano2 gana");
            }

            else if (mano1.equals("Tijera") && mano2.equals("Piedra")) {
                System.out.println("Mano2 gana");
            }

            else if (mano1.equals("Papel") && mano2.equals("Tijera")) {
                System.out.println("Mano2 gana");
            }

            else if (mano1.equals("Piedra") && mano2.equals("Tijera")) {
                System.out.println("Mano1 gana");
            }

            else if (!mano1.equals ("Piedra") || !mano2.equals("Piedra")){
                System.out.println("Error");
            }

            else if (!mano1.equals ("Tijera") || !mano2.equals("Tijera")){
                System.out.println("Error");
            }

            else if (!mano1.equals ("Papel") || !mano2.equals("Papel")){
                System.out.println("Error");
            }
    }
}