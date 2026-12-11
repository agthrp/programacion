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
        System.out.println(mensaje);
        int numeroEntero = scanner.nextInt();
        scanner.nextLine();
        return numeroEntero;
    }

    private static void muestraMenu() {
        System.out.println("Primeros platos");
        System.out.println("1. Salmorejo (5€)");
        System.out.println("2. Sopa picadillo (4€)");
        System.out.println("3. Ensalada de atún (4.5€)");
        System.out.println("Segundos platos");
        System.out.println("4. Paella (6€)");
        System.out.println("5. Salmón (8€)");
        System.out.println("6. Codillo al horno (9€)");
        System.out.println("7. Lentejas (5€)");
        System.out.println("Postres");
        System.out.println("8. Fruta (1.5€)");
        System.out.println("9. Café (1.25€)");
        System.out.println("10. Helado (2€)");
    }

    private static boolean esCodigoValido(int codigo) {
        return codigo >= 1 && codigo <= 10;
    }

    private static boolean esCantidadValida(int cantidad) {
        return cantidad >= 1 && cantidad <= 10;
    }

    private static String dameNombrePlato(int codigo) {
        String nombrePlato;
        switch (codigo) {
            case 1:
                nombrePlato = "Salmorejo";
                break;
            case 2:
                nombrePlato = "Sopa picadillo";
                break;
            case 3:
                nombrePlato = "Ensalada de atún";
                break;
            case 4:
                nombrePlato = "Paella";
                break;
            case 5:
                nombrePlato = "Salmón";
                break;
            case 6:
                nombrePlato = "Codillo al horno";
                break;
            case 7:
                nombrePlato = "Lentejas";
                break;
            case 8:
                nombrePlato = "Fruta";
                break;
            case 9:
                nombrePlato = "Café";
                break;
            case 10:
                nombrePlato = "Helado";
                break;
            default:
                // Nunca debe darse
                nombrePlato = "";
                break;
        }
        return nombrePlato;
    }

    private static double damePrecio(int codigo) {
        double precioPlato = 0;
        switch (codigo) {
            case 1:
                precioPlato = 5;
                break;
            case 2:
                precioPlato = 4;
                break;
            case 3:
                precioPlato = 4.5;
                break;
            case 4:
                precioPlato = 6;
                break;
            case 5:
                precioPlato = 8;
                break;
            case 6:
                precioPlato = 9;
                break;
            case 7:
                precioPlato = 5;
                break;
            case 8:
                precioPlato = 1.5;
                break;
            case 9:
                precioPlato = 1.25;
                break;
            case 10:
                precioPlato = 2;
                break;
        }
        return precioPlato;
    }

    private static String creaNuevaLinea(String nombrePlato, double precioPlato, int cantidad) {
        return nombrePlato + " x " + cantidad + " = " + precioPlato * cantidad + "€\n";
    }

    private static boolean esPrimerPlato(int codigo) {
        return codigo >= 1 && codigo <= 3;
    }

    private static boolean esSegundoPlato(int codigo) {
        return codigo >= 4 && codigo <= 7;
    }

    private static double calculaDescuento(double total) {
        double descuento = 0;

        if (total >= 20 && total < 30) {
            descuento = 2;
        } else if (total >= 30 && total < 50) {
            descuento = 3;
        } else if (total >= 50) {
            descuento = 5;
        }

        return descuento;
    }

    private static void imprimeComanda(String primeros, String segundos, String postres,
            double total, double descuento, double totalFinal) {
        System.out.println("----------");
        if (!primeros.equals("")) {
            System.out.println("PRIMEROS PLATOS");
            System.out.println(primeros);
        }
        if (!segundos.equals("")) {
            System.out.println("SEGUNDOS PLATOS");
            System.out.println(segundos);
        }
        if (!postres.equals("")) {
            System.out.println("POSTRES");
            System.out.println(postres);
        }
        System.out.println("TOTAL: " + total + "€");
        System.out.println("DESCUENTO: " + descuento + "€");
        System.out.println("TOTAL A PAGAR: " + totalFinal + "€");
        System.out.println("----------");
    }

    private static void mensajeFin(String mensaje) {
        System.out.println(mensaje);
    }

    private static void mensajeError(String mensaje) {
        System.out.println("ERROR: " + mensaje);
    }
}
