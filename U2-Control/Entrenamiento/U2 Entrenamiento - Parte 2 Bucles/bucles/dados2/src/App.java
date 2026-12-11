/*
Queremos implementar un pequeño programa para jugar con un dado contra la máquina. 
Utilizaremos un dado normal de seis caras (numeradas del 1 al 6) y el desarrollo del juego 
será el siguiente:
- Se jugarán N partidas (valor solicitado al usuario)
- En cada partida cada jugador (usuario y máquina) siempre tira 6 veces de forma alternativa.
- Por cada tirada, se muestra por pantalla el valor del dado y se acumula en la puntuación del
jugador.
- Para cada partida se mostrará la puntuación global obtenida por ambos y se decretará un ganador,
además del tanteo de partidas ganadas.
- Gana el juego el jugador que gane más partidas (debe mostrarse por pantalla).
*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("BIENVENIDO AL JUEGO DE LOS DADOS:");
        System.out.print("¿Cuántas partidas quieres jugar? ");
        int numeroPartidas = scanner.nextInt();
        scanner.nextLine();

        final int NUMERO_RONDAS = 6;

        int partidasUsuario = 0;
        int partidasOrdenador = 0;

        for (int partida = 1; partida <= numeroPartidas; partida++) {
            // Cada partida

            int puntosUsuario = 0;
            int puntosOrdenador = 0;

            for (int ronda = 1; ronda <= NUMERO_RONDAS; ronda++) {
                // Cada ronda dentro de la partida
                System.out.println("Le toca lanzar al usuario");
                System.out.print("Pulse ENTER para continuar...");
                scanner.nextLine();
                int tiradaUsuario = ((int) Math.floor(Math.random() * 6)) + 1;
                System.out.println("Ha obtenido un " + tiradaUsuario);
                puntosUsuario += tiradaUsuario;

                System.out.println("Le toca lanzar al ordenador");
                System.out.print("Pulse ENTER para continuar...");
                scanner.nextLine();
                int tiradaOrdenador = ((int) Math.floor(Math.random() * 6)) + 1;
                System.out.println("Ha obtenido un " + tiradaOrdenador);
                puntosOrdenador += tiradaOrdenador;

                System.out.println("PUNTUACIÓN HASTA LA RONDA " + ronda + ":");
                System.out.println("Usuario: " + puntosUsuario);
                System.out.println("Ordenador: " + puntosOrdenador);
            }

            System.out.println("PUNTUACIÓN DE PARTIDA " + partida + ":");
            System.out.println("Usuario: " + puntosUsuario);
            System.out.println("Ordenador: " + puntosOrdenador);

            if (puntosUsuario > puntosOrdenador) {
                System.out.println("Gana el usuario");
                partidasUsuario++;
            } else if (puntosUsuario < puntosOrdenador) {
                System.out.println("Gana el ordenador");
                partidasOrdenador++;
            } else {
                System.out.println("Empate");
                // Nadie suma
            }
        }

        System.out.println("PUNTUACIÓN FINAL:");
        System.out.println("Usuario: " + partidasUsuario);
        System.out.println("Ordenador: " + partidasOrdenador);

        if (partidasUsuario > partidasOrdenador) {
            System.out.println("Gana el usuario");
        } else if (partidasUsuario < partidasOrdenador) {
            System.out.println("Gana el ordenador");
        } else {
            System.out.println("Empate");
            // Nadie suma
        }

        scanner.close();
    }
}
