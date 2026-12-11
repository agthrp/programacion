import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        final int NUMERO_VIDAS_INICIALES_RICK = 3;
        final int PROBABILIDAD_EXITO_INICIAL_RICK = 90;
        final int NUMERO_ZOMBIES_INICIALES = aleatorio(5, 10);
        final int CANSANCIO_COMBATE_RICK = 5;

        int numeroVidasRestantesRick = NUMERO_VIDAS_INICIALES_RICK;
        int numeroZombiesRestantes = NUMERO_ZOMBIES_INICIALES;
        int probabilidadExitoRickActual = PROBABILIDAD_EXITO_INICIAL_RICK;

        int combate = 1;

        System.out.println("Rick contra " + NUMERO_ZOMBIES_INICIALES + " zombies.");

        do {
            System.out.println("Rick tiene " + numeroVidasRestantesRick + " vidas.");
            mensajeConPausa(scanner, "Pulse para continuar...");
            
            System.out.println("COMBATE Nº" + combate);

            if (ganaRick(probabilidadExitoRickActual)) {
                // Gana Rick
                System.out.println("Rick acuchilla al zombie.");
                numeroZombiesRestantes--;
                combate++;
                probabilidadExitoRickActual -= CANSANCIO_COMBATE_RICK;
            } else {
                // Gana el zombie
                System.out.println("El zombie muerde a Rick.");
                numeroVidasRestantesRick--;
                probabilidadExitoRickActual = PROBABILIDAD_EXITO_INICIAL_RICK;
            }

        } while (partidaActiva(numeroVidasRestantesRick, numeroZombiesRestantes));

        muestraMensajeFinPartida(numeroZombiesRestantes);

        scanner.close();
    }

    // Función que muestra un mensaje por pantalla y espera la pulsación del usuario
    private static void mensajeConPausa(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        scanner.nextLine();
    }

    // Función que genere un aleatorio entero en un rango especificado
    private static int aleatorio(int desde, int hasta) {
        int totalValoresPosibles = hasta - desde + 1;
        return ((int) Math.floor(Math.random() * totalValoresPosibles)) + desde;
    }

    // Función que indica si una partida sigue activa
    private static boolean partidaActiva(int numeroVidasRestantesRick, int numeroZombiesRestantes) {
        return numeroVidasRestantesRick > 0 && numeroZombiesRestantes > 0;
    }

    // Función que muestra el mensaje apropiado al finalizar la partida
    private static void muestraMensajeFinPartida(int numeroZombiesRestantes) {
        if (numeroZombiesRestantes == 0) {
            // Ha ganado Rick
            System.out.println("Rick ha acuchillado a todos los zombies.");
        } else {
            // Han ganado los zombies
            System.out.println("Rick ha sido mortalmente mordido.");
        }
    }

    // Función que indica quién ha ganado un combate
    private static boolean ganaRick(int probabilidadExitoRickActual) {
        return probabilidadExitoRickActual >= aleatorio(1, 100);
    }
}

