import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * Se desea implementar el juego de la carta más alta para jugar contra el
         * ordenador. Partimos
         * de una baraja española con los siguientes naipes y valores: AS (1), 2, 3, 4,
         * 5, 6, 7, J (8), Q
         * (9) y K (10). Ya que en la baraja española existen cuatro palos (oros, copas,
         * espadas y
         * bastos) tenemos un total de 40 naipes
         * Para darle un poco de emoción introduciremos pequeñas apuestas. Cada jugador
         * (usuario y
         * máquina) dispondrá de 100€ al inicio de la partida. En cada ronda el usuario
         * elige cuánto
         * quiere apostar (siempre que tenga dinero para cubrir la apuesta) y a
         * continuación tanto el
         * usuario como el ordenador eligen aleatoriamente sus cartas (con
         * reemplazamiento):
         * ● Si la carta del usuario es mayor que la carta del ordenador el usuario gana
         * la ronda
         * e incrementa su saldo en la cantidad apostada.
         * ● Si la carta del ordenador es mayor que la carta del usuario el ordenador
         * gana la
         * ronda e incrementa su saldo en la cantidad apostada.
         * ● Si las cartas son iguales entonces ambos recuperan la cantidad apostada.
         * En cada ronda debe indicarse el número de ronda, el saldo de ambos
         * participantes y los
         * valores de los naipes extraídos. Adicionalmente, en cada ronda la banca
         * detrae 5€ de cada
         * participante, independientemente de la cantidad apostada.
         * El juego finaliza cuando uno de los participantes se queda sin saldo o bien
         * cuando el saldo
         * de alguno de los jugadores sea superior al doble del otro. No se permite
         * abandonar el juego
         * si no se cumple alguna de las condiciones anteriores.
         */

        int saldoUsuario = 100;
        int saldoOrdenador = 100;
        int ronda = 1;
        final int detrae = 5;
        int x = 10;
        int y = 1;
        int z = 100;

        boolean juego = true;

        while (juego) {
            System.out.println("Esta es la ronda: " + ronda);
            System.out.println("El usuario tiene de saldo: " + saldoUsuario);
            System.out.println("El ordenador tiene de saldo: " + saldoOrdenador);

            // cuanto apuesta el usu
            System.out.println("¿Cuánto quiere apostar el usuario?");
            int apostarUsuario = sc.nextInt();
            sc.nextLine();
            saldoUsuario = saldoUsuario - apostarUsuario;
            System.out.println("El usuario apuesta: " + apostarUsuario);

            // cuanto apuesta el ordenador con un aleatorio
            int apostarOrdenador = ((int) Math.floor(Math.random() * z)) + y;
            saldoOrdenador = saldoOrdenador - apostarOrdenador;
            System.out.println("El ordenador apuesta:" + apostarOrdenador);

            System.out.println("---ES HORA DE ELEGIR LAS CARTAS---");

            // Cartas Usuario
            System.out.println("El usuario está pensando...");
            System.out.println("PULSE PARA CONTINUDAR...");
            sc.nextLine();
            int cartaUsuario = ((int) Math.floor(Math.random() * x)) + y;
            System.out.println("El usuario ha sacado... " + cartaUsuario);

            // Cartas ordenador
            System.out.println("El ordenador está pensando...");
            System.out.println("PULSE PARA CONTINUDAR...");
            sc.nextLine();
            int cartaOrdenador = ((int) Math.floor(Math.random() * x)) + y;
            System.out.println("El ordenador ha sacado... " + cartaOrdenador);

            while (juego) {
                if (cartaUsuario > cartaOrdenador) {
                    System.out.println("El usuario ha ganado esta ronda");
                    System.out.println("+" + apostarUsuario + " en el saldo del usuario");
                    saldoUsuario = saldoUsuario + apostarUsuario + apostarOrdenador;
                } else if (cartaOrdenador > cartaUsuario) {
                    System.out.println("El ordenador gana la ronda");
                    System.out.println("+" + apostarUsuario + " en el saldo del ordenador");
                    saldoOrdenador = saldoOrdenador + apostarUsuario + apostarOrdenador;
                } else if (cartaOrdenador == cartaUsuario) {
                    System.out.println("Cartas iguales, recuperan la cantidad apostada");
                    saldoOrdenador = saldoOrdenador + apostarOrdenador;
                    saldoUsuario = saldoUsuario + apostarUsuario;
                }
            }

            if (saldoOrdenador == 0 || saldoOrdenador == saldoUsuario * 2) {
                System.out.println("GANA EL USUARIO");
                System.out.println("-Saldo Ordenador: " + saldoOrdenador);
                System.out.println("-Saldo Usuario: " + saldoUsuario);
                juego = false;
            } else if (saldoUsuario == 0 || saldoUsuario == saldoOrdenador * 2) {
                System.out.println("GANA EL ORDENADOR");
                System.out.println("-Saldo Ordenador: " + saldoOrdenador);
                System.out.println("-Saldo Usuario: " + saldoUsuario);
                juego = false;
            }

            System.out.println("Sigue el juego");
        }
        ronda++;

        saldoOrdenador = saldoOrdenador - 5;
        saldoUsuario = saldoUsuario - 5;
    }

}
