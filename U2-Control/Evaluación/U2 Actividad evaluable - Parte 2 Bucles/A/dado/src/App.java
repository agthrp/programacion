import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        // Acumular el número de tiradas y las rachas
        int numeroTiradas = 0;
        int rachaMayores = 0;
        int rachaMenores = 0;

        System.out.println("INICIO");

        // Condición de continuación del juego
        boolean sigueTirando = rachaMayores < 3 && rachaMenores < 3;

        while (sigueTirando) {
            // Simular la tirada del dado
            int tirada = ((int) Math.floor(Math.random() * 6)) + 1;

            // Acumular resultados y mensaje
            String mensaje = "Tiro el dado y obtengo un " + tirada + ".";
            numeroTiradas++;

            if (tirada > 3) {
                // Mayores
                // Incremento racha de mayores y reseteo racha de menores
                rachaMayores++;
                rachaMenores = 0;
                mensaje += " Racha mayores " + rachaMayores + ".";
            } else {
                // Es menor
                // Incremento racha de menores y reseteo racha de mayores
                rachaMenores++;
                rachaMayores = 0;
                mensaje += " Racha menores " + rachaMenores + ".";
            }

            if (rachaMayores == 3 || rachaMenores == 3) {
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
            sigueTirando = rachaMayores < 3 && rachaMenores < 3;
        }

        System.out.println("FIN");

        scanner.close();
    }
}
