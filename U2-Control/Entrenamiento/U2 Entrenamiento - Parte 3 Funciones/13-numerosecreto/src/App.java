import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int secreto = generarNumeroSecreto();
        final int MAXIMO_INTENTOS = 10;
        
        int numeroIntento = 0;
        int valorIntento;
        boolean ultimoIntentoAcertado = false;

        do {
            valorIntento = leerIntento(scanner, "Adivina el número secreto (1-100)... ");
            numeroIntento++;
            ultimoIntentoAcertado = comprobarIntento(secreto, valorIntento);
            if (ultimoIntentoAcertado) {
                // Finaliza el juego
            }
            else {
                // Otro intento
                mostrarPista(secreto, valorIntento);
            }

        } while (numeroIntento <= MAXIMO_INTENTOS && !ultimoIntentoAcertado);

        mostrarResultado(numeroIntento, ultimoIntentoAcertado);

        scanner.close();
    }

    private static int generarNumeroSecreto() {
        return ((int) Math.floor(Math.random() * 100)) + 1;
    }

    private static int leerIntento(Scanner scanner, String mensaje) {
        int intento;

        do {
            intento = solicitarNumero(scanner, mensaje);
        } while (intento < 1 || intento > 100);

        return intento;
    }

    private static int solicitarNumero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        int intento = scanner.nextInt();
        scanner.nextLine();
        return intento;
    }

    private static boolean comprobarIntento(int secreto, int intento) {
        return secreto == intento;
    }

    private static void mostrarPista(int secreto, int intento) {
        if (secreto > intento) {
            System.out.println("El número secreto es mayor que " + intento);
        } else {
            System.out.println("El número secreto es menor que " + intento);
        }
    }

    private static void mostrarResultado(int intentos, boolean acertado) {
        if (acertado) {
            System.out.println("Has acertado en " + intentos + " intentos.");
        }
        else {
            System.out.println("Has agotado tus intentos sin acertar.");
        }
    }
}
