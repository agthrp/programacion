import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Creamos el escáner para poder acceder a la entrada del sistema
        Scanner scanner = new Scanner(System.in);

        // Acumulamos los goles y la gráfica de cada equipo
        int golesEquipo1 = 0;
        String graficaEquipo1 = "";
        int golesEquipo2 = 0;
        String graficaEquipo2 = "";

        System.out.println("SIMULADOR DE TANDA DE PENALTIES");

        // Solicitamos los nombres de los dos equipos
        System.out.print("Nombre del equipo 1 (usuario): ");
        String nombreEquipo1 = scanner.nextLine();
        System.out.print("Nombre del equipo 2 (ordenador): ");
        String nombreEquipo2 = scanner.nextLine();

        // Conocemos de antemano el número de repeticiones
        // Utilizamos el contador del bucle como contador de rondas (en cada ronda cada
        // equipo lanza un penalty)
        for (int ronda = 1; ronda <= 5; ronda++) {
            System.out.println("RONDA " + ronda);

            System.out.println("Lanza el penalty el equipo " + nombreEquipo1);

            // Solicitamos el lado del lanzamiento por parte del usuario
            System.out.print("A qué lado quiere tirar el penalty (1-Izquierda, 2-Centro, 3-Derecha): ");
            int ladoTiradorEquipo1 = scanner.nextInt();
            scanner.nextLine();
            // Generamos un valor aleatorio entre 1 y 3 que indique el lado al que se tira
            // el portero del ordenador
            int ladoPorteroEquipo2 = ((int) Math.floor(Math.random() * 3)) + 1;

            if (ladoTiradorEquipo1 == ladoPorteroEquipo2) {
                // Si coinciden ambos lados entonces el portero ha parado el penalty
                System.out.println("PARADA!!!");
                graficaEquipo1 += "X";
            } else {
                // Si no coinciden ambos lados entonces ha sido gol y se incrementa el número de
                // goles del equipo 1
                golesEquipo1++;
                System.out.println("GOL!!!");
                graficaEquipo1 += "O";
            }

            System.out.println(nombreEquipo1 + "\t" + graficaEquipo1);
            System.out.println(nombreEquipo2 + "\t" + graficaEquipo2);

            System.out.println("Lanza el penalty el equipo " + nombreEquipo2);

            // Solicitamos el lado de la parada por parte del usuario
            System.out.print("A qué lado se quiere tirar para parar el penalty (1-Izquierda, 2-Centro, 3-Derecha): ");
            int ladoPorteroEquipo1 = scanner.nextInt();
            scanner.nextLine();
            // Generamos un valor aleatorio entre 1 y 3 que indique el lado al que lanza el
            // ordenador
            int ladoTiradorEquipo2 = ((int) Math.floor(Math.random() * 3)) + 1;

            if (ladoPorteroEquipo1 == ladoTiradorEquipo2) {
                // Si coinciden ambos lados entonces el portero ha parado el penalty
                System.out.println("PARADA!!!");
                graficaEquipo2 += "X";
            } else {
                // Si no coinciden ambos lados entonces ha sido gol y se incrementa el número de
                // goles del equipo 2
                golesEquipo2++;
                System.out.println("GOL!!!");
                graficaEquipo2 += "O";
            }

            System.out.println(nombreEquipo1 + "\t" + graficaEquipo1);
            System.out.println(nombreEquipo2 + "\t" + graficaEquipo2);
        }

        // Mostramos por pantalla el resultado final
        System.out.println("RESULTADO FINAL:");
        System.out.println(nombreEquipo1 + "\t" + golesEquipo1 + "\t" + graficaEquipo1);
        System.out.println(nombreEquipo2 + "\t" + golesEquipo2 + "\t" + graficaEquipo2);

        // Cerramos el escáner
        scanner.close();
    }
}
