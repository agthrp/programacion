import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // En un partido de baloncesto hay unas 150 posesiones de media
        final int TOTAL_POSESIONES_POR_PARTIDO = 150;

        // Probabilidad de lanzamiento de 2 puntos
        final int EQUIPO1_LANZA_2 = 85;
        final int EQUIPO2_LANZA_2 = 80;

        // Probabilidad de acierto en lanzamiento de 2 puntos
        final int EQUIPO1_ACIERTO_2 = 55;
        final int EQUIPO2_ACIERTO_2 = 50;

        // Probabilidad de acierto en lanzamiento de 3 puntos
        final int EQUIPO1_ACIERTO_3 = 45;
        final int EQUIPO2_ACIERTO_3 = 35;

        // Probabilidad de coger un rebote defensivo (tras lanzamiento del equipo
        // contrario)
        final int EQUIPO1_REBOTE_DEFENSIVO = 80;
        final int EQUIPO2_REBOTE_DEFENSIVO = 75;

        System.out.println("SIMULADOR DE PARTIDO DE BALONCESTO");

        // Nombres de los equipos
        System.out.print("Nombre del equipo 1: ");
        String equipo1 = scanner.nextLine();
        System.out.print("Nombre del equipo 2: ");
        String equipo2 = scanner.nextLine();

        // Puntuaciones de los equipos (inicialmente a 0)
        int puntosEquipo1 = 0;
        int puntosEquipo2 = 0;

        System.out.println("Comienzo del partido...");
        System.out.println(marcadorActual(equipo1, puntosEquipo1, equipo2, puntosEquipo2));

        // Salto inicial: misma probabilidad para ambos equipos
        // La variable turno indica qué equipo tiene la posesión
        String equipoConPosesion = salto(equipo1, equipo2);

        // Contadores y variable de control
        int numeroPosesion = 1;
        boolean partidoEnJuego = true;

        while (partidoEnJuego) {

            System.out.println("Posesión para el equipo " + equipoConPosesion);
            System.out.println("Pulsa ENTER para continuar...");
            scanner.nextLine();

            int valorCanasta = ataque(equipo1, equipo2, equipoConPosesion, EQUIPO1_LANZA_2, EQUIPO2_LANZA_2,
                    EQUIPO1_ACIERTO_2, EQUIPO2_ACIERTO_2, EQUIPO1_ACIERTO_3, EQUIPO2_ACIERTO_3);

            if (valorCanasta == 0) {
                // No se ha anotado, se disputa el rebote
                equipoConPosesion = rebote(equipo1, equipo2, equipoConPosesion, EQUIPO1_REBOTE_DEFENSIVO, EQUIPO2_REBOTE_DEFENSIVO);
                System.out.println("Rebote para el equipo " + equipoConPosesion);
            } else {
                // Se ha anotado
                // Actualizamos el marcador
                if (equipoConPosesion.equals(equipo1)) {
                    puntosEquipo1 = actualizaMarcador(puntosEquipo1, valorCanasta);
                } else {
                    puntosEquipo2 = actualizaMarcador(puntosEquipo2, valorCanasta);
                }
                System.out.println("Canasta de " + equipoConPosesion + " de " + valorCanasta + " puntos");
                System.out.println(marcadorActual(equipo1, puntosEquipo1, equipo2, puntosEquipo2));
                equipoConPosesion = siguienteTurno(equipo1, equipo2, equipoConPosesion);
            }

            if (numeroPosesion == TOTAL_POSESIONES_POR_PARTIDO) {
                // Ultima posesión del partido
                partidoEnJuego = false;
            } else {
                numeroPosesion++;
            }

        }

        // Fin del partido
        System.out.println("Fin del partido...");
        System.out.println(marcadorActual(equipo1, puntosEquipo1, equipo2, puntosEquipo2));

        scanner.close();
    }

    /**
     * Indica qué equipo ha ganado el salto inicial.
     * 
     * @param equipo1 Nombre del equipo 1.
     * @param equipo2 Nombre del equipo 2.
     * @return Nombre del equipo que ha ganado el salto.
     */
    private static String salto(String equipo1, String equipo2) {
        return "";
    }

    /**
     * Devuelve los puntos anotados en un ataque.
     * 
     * @param equipo1 Nombre del equipo 1.
     * @param equipo2 Nombre del equipo 2.
     * @param turno   Nombre del equipo que tiene la posesión de ataque.
     * @param probabilidadEquipo1Lanza2 Probabilidad de que el equipo 1 lance a canasta de 2 puntos.
     * @param probabilidadEquipo2Lanza2 Probabilidad de que el equipo 2 lance a canasta de 2 puntos.
     * @param probabilidadEquipo1Acierto2 Probabilidad de que el equipo 1 acierte un lanzamiento de 2 puntos.
     * @param probabilidadEquipo2Acierto2 Probabilidad de que el equipo 2 acierte un lanzamiento de 2 puntos.
     * @param probabilidadEquipo1Acierto3 Probabilidad de que el equipo 1 acierte un lanzamiento de 3 puntos.
     * @param probabilidadEquipo2Acierto3 Probabilidad de que el equipo 2 acierte un lanzamiento de 3 puntos.
     * @return 0, 2 o 3 puntos.
     */
    private static int ataque(String equipo1, String equipo2, String turno, int probabilidadEquipo1Lanza2,
            int probabilidadEquipo2Lanza2, int probabilidadEquipo1Acierto2,
            int probabilidadEquipo2Acierto2, int probabilidadEquipo1Acierto3, int probabilidadEquipo2Acierto3) {
        return 0;
    }

    /**
     * Devuelve el equipo que se hace con el rebote tras un lanzamiento a canasta.
     * 
     * @param equipo1 Nombre del equipo 1.
     * @param equipo2 Nombre del equipo 2.
     * @param turno   Nombre del equipo que tiene la posesión de ataque.
     * @param probabilidadEquipo1ReboteDefensivo Probabilidad de que el equipo 1 coja el rebote defensivo.
     * @param probabilidadEquipo2ReboteDefensivo Probabilidad de que el equipo 2 coja el rebote defensivo.
     * @return Nombre del equipo que se ha hecho con el rebote.
     */
    private static String rebote(String equipo1, String equipo2, String turno, int probabilidadEquipo1ReboteDefensivo,
            int probabilidadEquipo2ReboteDefensivo) {
        return "";
    }

    /**
     * Calcula el total de puntos tras una canasta.
     * 
     * @param puntos       Puntos antes de la canasta.
     * @param valorCanasta Puntos que vale la canasta.
     * @return El total de puntos actualizado.
     */
    private static int actualizaMarcador(int puntos, int valorCanasta) {
        return 0;
    }

    /**
     * Construye el marcador actual del partido.
     * 
     * @param equipo1       Nombre del equipo 1.
     * @param puntosEquipo1 Puntos del equipo 1.
     * @param equipo2       Nombre del equipo 2.
     * @param puntosEquipo2 Puntos del equipo 2.
     * @return Texto con el marcador actual del partido.
     */
    private static String marcadorActual(String equipo1, int puntosEquipo1, String equipo2, int puntosEquipo2) {
        return "";
    }

    /**
     * Cambia la posesión de equipo.
     * 
     * @param equipo1      Nombre del equipo 1.
     * @param equipo2      Nombre del equipo 2.
     * @param equipoActual Nombre del equipo que tenía la posesión.
     * @return Nombre del equipo que tiene la nueva posesión.
     */
    private static String siguienteTurno(String equipo1, String equipo2, String equipoActual) {
        return "";
    }
}
