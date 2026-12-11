import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /* Juego basado en la popular serie.
Rick se encuentra con un número determinado de zombies, entre 5 y 10. Para sobrevivir debe ejecutarlos enfrentándose de forma individual a cada uno de ellos sólo con un cuchillo para evitar ser mordido por un zombie. Las reglas son las siguientes:

    Rick tiene 3 vidas. Esto quiere decir que cuando sea mordido por tercera vez muere.
    Cada zombie tiene 1 vida. Esto quiere decir que muere en cuanto es acuchillado.
    El zombie que muerde a Rick permanece con vida y se repite el enfrentamiento (siempre que Rick no haya muerto).
    Rick tiene a priori un 90% de ganar un enfrentamiento, pero este porcentaje se reduce en un 5% por cada combate librado, es el efecto del cansancio.
*/

        // ponemos aqui las variables
        final int vidaInicial = 3; //las vidas iniciales
        final int probabilidadInicial = 90; // probabilidad inicial
        final int numZombieInicial = ((int) Math.floor(Math.random() * 6)) + 5; // nom zombies aleatorio de 5 a 10
        int cansancioCombate = 5;
        int numZombieRestante = numZombieInicial;
        int vidaActual = vidaInicial;
        int rondas = 1;
        int probabilidadExito = probabilidadInicial;
        int combate = 1;

        // Rick contra N zombies.
        System.out.println("Rick contra " + numZombieInicial + " zombies");

        // empezamos el bucle 
        while (numZombieRestante > 0 && vidaActual > 0) {
            // Rick tiene 3 vidas.
            System.out.println("Rick tiene " + vidaActual + " vidas");
            System.out.print("Pulse para continuar...");
            sc.nextLine();
            System.out.println("Combate Nº" + combate);

            int aleatorio = ((int) Math.floor(Math.random() * 100)) + 1;
            if (probabilidadExito >= aleatorio) {
                // gana rick
                System.out.println("Rick acuchilla al zombie");
                numZombieRestante--;
                combate++;
                probabilidadExito -= cansancioCombate;
            } else {
                //gana el zombie
                System.out.println("El zombie muerde a Rick");
                vidaActual--;
                probabilidadExito = probabilidadInicial;
            }

            if (vidaActual > 0) {
                System.out.println("Rick ha acuchillado a todos los zombies");
            } else {
                System.out.println("Rick ha sido mortalmente mordido");
            }
        }
    }
}
