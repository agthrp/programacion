import java.util.Scanner;

public class PiedraPapelTijera {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("PIEDRA, PAPEL O TIJERA");

        System.out.println("Jugador 1: ");
        String jugador1 = scanner.nextLine();

        System.out.println("Jugador 2: ");
        String jugador2 = scanner.nextLine();

        boolean jugador1NoValido = !jugador1.equals("piedra") && !jugador1.equals("papel")
                && !jugador1.equals("tijera");
        boolean jugador2NoValido = !jugador2.equals("piedra") && !jugador2.equals("papel")
                && !jugador2.equals("tijera");

        if (jugador1NoValido || jugador2NoValido) {
            System.out.println("PARTIDA NULA");
        } else {
            System.out.println("PARTIDA VÁLIDA");
            if (jugador1.equals(jugador2)) {
                System.out.println("EMPATE");
            } else if (jugador1.equals("piedra") && jugador2.equals("tijera")) {
                System.out.println("JUGADOR 1 GANADOR");
            } else if (jugador1.equals("piedra") && jugador2.equals("papel")) {
                System.out.println("JUGADOR 2 GANADOR");
            } else if (jugador1.equals("tijera") && jugador2.equals("papel")) {
                System.out.println("JUGADOR 1 GANADOR");
            } else if (jugador1.equals("tijera") && jugador2.equals("piedra")) {
                System.out.println("JUGADOR 2 GANADOR");
            } else if (jugador1.equals("papel") && jugador2.equals("piedra")) {
                System.out.println("JUGADOR 1 GANADOR");
            } else if (jugador1.equals("papel") && jugador2.equals("tijera")) {
                System.out.println("JUGADOR 2 GANADOR");
            }
        }

        if (jugador1NoValido || jugador2NoValido) {
            System.out.println("PARTIDA NULA");
        } else if (jugador1.equals(jugador2)) {
            System.out.println("EMPATE");
        } else if (jugador1.equals("piedra") && jugador2.equals("tijera")) {
            System.out.println("JUGADOR 1 GANADOR");
        } else if (jugador1.equals("piedra") && jugador2.equals("papel")) {
            System.out.println("JUGADOR 2 GANADOR");
        } else if (jugador1.equals("tijera") && jugador2.equals("papel")) {
            System.out.println("JUGADOR 1 GANADOR");
        } else if (jugador1.equals("tijera") && jugador2.equals("piedra")) {
            System.out.println("JUGADOR 2 GANADOR");
        } else if (jugador1.equals("papel") && jugador2.equals("piedra")) {
            System.out.println("JUGADOR 1 GANADOR");
        } else if (jugador1.equals("papel") && jugador2.equals("tijera")) {
            System.out.println("JUGADOR 2 GANADOR");
        }

        scanner.close();
    }
}