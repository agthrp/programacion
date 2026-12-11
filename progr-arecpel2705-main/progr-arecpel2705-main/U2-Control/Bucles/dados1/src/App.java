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
         * Finalmente, se indicará la puntuación global obtenida por ambos y se decretará un ganador
         */

        final int numeroRondas = 6;
        int puntacionUsu = 0;
        int puntuaciónMaquina = 0;

        System.out.println("Bienvenido al juego de los dados");

        for (int ronda = 1; ronda <= numeroRondas; ronda++) {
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
        } else if (puntuaciónMaquina > puntacionUsu) {
            System.out.println("La máquina ha ganado con " + puntacionUsu + " puntos");
        } else {
            System.out.println("Han quedado empate");
        }
    }
}


