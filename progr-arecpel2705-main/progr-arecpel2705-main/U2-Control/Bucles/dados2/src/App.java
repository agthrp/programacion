import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        /*
         * Queremos implementar un pequeño programa para jugar con un dado contra la máquina.
         * Utilizaremos un dado normal deseis caras (numeradas del 1 al 6) y el desarrollo del juego será el siguiente:
         * -Cada jugador (usu y máquina) siempre tira 6 veces de forma alternativa.
         * -Por cada tirada, se muestrea por pantalla el valor del dado y se acumula en la puntuación
         * del jugador
         * -Para cada partida se mostrará la puntuación global obtenida por ambos y se decretará un ganador,
         * además del tanteo de las partidas ganadas
         * -Gana el juego el jugador que gane más partidas (debe mostrarse por pantalla)
         */

        final int numeroRondas = 6;
        int puntacionUsu = 0;
        int puntuaciónMaquina = 0;
        int partidaUsuario = 0;
        int partidaMaquina = 0;
        int partidas = 0;

        System.out.println("Bienvenido al juego de los dados");
        System.out.println("¿Cuántas partidas desea jugar?");
        int numeroPartidas = sc.nextInt();
        sc.nextLine();

        // este bucle controla todas las partidas
        for (partidas = 1; partidas <= numeroPartidas; partidas++) {
            // este bucle controla cada partida
            for (int ronda = 1; ronda <= numeroRondas; ronda++) {
                puntacionUsu = 0;
                puntuaciónMaquina = 0;
                System.out.println("Esta es la ronda " + ronda + " de la partida " + partidas);
                System.out.println("Le toca lanzar al jugador");
                System.out.println("Pulse ENTER para continuar...");
                sc.nextLine();
                int aleatorioUsuario = ((int) Math.floor(Math.random() * 6 )) + 1;
                System.out.println("Ha obtenido un " + aleatorioUsuario);
                puntacionUsu += aleatorioUsuario;

                System.out.println("Le toca lanzar a la máquina");
                System.out.println("Pulse ENTER para continuar...");
                sc.nextLine();
                int aleatorioMaquina = ((int) Math.floor(Math.random() * 6 )) + 1;
                System.out.println("Ha obtenido un " + aleatorioMaquina);
                puntuaciónMaquina += aleatorioMaquina;
        }

            System.out.println("Puntuación final:");
            System.out.println("Usuario: " + puntacionUsu);
            System.out.println("Máquina: " + puntuaciónMaquina);

            if (puntacionUsu > puntuaciónMaquina) {
                System.out.println("El usuario ha ganado con " + puntacionUsu + " puntos");
                partidaUsuario++;
            } else if (puntuaciónMaquina > puntacionUsu) {
                System.out.println("La máquina ha ganado con " + puntacionUsu + " puntos");
            } else {
                System.out.println("Han quedado empate");
                partidaMaquina++;
            }
        }

        if (partidaUsuario > partidaMaquina) {
            System.out.println("FINALMENTE GANA USUARIO CON " + partidaUsuario + " PARTIDAS GANADAS");
        } else if (partidaMaquina > partidaUsuario) {
            System.out.println("FINALMENTE GANA MÁQUINA CON " + partidaMaquina + " PARTIDAS GANADAS");
        }else {
            System.out.println("EMPATE DE LOS 2 JUGADORES CON " + partidas + " PARTIDAS");
        }

        sc.close();
    }
}



