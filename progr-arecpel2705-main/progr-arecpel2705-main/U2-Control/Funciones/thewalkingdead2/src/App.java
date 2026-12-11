import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * Juego basado en la popular serie.
         * Rick se encuentra con un número determinado de zombies, entre 5 y 10. Para
         * sobrevivir debe ejecutarlos enfrentándose de forma individual a cada uno de
         * ellos sólo con un cuchillo para evitar ser mordido por un zombie. Las reglas
         * son las siguientes:
         * * Rick tiene 3 vidas. Esto quiere decir que cuando sea mordido por tercera
         * vez
         * muere.
         * Cada zombie tiene 1 vida. Esto quiere decir que muere en cuanto es
         * acuchillado.
         * El zombie que muerde a Rick permanece con vida y se repite el enfrentamiento
         * (siempre que Rick no haya muerto).
         * Rick tiene a priori un 90% de ganar un enfrentamiento, pero este porcentaje
         * se reduce en un 5% por cada combate librado, es el efecto del cansancio.
         * * 1) RONDAS
         * * Un combate se compone de rondas.
         * Gana el combate el primero que llegue a tres (ya sean cuchilladas o
         * mordeduras).
         * Perder una ronda no tiene efecto sobre las vidas de Rick, pero perder el
         * combate sí lo hace perder una vida.
         * Si el zombie gana el combate y Rick aún tiene vidas, entonces vuelve a
         * combatir con el mismo zombie totalmente restablecido de las posibles
         * cuchilladas que haya recibido.
         * 
         * jkd jkidewajd awkdjeif fjhefhjejfije kdkvjsdiuejfeijfepfei9fwdjiwj,jipsije,kikkkkeook kjeofpiéfk
         * erk  jfjen sikejer kfoieijf fjmfieñwñe  éfjie´eoeifkp9kej  oppfpsp ijfwjfoiwefjijefjeoifjoi
         * lmkddkddm jfmne lfk  
         */

        // ponemos aqui las variables
        final int vidaInicial = 3; // las vidas iniciales
        final int probabilidadInicial = 90; // probabilidad inicial
        final int numZombieInicial = ((int) Math.floor(Math.random() * 6)) + 5; // nom zombies aleatorio de 5 a 10
        int cansancioCombate = 5; // Esta variable no se usa, pero se mantiene para la estructura
        int numZombieRestante = numZombieInicial;
        int vidaActual = vidaInicial;
        int rondas = 1; // Esta variable se usa para el bucle de rondas
        int probabilidadExito = probabilidadInicial; // Probabilidad fija
        int combate = 1;

        // Contadores para el resumen final (necesarios para el resultado del juego)
        int numeroCuchilladasTotales = 0;
        int numeroMordidasTotales = 0;

        // Rick contra N zombies.
        System.out.println("Rick contra " + numZombieInicial + " zombies");

        // empezamos el bucle principal (el juego continúa mientras queden zombies y
        // Rick tenga vidas)
        while (numZombieRestante > 0 && vidaActual > 0) {

            // Reiniciamos los contadores de rondas para este nuevo combate
            int numeroCuchilladas = 0; // Cuchilladas de Rick en este combate (max 3)
            int numeroMordidas = 0; // Mordeduras del Zombie en este combate (max 3)

            System.out.println("Combate Nº" + combate);
            // rondas
            



            System.out.println("Rick tiene " + vidaActual + " vidas");
            mensajeConPausa(sc, "Pulse para continuar...");
            sc.nextLine();

            // Sigue mientras nadie llegue a 3
            while (numeroCuchilladas < 3 && numeroMordidas < 3) {

                // Ronda actual
                System.out.println("Ronda: " + (numeroCuchilladas + numeroMordidas + 1));
                int aleatorio = ((int) Math.floor(Math.random() * 100)) + 1;
                if (probabilidadExito >= aleatorio) {
                    // gana rick la ronda
                    System.out.println("Rick acuchilla al zombie");
                    numeroCuchilladas++;
                } else {
                    // gana el zombie la ronda
                    System.out.println("El zombie muerde a Rick");
                    numeroMordidas++;
                }
            }

            System.out.println(muestraMensajeFinPartida(numeroMordidasTotales));
            // Pausa entre combates si el juego no ha terminado
            if (numZombieRestante > 0 && vidaActual > 0) {
                System.out.print("Preparándose para el siguiente combate... Pulse para continuar...");
                sc.nextLine();
            }
        }

        if (numZombieRestante == 0) {
            System.out.println("Rick ha acuchillado a todos los zombies");
        } else if (vidaActual <= 0) {
            System.out.println("Rick ha sido mortalmente mordido");
        }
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