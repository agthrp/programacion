import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        final int NUMERO_TIRADAS = 3;

        mensajeSinPausa("BIENVENIDO AL JUEGO DE LOS DADOS MÁGICOS");

        boolean sigueJugando = false;

        do {
            int numeroRondas = solicitaNumeroRondas(scanner);

            // Puntuaciones de la partida
            int puntuacionPartidaUsuario = 0;
            int puntuacionPartidaOrdenador = 0;

            for (int i = 1; i <= numeroRondas; i++) {
                // Inicio de la ronda
                mensajeConPausa(scanner, "INICIO DE LA RONDA Nº" + i);

                // Usuario
                mensajeConPausa(scanner, "TURNO: usuario");
                int prediccionUsuario = prediccionUsuario(scanner);
                int sumaTiradasUsuario = tiraLosDados(scanner, NUMERO_TIRADAS);
                int puntuacionRondaUsuario = calculaPuntuacionPrediccion(prediccionUsuario, sumaTiradasUsuario);
                resumen(prediccionUsuario, sumaTiradasUsuario, puntuacionRondaUsuario);

                // Ordenador
                mensajeConPausa(scanner, "TURNO: ordenador");
                int prediccionOrdenador = prediccionOrdenador(scanner);
                int sumaTiradasOrdenador = tiraLosDados(scanner, NUMERO_TIRADAS);
                int puntuacionRondaOrdenador = calculaPuntuacionPrediccion(prediccionOrdenador, sumaTiradasOrdenador);
                resumen(prediccionOrdenador, sumaTiradasOrdenador, puntuacionRondaOrdenador);

                // Actualizar puntuaciones de la partida
                puntuacionPartidaUsuario += puntuacionRondaUsuario;
                puntuacionPartidaOrdenador += puntuacionRondaOrdenador;

                // Marcador
                marcador(puntuacionPartidaUsuario, puntuacionPartidaOrdenador);

                // Fin de la ronda
                mensajeConPausa(scanner, "FIN DE LA RONDA Nº" + i);
            }

            // Resultado final
            resultadoFinal(puntuacionPartidaUsuario, puntuacionPartidaOrdenador);

            // Nueva partida
            sigueJugando = solicitaNuevaPartida(scanner);

        } while (sigueJugando);

        scanner.close();
    }

    /**
     * Solicita un número entero al usuario con un mensaje.
     * 
     * @param scanner
     * @param mensaje
     * @return número entero introducido por el usuario
     */
    private static int solicitaNumeroEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        int numero = scanner.nextInt();
        scanner.nextLine();
        return numero;
    }

    /**
     * Solicita el número de rondas para la partida.
     * 
     * @param scanner
     * @return número de rondas
     */
    private static int solicitaNumeroRondas(Scanner scanner) {
        int numeroRondas = solicitaNumeroEntero(scanner, "Introduce el número de rondas que tendrá la partida... ");
        while (numeroRondas <= 0 || numeroRondas > 10) {
            System.out.println("El número de rondas debe estar entre 1 y 10.");
            numeroRondas = solicitaNumeroEntero(scanner, "Introduce el número de rondas que tendrá la partida... ");
        }
        return numeroRondas;
    }

    /**
     * Genera un número aleatorio entre los valores indicados (ambos incluidos).
     * 
     * @param desde valor mínimo
     * @param hasta valor máximo
     * @return número aleatorio generado
     */
    private static int aleatorio(int desde, int hasta) {
        return (int) Math.floor(Math.random() * (hasta - desde + 1)) + desde;
    }

    /**
     * Solicita la predicción al usuario con un mensaje
     * 
     * @param scanner
     * @return predicción del usuario
     */
    private static int prediccionUsuario(Scanner scanner) {
        int prediccionUsuario = solicitaNumeroEntero(scanner, "Introduce tu predicción para esta ronda (3-18)... ");
        while (prediccionUsuario < 3 || prediccionUsuario > 18) {
            System.out.println("La predicción debe estar entre 3 y 18.");
            prediccionUsuario = solicitaNumeroEntero(scanner, "Introduce tu predicción para esta ronda (3-18)... ");
        }
        return prediccionUsuario;
    }

    /**
     * Genera una predicción aleatoria para el ordenador con un mensaje con pausa.
     * 
     * @param scanner
     * @return predicción del ordenador
     */
    private static int prediccionOrdenador(Scanner scanner) {
        int prediccionOrdenador = aleatorio(3, 18);
        mensajeConPausa(scanner, "La predicción del ordenador para esta ronda (3-18) es " + prediccionOrdenador);
        return prediccionOrdenador;
    }

    /**
     * Realiza las tiradas de dados y muestra los resultados, pausando en cada
     * tirada.
     * 
     * @param scanner
     * @param numeroTiradas
     * @return suma de los resultados de las tiradas
     */
    private static int tiraLosDados(Scanner scanner, int numeroTiradas) {
        int sumaTiradas = 0;
        for (int tirada = 1; tirada <= numeroTiradas; tirada++) {
            int resultado = aleatorio(1, 6);
            mensajeConPausa(scanner, "Tirada nº" + tirada + ": " + resultado);
            sumaTiradas += resultado;
        }
        return sumaTiradas;
    }

    /**
     * Calcula la puntuación obtenida según la predicción y el valor real.
     * 
     * @param valorPrediccion
     * @param valorReal
     * @return puntuación obtenida
     */
    private static int calculaPuntuacionPrediccion(int valorPrediccion, int valorReal) {
        int puntuacionPrediccion = 0;
        if (valorPrediccion == valorReal) {
            puntuacionPrediccion += 10;
        } else if (valorPrediccion - 1 == valorReal || valorPrediccion + 1 == valorReal) {
            puntuacionPrediccion += 8;
        } else if (valorPrediccion - 2 == valorReal || valorPrediccion + 2 == valorReal) {
            puntuacionPrediccion += 5;
        } else if (valorPrediccion - 3 == valorReal || valorPrediccion + 3 == valorReal) {
            puntuacionPrediccion += 3;
        } else if (valorPrediccion - 4 == valorReal || valorPrediccion + 4 == valorReal) {
            puntuacionPrediccion += 2;
        } else if (valorPrediccion - 5 == valorReal || valorPrediccion + 5 == valorReal) {
            puntuacionPrediccion += 1;
        }
        return puntuacionPrediccion;
    }

    /**
     * Muestra un resumen.
     * 
     * @param prediccion
     * @param sumaTiradas
     * @param puntuacion
     */
    private static void resumen(int prediccion, int sumaTiradas, int puntuacion) {
        System.out.println("RESUMEN");
        System.out.println("Predicción: " + prediccion);
        System.out.println("Suma de tiradas: " + sumaTiradas);
        System.out.println("Puntuación de la ronda: " + puntuacion);
    }

    /**
     * Muestra el marcador actual de la partida.
     * 
     * @param puntuacionUsuario
     * @param puntuacionOrdenador
     */
    private static void marcador(int puntuacionUsuario, int puntuacionOrdenador) {
        System.out.println("MARCADOR");
        System.out.println("Puntuación usuario: " + puntuacionUsuario);
        System.out.println("Puntuación ordenador: " + puntuacionOrdenador);
    }

    /**
     * Muestra el resultado final de la partida.
     * 
     * @param puntuacionUsuario
     * @param puntuacionOrdenador
     */
    private static void resultadoFinal(int puntuacionUsuario, int puntuacionOrdenador) {
        System.out.println("RESULTADO FINAL");
        System.out.println("Puntuación usuario: " + puntuacionUsuario);
        System.out.println("Puntuación ordenador: " + puntuacionOrdenador);
        if (puntuacionUsuario > puntuacionOrdenador) {
            System.out.println("¡ENHORABUENA! Has ganado la partida.");
        } else if (puntuacionUsuario < puntuacionOrdenador) {
            System.out.println("Lo siento, ha ganado el ordenador.");
        } else {
            System.out.println("La partida ha terminado en empate.");
        }
    }

    /**
     * Muestra un mensaje sin pausa.
     * 
     * @param mensaje
     */
    private static void mensajeSinPausa(String mensaje) {
        System.out.println(mensaje);
    }   

    /**
     * Muestra un mensaje y espera a que el usuario pulse Enter para continuar.
     * 
     * @param scanner
     * @param mensaje
     */
    private static void mensajeConPausa(Scanner scanner, String mensaje) {
        System.out.print(mensaje + ". Pulse Enter para continuar... ");
        scanner.nextLine();
    }

    /**
     * Solicita al usuario si desea jugar una nueva partida.
     * 
     * @param scanner
     * @return true si desea jugar una nueva partida, false en caso contrario
     */
    private static boolean solicitaNuevaPartida(Scanner scanner) {
        return solicitaNumeroEntero(scanner, "¿Desea jugar una nueva partida? (1: Sí, Cualquier otro valor: No)... ") == 1;
    }
}
