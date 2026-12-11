import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        final int NUMERO_VIDAS_INICIALES_RICK = 3;
        final int PROBABILIDAD_EXITO_INICIAL_RICK = 90;
        final int NUMERO_ZOMBIES_INICIALES = ((int) Math.floor(Math.random() * 6)) + 5;
        final int CANSANCIO_COMBATE_RICK = 5;

        int numeroVidasRestantesRick = NUMERO_VIDAS_INICIALES_RICK;
        int numeroZombiesRestantes = NUMERO_ZOMBIES_INICIALES;
        int probabilidadExitoRickActual = PROBABILIDAD_EXITO_INICIAL_RICK;

        int combate = 1;

        System.out.println("Rick contra " + NUMERO_ZOMBIES_INICIALES + " zombies.");

        boolean enCombate = numeroVidasRestantesRick > 0 && numeroZombiesRestantes > 0;

        do {
            System.out.println("Rick tiene " + numeroVidasRestantesRick + " vidas.");
            System.out.print("Pulse para continuar...");
            scanner.nextLine();
            
            System.out.println("COMBATE Nº" + combate);

            int aleatorio = ((int) Math.floor(Math.random() * 100)) + 1;
            if (probabilidadExitoRickActual >= aleatorio) {
                // Gana Rick
                System.out.println("Rick acuchilla al zombie.");
                numeroZombiesRestantes--;
                combate++;
                probabilidadExitoRickActual -= CANSANCIO_COMBATE_RICK;
            } else {
                // Gana el zombie
                System.out.println("El zombie muerde a Rick.");
                numeroVidasRestantesRick--;
                probabilidadExitoRickActual = PROBABILIDAD_EXITO_INICIAL_RICK;
            }

            enCombate = numeroVidasRestantesRick > 0 && numeroZombiesRestantes > 0;

        } while (enCombate);
        
        if (numeroZombiesRestantes == 0) {
            // Ha ganado Rick
            System.out.println("Rick ha acuchillado a todos los zombies.");
        } else {
            // Han ganado los zombies
            System.out.println("Rick ha sido mortalmente mordido.");
        }

        scanner.close();
    }
}
