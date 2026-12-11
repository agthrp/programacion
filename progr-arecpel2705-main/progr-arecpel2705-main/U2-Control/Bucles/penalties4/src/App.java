import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

    /* Vamos a desarrollar un programa que simule una tanda de penalties de fútbol.
    Los contendientes serán el usuario (equipo 1) y el ordenador (equipo 2), siendo el desarrollo de la tanda como sigue:

    Se solicitará el nombre de los equipos antes de comenzar la tanda.
    Cada equipo debe tirar 5 penalties.
    Cuando el usuario lance un penalty, el programa le preguntará dónde quiere lanzarlo: 1 IZQ, 2 CEN, 3 DER.
    Cuando el usuario pare un penalty, el programa le preguntará dónde quiere tirarse: 1 IZQ, 2 CEN, 3 DER.
    El ordenador lanzará los penalties y se tirará aleatoria (IZQ, CEN, DER).
    La tanda siempre la empieza el usuario.
    Al final de la tanda se indicará el ganador o si se ha producido un empate.

    Detener la tanda cuando ya exista un ganador aunque no se hayan tirado todos los penalties.
    
    Si al finalizar la tanda (5 intentos) se llega a un empate continuar la tanda hasta que se produzca un desempate.
    */

        // variables
        int goles1 = 0;
        int goles2 = 0;

        int x = 5;
        int y = 1;

        int ronda = 1;

        String puntuacioneq1 = "";
        String puntuacioneq2 = "";

        int rondasMax = 5;

        boolean ok = true;

        // empezamos a preguntyar los nombres de los equipos
        System.out.print("Dime el nombre del primer equipo: ");
        String eq1 = sc.nextLine();

        System.out.print("Dime el nombre del segundo equipo: ");
        String eq2 = sc.nextLine();

        while (ok) {
            // tira equipo1 (usuario)
            System.out.print("¿A donde quieres lanzar el penalti?: ");
            int penal = sc.nextInt();
            sc.nextLine();

            if (penal == 1) {
                System.out.println("El usuario ha lanzado a la izquierda");
            } else if (penal == 2) {
                System.out.println("El usuario ha lanzado al centro");
            } else if (penal == 3) {
                System.out.println("El usuario ha lanzado a la derecha");
            } else {
                System.out.println("Introduzca un número del 1 al 3");
            }

            // equipo2 (máquina) para penalti de equipo1 (usuario)
            System.out.println("El equipo " + eq2 + " va a lanzarse...");
            int aleatorio1 = ((int) Math.floor(Math.random() * x)) + y;

            System.out.println("El equipo " + eq2 + " a lanzado a " + aleatorio1);

            if (aleatorio1 == 1 && penal == 1) {
                System.out.println("El equipo " + eq2 + "ha parado el penalti de " + eq1);
                System.out.println("X");
                puntuacioneq1 = puntuacioneq1 + "X";
            } else if (aleatorio1 == 2 && penal == 2) {
                System.out.println("El equipo " + eq2 + "ha parado el penalti de " + eq1);
                System.out.println("X");
                puntuacioneq1 = puntuacioneq1 + "X";
            } else if (aleatorio1 == 3 && penal == 3) {
                System.out.println("El equipo " + eq2 + "ha parado el penalti de " + eq1);
                System.out.println("X");
                puntuacioneq1 = puntuacioneq1 + "X";
            } else {
                System.out.println("Gol del equipo " + eq1);
                goles1++;
                System.out.println("O");
                puntuacioneq1 = puntuacioneq1 + "O";
            }

            // tira equipo2 (máquina)
            System.out.println("El equipo " + eq2 + " está tirando...");
            int aleatorio = ((int) Math.floor(Math.random() * x)) + y;

            System.out.println("El equipo " + eq2 + " a lanzado a " + aleatorio);

            // equipo1 (usuario) para penalti de equipo2 (máquina)
            System.out.print("¿Hacia dónde quieres lanzarte?: ");
            int parar = sc.nextInt();
            sc.nextLine();
            if (parar == 1 && aleatorio == 1) {
                System.out.println("El equipo " + eq1 + "ha parado el penalti de " + eq2);
                System.out.println("X");
                puntuacioneq2 = puntuacioneq2 + "X";
            } else if (parar == 2 && aleatorio == 2) {
                System.out.println("El equipo " + eq1 + "ha parado el penalti de " + eq2);
                System.out.println("X");
                puntuacioneq2 = puntuacioneq2 + "X";
            } else if (parar == 3 && aleatorio == 3) {
                System.out.println("El equipo " + eq1 + "ha parado el penalti de " + eq2);
                System.out.println("X");
                puntuacioneq2 = puntuacioneq2 + "X";
            } else {
                System.out.println("Gol del equipo " + eq2);
                goles2++;
                puntuacioneq2 = puntuacioneq2 + "O";
            }

            // contamos las rondas
            ronda++;
            System.out.println("Esta es la ronda:" + ronda);

            // para terminar las rondas
            if (goles1 > (rondasMax - goles2)) {
                System.out.println("Han finalizado los penalties");
                ok = false;
            } else if (goles2 > (rondasMax - goles1)) {
                System.out.println("Han finalizado los penalties");
                ok = false;
            } else if (goles1 == goles2) {
                System.out.println("Empate, seguimos jugando");
            }
        }
        
        // para ver quien ha ganado
        if (goles1 > goles2) {
            System.out.println("El equipo " + eq1 + " ha ganado");
        } else if (goles1 < goles2) {
            System.out.println("El equipo " + eq2 + " ha ganado");
        } 

        // la cuenta de los aciertos y fallos
        System.out.println("La tanda del equipo " + eq1 + " ha sido: " + puntuacioneq1);
        System.out.println("La tanda del equipo " + eq2 + " ha sido: " + puntuacioneq2);

    }
}
