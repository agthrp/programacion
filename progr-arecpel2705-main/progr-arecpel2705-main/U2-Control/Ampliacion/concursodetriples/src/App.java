import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*Vamos a desarrollar un juego que simule el concurso de triples de la NBA. A continuación
        se describen las reglas de concurso:
        ● Existen 5 carros (numerados del 1 al 5). Dos carros se sitúan en las esquinas otro en
        el centro y los dos restantes entre el centro y las esquinas.
        ● En cada carro hay 5 balones, 4 normales y 1 multicolor (siempre el último en
        lanzarse).
        ● Cada canasta con balón normal suma 1 punto, mientras que si el balón es multicolor
        suma 2 puntos.
        Al inicio del juego, tenemos que elegir si queremos competir con Stephen Curry o con Larry
        Bird. Larry Bird tenía un alto porcentaje de acierto desde las esquinas (85%), mientras que
        bajaba un poco en el resto de posiciones (75%). Stephen Curry sin embargo tiene el mismo
        porcentaje de acierto desde cualquier posición (80%). El juego se detendrá a la espera de
        pulsación al finalizar cada carro, indicando la siguiente información:
        CARRO 3
        BALÓN 1 CANASTA
        BALÓN 2 CANASTA
        BALÓN 3 ERROR
        BALÓN 4 CANASTA
        BALÓN 5 ERROR
        PUNTUACIÓN CARRO 3
        Pulse para continuar…
        Al final del juego, se debe indicar la puntuación obtenida y la posibilidad de volver a
        intentarlo. */

        int ptobabilidadLarry_Esquina = 85;
        int probabilidadLarry_Resto = 75;
        int probabilidadStephen = 80;

        System.out.println("Bienvenido al concurso de triples de la NBA!");
        System.out.println("Elige tu jugador: (1) Stephen Curry (2) Larry Bird");
        int jugador = sc.nextInt();
        sc.nextLine();

        int puntuacionTotal = 0;
        int porcentajeAcierto = 0;
        boolean jugar = true;

        while (jugar) {
        for (int i = 1; i < 6; i++) {
            System.out.println("Carro" + i);
            int puntuacionCarro = 0;
            for (int jugada = 0; jugada < 5; jugada++) {
                if (jugador == 1) {
                    porcentajeAcierto = probabilidadStephen;
                } else {
                    if (i == 0 || i == 4) {
                        porcentajeAcierto = ptobabilidadLarry_Esquina;
                    } else {
                        porcentajeAcierto = probabilidadLarry_Resto;
                    }
                }

                int lanzamiento = (int)(Math.random() * 100) + 1;
                if (lanzamiento <= porcentajeAcierto) {
                    System.out.println("Balón " + (jugada + 1) + ": CANASTA");
                    if (jugada == 4) {
                        puntuacionCarro += 2;
                    } else {
                        puntuacionCarro += 1;
                    }
                } else {
                    System.out.println("Balón " + (jugada + 1) + ": ERROR");
                }
            }
            System.out.println("PUNTUACIÓN CARRO " + (i + 1) + ": " + puntuacionCarro);
            puntuacionTotal += puntuacionCarro;
            System.out.println("Pulse para continuar...");
            sc.nextLine();
        }

        System.out.println("Puntuación total: " + puntuacionTotal);
        System.out.println("¿Quieres intentarlo de nuevo? (s/n)");
        String respuesta = sc.nextLine();

        if (respuesta.equals("s")) {
            jugar = true;
            puntuacionTotal = 0;
        } else {
            jugar = false;
        }
    }
        sc.close();
    }
}
