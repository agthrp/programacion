import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Creamos el escáner para poder acceder a la entrada del sistema
        Scanner scanner = new Scanner(System.in);

        // Constante con la duración de la tanda
        final int NUMERO_PENALTIES_TANDA = 5;

        // Acumulamos los lanzamientos, los goles y la gráfica de cada equipo
        int lanzamientosEquipo1 = 0;
        int golesEquipo1 = 0;
        String graficaEquipo1 = "";
        int lanzamientosEquipo2 = 0;
        int golesEquipo2 = 0;
        String graficaEquipo2 = "";

        System.out.println("SIMULADOR DE TANDA DE PENALTIES");

        // Solicitamos los nombres de los dos equipos
        System.out.print("Nombre del equipo 1 (usuario): ");
        String nombreEquipo1 = scanner.nextLine();
        System.out.print("Nombre del equipo 2 (ordenador): ");
        String nombreEquipo2 = scanner.nextLine();

        // No conocemos de antemano el número de repeticiones por lo que no podemos
        // utilizar un bucle for
        // ¿Podemos utilizar un bucle while? Sí, aunque nunca se va a dar el caso de que
        // no entremos al bucle
        // ¿Podemos utilizar un bucle do-while? Sí, ya que al menos entraremos una vez
        // en el bucle (de hecho al menos 3 veces)
        // Además existe la circunstancia de que no siempre se van a lanzar los dos
        // penalties de la ronda, ya que puede
        // ocurrir que al lanzar el primer penalty de la ronda ya exista un ganador

        // Debemos pensar en la condición de control del bucle (será una expresión
        // booleana)
        // Seguirá habiendo ronda si el número de ronda es menor o igual que 5 y si no
        // existe ya un ganador
        // La primera parte es sencilla, la segunda es un poco más complicada: el equipo
        // 1 será el ganador si sus goles acumulados
        // es mayor que la suma de los goles del equipo 2 más los posibles goles que
        // podría marcar con los penalties restantes
        // Número de ronda es menor o igual que 5: ronda <= 5
        // Ya ha ganado el equipo 1: golesEquipo1 > golesEquipo2 +
        // penaltiesRestantesEquipo2
        // Ya ha ganado el equipo 2: golesEquipo2 > golesEquipo1 +
        // penaltiesRestantesEquipo1

        // Para que la condición de control sea entendible utilizaremos booleanos
        // Estas variables se inicializan a false (antes de empezar obviamente no hay
        // ganador) y deben actualizarse dentro del bucle cada vez que se lance un
        // penalty
        boolean ganadorEquipo1 = false;
        boolean ganadorEquipo2 = false;

        int ronda = 1;

        while (ronda <= NUMERO_PENALTIES_TANDA && !ganadorEquipo1 && !ganadorEquipo2) {
            System.out.println("RONDA " + ronda);

            System.out.println("Lanza el penalty el equipo " + nombreEquipo1);

            // Solicitamos el lado del lanzamiento por parte del usuario
            System.out.print("A qué lado quiere tirar el penalty (1-Izquierda, 2-Centro, 3-Derecha): ");
            int ladoTiradorEquipo1 = scanner.nextInt();
            scanner.nextLine();
            // Generamos un valor aleatorio entre 1 y 3 que indique el lado al que se tira
            // el portero del ordenador
            int ladoPorteroEquipo2 = ((int) Math.floor(Math.random() * 3)) + 1;

            // Incrementamos el número de lanzamientos del equipo 1
            lanzamientosEquipo1++;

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

            // Actualizamos las variables implicadas en la condición de control
            ganadorEquipo1 = golesEquipo1 > golesEquipo2 + (NUMERO_PENALTIES_TANDA - lanzamientosEquipo2);
            ganadorEquipo2 = golesEquipo2 > golesEquipo1 + (NUMERO_PENALTIES_TANDA - lanzamientosEquipo1);

            // Hay que contemplar que la tanda puede finalizar en mitad de la ronda
            if (!ganadorEquipo1 && !ganadorEquipo2) {

                System.out.println("Lanza el penalty el equipo " + nombreEquipo2);

                // Solicitamos el lado de la parada por parte del usuario
                System.out
                        .print("A qué lado se quiere tirar para parar el penalty (1-Izquierda, 2-Centro, 3-Derecha): ");
                int ladoPorteroEquipo1 = scanner.nextInt();
                scanner.nextLine();
                // Generamos un valor aleatorio entre 1 y 3 que indique el lado al que lanza el
                // ordenador
                int ladoTiradorEquipo2 = ((int) Math.floor(Math.random() * 3)) + 1;

                // Incrementamos el número de lanzamientos del equipo 2
                lanzamientosEquipo2++;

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

                // Actualizamos las variables implicadas en la condición de control
                ganadorEquipo1 = golesEquipo1 > golesEquipo2 + (NUMERO_PENALTIES_TANDA - lanzamientosEquipo2);
                ganadorEquipo2 = golesEquipo2 > golesEquipo1 + (NUMERO_PENALTIES_TANDA - lanzamientosEquipo1);

                // Incrementamos el número de ronda
                // También implicada en la condición de control
                ronda++;
            }
        }

        // Si la tanda acaba en empate (no hay ganador) llegamos al desempate
        // Cada equipo tira un penalty:
        // Si hay ganador (alguno de los equipos falla) finaliza el desempate
        // Si no se sigue lanzando hasta que haya ganador
        if (!ganadorEquipo1 && !ganadorEquipo2) {

            // Utilizamos un booleano para comprobar si hay ganador en el desempate (inicialmente a false)
            boolean ganadorDesempate = false;

            // Contador de ronda de desempate
            int rondaDesempate = 0;

            do {

                rondaDesempate++;
                
                // Añadimos un separador en la gráfica
                graficaEquipo1 += "*";
                graficaEquipo2 += "*";
                System.out.println("RONDA DE DESEMPATE " + rondaDesempate);

                // La secuencia siguiente es la misma que para la tanda

                System.out.println("Lanza el penalty el equipo " + nombreEquipo1);

                // Solicitamos el lado del lanzamiento por parte del usuario
                System.out.print("A qué lado quiere tirar el penalty (1-Izquierda, 2-Centro, 3-Derecha): ");
                int ladoTiradorEquipo1 = scanner.nextInt();
                scanner.nextLine();
                // Generamos un valor aleatorio entre 1 y 3 que indique el lado al que se tira
                // el portero del ordenador
                int ladoPorteroEquipo2 = ((int) Math.floor(Math.random() * 3)) + 1;

                // Incrementamos el número de lanzamientos del equipo 1
                lanzamientosEquipo1++;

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
                System.out
                        .print("A qué lado se quiere tirar para parar el penalty (1-Izquierda, 2-Centro, 3-Derecha): ");
                int ladoPorteroEquipo1 = scanner.nextInt();
                scanner.nextLine();
                // Generamos un valor aleatorio entre 1 y 3 que indique el lado al que lanza el
                // ordenador
                int ladoTiradorEquipo2 = ((int) Math.floor(Math.random() * 3)) + 1;

                // Incrementamos el número de lanzamientos del equipo 2
                lanzamientosEquipo2++;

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

                // Una vez han tirado los dos equipos actualizamos la condición de control
                // Podemos utilizar los goles acumulados
                ganadorDesempate = golesEquipo1 != golesEquipo2;

            } while (!ganadorDesempate);
        }

        // Mostramos por pantalla el resultado final
        System.out.println("RESULTADO FINAL:");
        System.out.println(nombreEquipo1 + "\t" + golesEquipo1 + "\t" + graficaEquipo1);
        System.out.println(nombreEquipo2 + "\t" + golesEquipo2 + "\t" + graficaEquipo2);

        // Cerramos el escáner
        scanner.close();
    }
}
