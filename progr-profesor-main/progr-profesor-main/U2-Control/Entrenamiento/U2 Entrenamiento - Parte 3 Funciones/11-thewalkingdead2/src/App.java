import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Constantes iniciales
        final int NUMERO_VIDAS_INICIALES_RICK = 3;
        final int PROBABILIDAD_EXITO_INICIAL_RICK = 90;
        final int NUMERO_ZOMBIES_INICIALES = aleatorio(5, 10);
        final int CANSANCIO_COMBATE_RICK = 5;
        final int MORDISCOS_PARA_MORIR_RICK = 5;

        // Variables de la partida
        int numeroVidasRestantesRick = NUMERO_VIDAS_INICIALES_RICK;
        int numeroZombiesRestantes = NUMERO_ZOMBIES_INICIALES;
        int probabilidadExitoRickActual = PROBABILIDAD_EXITO_INICIAL_RICK;
        boolean magnum44Disponible = true;
        int mordiscosRecibidosRick = 0;

        int combate = 0;

        muestraMensajeInicioPartida(scanner, NUMERO_ZOMBIES_INICIALES);

        do {
            combate++;
            muestraMensajeInicioCombate(scanner, combate, numeroVidasRestantesRick);

            // Rondas
            int ronda = 0;
            int rondasGanadasRick = 0;
            int rondasGanadasZombie = 0;
            boolean usadoMagnum44 = false;
            boolean rickMuerePorMordiscos = false;

            do {
                ronda++;
                muestraMensajeInicioRonda(scanner, ronda);

                if (rondasGanadasZombie == 2 && magnum44Disponible) {
                    // Usar Magnum44
                    if (preguntarSiMagnum44(scanner)) {
                        muestraMensajeUsoMagnum44();
                        magnum44Disponible = false;
                        usadoMagnum44 = true;
                    }
                }

                if (!usadoMagnum44) {
                    // Ronda normal
                    if (ganaRondaRick(probabilidadExitoRickActual)) {
                        rondasGanadasRick++;
                        muestraMensajeRondaGanadaRick();
                    } else {
                        rondasGanadasZombie++;
                        mordiscosRecibidosRick++;
                        muestraMensajeRondaGanadaZombie();
                    }

                    muestraMensajeFinRonda(ronda, rondasGanadasRick, rondasGanadasZombie);

                    // Número de mordisos que ha recibido Rick
                    if (mordiscosRecibidosRick == MORDISCOS_PARA_MORIR_RICK) {
                        // Rick muere automáticamente
                        rickMuerePorMordiscos = true;
                        muestraMensajeRickDesangrado();
                    }
                }
            } while (rondasGanadasRick < 3 && rondasGanadasZombie < 3 && !usadoMagnum44 && !rickMuerePorMordiscos);

            if (ganaCombateRick(rondasGanadasRick, usadoMagnum44, rickMuerePorMordiscos)) {
                // Gana Rick
                muestraMensajeCombateGanadoRick();
                numeroZombiesRestantes--;
                probabilidadExitoRickActual -= CANSANCIO_COMBATE_RICK;
            } else {
                // Gana el zombie
                muestraMensajeCombateGanadoZombie();
                mordiscosRecibidosRick = 0;
                numeroVidasRestantesRick--;
                probabilidadExitoRickActual = PROBABILIDAD_EXITO_INICIAL_RICK;
            }

        } while (partidaActiva(numeroVidasRestantesRick, numeroZombiesRestantes));

        muestraMensajeFinPartida(numeroZombiesRestantes);

        scanner.close();
    }

    private static void muestraMensajeInicioPartida(Scanner scanner, int numeroZombiesIniciales) {
        mensajeConPausa(scanner, "Rick contra " + numeroZombiesIniciales + " zombies. Pulse para continuar...");
    }

    private static void muestraMensajeInicioCombate(Scanner scanner, int combate, int numeroVidasRestantesRick) {
        mensajeConPausa(scanner, "COMBATE Nº" + combate + ". Rick tiene " + numeroVidasRestantesRick
                + " vidas. Pulse para continuar...");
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
    private static boolean ganaCombateRick(int numeroRondasGanadasRick, boolean usadoMagnum44,
            boolean rickMuerePorMordiscos) {
        return !rickMuerePorMordiscos && (numeroRondasGanadasRick == 3 || usadoMagnum44);
    }

    private static void muestraMensajeInicioRonda(Scanner scanner, int ronda) {
        mensajeConPausa(scanner, "INICIO DE LA RONDA Nº" + ronda + ". Pulse para continuar...");
    }

    // Función que indica quién ha ganado una ronda
    private static boolean ganaRondaRick(int probabilidadExitoRickActual) {
        return probabilidadExitoRickActual >= aleatorio(1, 100);
    }

    private static void muestraMensajeRondaGanadaRick() {
        System.out.println("Rick acuchilla al zombie.");
    }

    private static void muestraMensajeRondaGanadaZombie() {
        System.out.println("El zombie muerde a Rick.");
    }

    private static void muestraMensajeFinRonda(int ronda, int rondasGanadasRick, int rondasGanadasZombie) {
        System.out.println(
                "FIN DE LA RONDA Nº" + ronda + " - Rick: " + rondasGanadasRick + " - Zombie: " + rondasGanadasZombie);
    }

    private static void muestraMensajeRickDesangrado() {
        System.out.println("Rick ha recibido demasiados mordiscos y se ha desangrado.");
    }

    private static boolean preguntarSiMagnum44(Scanner scanner) {
        System.out.print(
                "Rick está a punto de perder el combate. ¿Quieres que use la magnum 44 para acabar con el zombie? (1: Sí, 2: No): ");
        int eleccion = scanner.nextInt();
        scanner.nextLine();
        return eleccion == 1;
    }

    private static void muestraMensajeUsoMagnum44() {
        System.out.println("Rick usa la magnum 44 para acabar con el zombie.");
    }

    private static void muestraMensajeCombateGanadoRick() {
        System.out.println("Rick ha acabado con el zombie.");
    }

    private static void muestraMensajeCombateGanadoZombie() {
        System.out.println("El zombie ha acabado con Rick.");
    }
}
