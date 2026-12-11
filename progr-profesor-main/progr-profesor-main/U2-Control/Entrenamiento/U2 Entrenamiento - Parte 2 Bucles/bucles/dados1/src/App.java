/*
Queremos implementar un pequeño programa para jugar con un dado contra la máquina. 
Utilizaremos un dado normal de seis caras (numeradas del 1 al 6) y el desarrollo del juego 
será el siguiente:
- Cada jugador (usuario y máquina) siempre tira 6 veces de forma alternativa.
- Por cada tirada, se muestra por pantalla el valor del dado y se acumula en la puntuación del
jugador.
Finalmente, se indicará la puntuación global obtenida por ambos y se decretará un ganador.
*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        final int NUMERO_RONDAS = 6;
        int totalUsuario = 0;
        int totalOrdenador = 0;

        System.out.println("BIENVENIDO AL JUEGO DE LOS DADOS:");

        for (int ronda = 1; ronda <= NUMERO_RONDAS; ronda++) {
            System.out.println("Le toca lanzar al usuario");
            System.out.print("Pulse ENTER para continuar...");
            scanner.nextLine();
            int tiradaUsuario = ((int) Math.floor(Math.random() * 6)) + 1;
            System.out.println("Ha obtenido un " + tiradaUsuario);
            totalUsuario += tiradaUsuario;

            System.out.println("Le toca lanzar al ordenador");
            System.out.print("Pulse ENTER para continuar...");
            scanner.nextLine();
            int tiradaOrdenador = ((int) Math.floor(Math.random() * 6)) + 1;
            System.out.println("Ha obtenido un " + tiradaOrdenador);
            totalOrdenador += tiradaOrdenador;
        }

        System.out.println("PUNTUACIÓN FINAL:");
        System.out.println("Usuario: " + totalUsuario);
        System.out.println("Ordenador: " + totalOrdenador);

        if (totalUsuario > totalOrdenador) {
            System.out.println("Gana el usuario");
        }
        else if (totalUsuario < totalOrdenador) {
            System.out.println("Gana el ordenador");
        }
        else {
            System.out.println("Empate");
        }

        scanner.close();
    }
}
