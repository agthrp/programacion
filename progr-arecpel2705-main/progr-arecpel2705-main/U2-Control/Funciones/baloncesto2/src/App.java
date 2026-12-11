/*Vamos a implementar un simulador de un partido de baloncesto entre dos equipos.
El objetivo es crear un programa que reproduzca, de forma simplificada, el desarrollo de un
partido con sus posesiones, lanzamientos, rebotes y marcador.
Para simplificar el trabajo, se proporciona la función main() completa, que ya contiene el
flujo del programa y las llamadas a las funciones necesarias. Tu tarea consiste en
implementar los métodos auxiliares que se indican a continuación, respetando sus nombres,
parámetros y tipo de retorno.
El funcionamiento de nuestro simulador es el siguiente:
● El programa solicita el nombre de los dos equipos que disputan el partido.
● A continuación, simula unas 150 posesiones (ataques) alternando entre ambos
equipos.
● En cada posesión, un equipo puede:
○ Lanzar a canasta de 2 o 3 puntos, con una cierta probabilidad.
○ Anotar o fallar, según su porcentaje de acierto.
■ Si falla, se disputa un rebote que puede ser ofensivo (mantiene la
posesión) o defensivo (cambia de equipo).
● El marcador se actualiza en cada canasta.
● Al finalizar las posesiones, se muestra el resultado final del partido.
Una vez hayas finalizado la implementación anterior modifícala para añadir una nueva
característica: en los partidos de baloncesto hay robos de balón, por tanto define una nueva
función (y aquellas constantes que consideres necesarias) y úsala en la función principal
para incorporar esta nueva característica. */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        nombreEquipos(sc);
        
    }
    private static void nombreEquipos(Scanner sc) {
        System.out.println("Dime el nombre del primer equipo");
        String equipo1 = sc.nextLine();
        System.out.println("Dime el nombre del segundo equipo");
        String equipo2 = sc.nextLine();
    }

}
