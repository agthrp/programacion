import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Cadenas para acumular los platos pedidos
        String primerosPlatos = "";
        String segundosPlatos = "";
        String postres = "";

        // Total acumulado
        double total = 0.0;

        // Código del plato seleccionado
        int codigo;

        do {
            muestraMenu();
            codigo = solicitaEntero(scanner, "Selecciona un plato (0 para terminar): ");

            if (esCodigoValido(codigo)) {
                int cantidad = solicitaEntero(scanner, "Cantidad: ");
                if (esCantidadValida(cantidad)) {
                    // Nombre y precio del plato
                    String nombrePlato = dameNombrePlato(codigo);
                    double precioPlato = damePrecio(codigo);

                    // Crea la línea para el ticket y la acumula donde corresponda
                    String linea = creaNuevaLinea(nombrePlato, precioPlato, cantidad);
                    if (esPrimerPlato(codigo)) {
                        primerosPlatos += linea;
                    } else if (esSegundoPlato(codigo)) {
                        segundosPlatos += linea;
                    } else {
                        postres += linea;
                    }

                    // Acumulamos el total
                    total += precioPlato * cantidad;
                } else {
                    // Cantidad no válida
                    mensajeError("Cantidad no válida. Inténtalo de nuevo.");
                }
            } else if (codigo == 0) {
                // Fin de la orden
                mensajeFin("Finalizando la orden...");
            } else {
                // Código no válido
                mensajeError("Código no válido. Inténtalo de nuevo.");
            }
        } while (codigo != 0);

        double descuento = calculaDescuento(total);
        double totalFinal = total - descuento;

        imprimeComanda(primerosPlatos, segundosPlatos, postres, total, descuento, totalFinal);

        scanner.close();
    }

    // ---------------- FUNCIONES A IMPLEMENTAR ----------------

    private static int solicitaEntero(Scanner scanner, String mensaje) {
        // TODO: implementar
        return 0;
    }

    private static void muestraMenu() {
        // TODO: implementar
    }

    private static boolean esCodigoValido(int codigo) {
        // TODO: implementar
        return false;
    }

    private static boolean esCantidadValida(int cantidad) {
        // TODO: implementar
        return false;
    }

    private static String dameNombrePlato(int codigo) {
        // TODO: implementar
        return "";
    }

    private static double damePrecio(int codigo) {
        // TODO: implementar
        return 0.0;
    }

    private static String creaNuevaLinea(String nombrePlato, double precioPlato, int cantidad) {
        // TODO: implementar
        return "";
    }

    private static boolean esPrimerPlato(int codigo) {
        // TODO: implementar
        return false;
    }

    private static boolean esSegundoPlato(int codigo) {
        // TODO: implementar
        return false;
    }

    private static double calculaDescuento(double total) {
        // TODO: implementar
        return 0.0;
    }

    private static void imprimeComanda(String primeros, String segundos, String postres,
            double total, double descuento, double totalFinal) {
        // TODO: implementar
    }

    private static void mensajeFin(String mensaje) {
        // TODO: implementar
    }

    private static void mensajeError(String mensaje) {
        // TODO: implementar
    }
}
