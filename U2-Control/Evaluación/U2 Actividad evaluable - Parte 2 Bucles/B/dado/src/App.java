import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        // Acumular el número de tiradas y las rachas
        int numeroTiradas = 0;
        int rachaPares = 0;
        int rachaImpares = 0;

        System.out.println("INICIO");

        // Condición de continuación del juego
        boolean sigueTirando = rachaPares < 3 && rachaImpares < 3;

        while (sigueTirando) {
            // Simular la tirada del dado
            int tirada = ((int) Math.floor(Math.random() * 6)) + 1;

            // Acumular resultados y mensaje
            String mensaje = "Tiro el dado y obtengo un " + tirada + ".";
            numeroTiradas++;

            if (tirada % 2 == 0) {
                // Es par
                // Incremento racha de pares y reseteo racha de impares
                rachaPares++;
                rachaImpares = 0;
                mensaje += " Racha pares " + rachaPares + ".";
            } else {
                // Es impar
                // Incremento racha de impares y reseteo racha de pares
                rachaImpares++;
                rachaPares = 0;
                mensaje += " Racha impares " + rachaImpares + ".";
            }

            if (rachaPares == 3 || rachaImpares == 3) {
                // Racha completa alcanzada
                mensaje += " Racha completa alcanzada en " + numeroTiradas + " tiradas.";
                System.out.println(mensaje);
            } else {
                // Continuar tirando
                mensaje += " Pulse para continuar...";
                System.out.print(mensaje);
                scanner.nextLine();
            }

            // Actualizar condición de continuación del juego
            sigueTirando = rachaPares < 3 && rachaImpares < 3;
        }

        System.out.println("FIN");

        scanner.close();
    }
}
