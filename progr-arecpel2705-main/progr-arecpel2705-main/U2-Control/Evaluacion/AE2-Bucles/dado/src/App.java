import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * Simulador que contabilice rachas al lanzar consecutivamente un dado
         * - Conocer cuantas tiradas son necesarias para alcanzar racha de num
         * consecutivos (1,2,3) o mayores (4,5,6)
         * - Lanzara indefinitivamente el dado hasta que haya racha
         * - Cuando haya terminara y se mostrara el num de tiradas
         */

        int x = 6;
        int y = 1;
        int numeroTiradas = 0;
        int rachasMenores = 0;
        int rachasMayores = 0;
        boolean salir = true;

        System.out.println("INICIO");

        while (salir) {
            // empezamos las tiradas
            int aleatorio = ((int) Math.floor(Math.random() * x)) + y;
            sc.nextLine();

            // tiramos aleatoriamente el dado
            if (aleatorio >= 1 && aleatorio <= 3) {
                if (rachasMenores == 3) {
                    salir = false;
                }
                rachasMenores++;
                rachasMayores = 0;
                System.out.println("Tiro el dado y obtengo un " + aleatorio + ". Rachas menores " + rachasMenores
                        + ". Pulse para continuar...");

                sc.nextLine();
            } else {
                if (rachasMayores == 3) {
                    salir = false;
                }
                rachasMayores++;
                rachasMenores = 0;
                System.out.println("Tiro el dado y obtengo un " + aleatorio + ". Racha mayores " + rachasMayores
                        + ". Pulse para continuar...");

            }

            // acumulamos las tiradas
            numeroTiradas++;
        }
        // conclusion, que son las tiradas
        System.out.println("Rachacompleta alcanzada en " + numeroTiradas + " tiradas.");
        System.out.println("FIN");

        sc.close();
    }
}
