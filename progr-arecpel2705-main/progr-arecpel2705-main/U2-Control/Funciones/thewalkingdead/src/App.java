import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        final int NUMERO_VIDAS_INICIALES_RICK = 3;
        final int PROBABILIDAD_EXITO_INICIAL_RICK = 90;
        final int NUMERO_ZOMBIES_INICIALES = ((int) Math.floor(Math.random() * 6)) + 5;
        final int CANSANCIO_COMBATE_RICK = 5;

        int numeroVidasRestantesRick = NUMERO_VIDAS_INICIALES_RICK;
        int numeroZombiesRestantes = NUMERO_ZOMBIES_INICIALES;
        int probabilidadExitoRickActual = PROBABILIDAD_EXITO_INICIAL_RICK;

        int combate = 1;

        System.out.println("Rick contra " + NUMERO_ZOMBIES_INICIALES + " zombies.");

        boolean enCombate = numeroVidasRestantesRick > 0 && numeroZombiesRestantes > 0;

        do {
            System.out.println("Rick tiene " + numeroVidasRestantesRick + " vidas.");
            mensajeConPausa(scanner, "Pulse para continuar...");
            
            System.out.println("COMBATE Nº" + combate);

            int aleatorio = ((int) Math.floor(Math.random() * 100)) + 1;
            if (probabilidadExitoRickActual >= aleatorio) {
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

            enCombate = numeroVidasRestantesRick > 0 && numeroZombiesRestantes > 0;

        } while (enCombate);
        
        

        scanner.close();
    }

    // funcion que muestra un mensaje por pantalla y espera la pulsacion del usu
    private static void mensajeConPausa(Scanner scanner, String mensaje) {
        System.out.println(mensaje);
        scanner.nextLine();
    }

    // funcion que genere un aleatorio en un rango especifico
    private static int aleatorio(int desde, int hasta) {
        int totalValoresPosibles = hasta - desde + 1;
        return ((int) Math.floor(Math.random() * totalValoresPosibles)) + 1;
    }

    // funcion que indique si una partida sigue activa
    private static boolean partidaActiva(int numeroVidasRestantesRick, int numeroZombiesRestantes) {
        return numeroVidasRestantesRick > 0 && numeroZombiesRestantes > 0;
    }

    // funcion que muestra el mensaje apropiado al finalizar la partida
    private static void muestraMensajeFinPartida(int numeroZombiesRestantes) {
        if (numeroZombiesRestantes == 0) {
            // Ha ganado Rick
            System.out.println("Rick ha acuchillado a todos los zombies.");
        } else {
            // Han ganado los zombies
            System.out.println("Rick ha sido mortalmente mordido.");
        }
    }

    // funcion que indica quién ha ganado un combate
    private static void ganaCombate(int probabilidadExitoRickActual, int aleatorio) {
        return probabilidadExitoRickActual >= aleatorio;
        }

}