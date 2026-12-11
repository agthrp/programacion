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
         * 2) MAGNUM 44
         * Si Rick ha recibido dos mordeduras en un combate puede utilizar su Magnum 44
         * para ejecutar al zombie. El revólver sólo tiene una bala en el tambor, por lo
         * que sólo podrá usarla una vez, preguntando al usuario: Rick está a punto de
         * perder una vida. ¿Quieres que desenfunde y dispare?
         * 3) RICK DESANGRADO
         * Independientemente del momento en el que se encuentre, si Rick acumula 5
         * mordiscos entonces perderá una vida. Esto quiere decir que Rick no es capaz
         * de curarse los mordiscos después de cada combate.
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
        int combate = 0;

        // Contadores para el resumen final (necesarios para el resultado del juego)
        int numeroMordidasTotales = 0;

        // Ponemos aquí la pistola
        int pistola = 1;

        // Rick contra N zombies.
        System.out.println("Rick contra " + numZombieInicial + " zombies");

        // empezamos el bucle principal (el juego continúa mientras queden zombies y
        // Rick tenga vidas)
        while (numZombieRestante > 0 && vidaActual > 0) {
            combate++;
            // Reiniciamos los contadores de rondas para un nuevo combate
            cansancioCombate = 5;
            pistola = 1;
            int numeroCuchilladas = 0;
            int numeroMordidas = 0;

            System.out.println("Combate Nº" + combate);
            System.out.println("Rick tiene " + vidaActual + " vidas");
            System.out.print("Pulse para continuar...");
            sc.nextLine();

            boolean rickDesangrado = false;
            // Sigue mientras nadie llegue a 3
            while (numeroCuchilladas < 3 && numeroMordidas < 3 && !rickDesangrado) {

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
                    numeroMordidasTotales++;

                    if (numeroMordidasTotales == 5) {
                        rickDesangrado = true;
                    } else if (numeroMordidas == 2) {
                        System.out.println(
                                "Rick está a punto de perder una vida. ¿Quieres que desenfunde y dispare? (1.Si 0.No)");
                        int respuestaPistola = sc.nextInt();
                        sc.nextLine();
                        if (respuestaPistola == 1) {
                            pistola--;
                            numeroCuchilladas = 3;
                        } else {
                            System.out.println("Rick no desenfunda");
                        }
                    }
                }
            }

            if (numeroCuchilladas == 3) {
                // Gana Rick el combate
                System.out.println("Gana Rick con 3 acuchilladas");
                numZombieRestante--; // Muere un zombie
                // cansancio
                cansancioCombate--;
            } else if (numeroMordidas == 3) { // numeroMordidas == 3
                // Gana el zombie el combate: Rick pierde una vida
                System.out.println("Han ganado los zombies con 3 mordeduras");
                vidaActual--;
            } else if (rickDesangrado = true) {
                System.out.println("Rick ha muerto desangrado");
            }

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
}