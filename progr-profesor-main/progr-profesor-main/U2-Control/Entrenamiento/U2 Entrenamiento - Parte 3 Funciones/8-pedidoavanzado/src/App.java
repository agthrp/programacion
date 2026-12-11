import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("GESTIÓN DE PEDIDOS");

        System.out.print("Nombre del cliente: ");
        String nombreCliente = solicitarTexto(scanner);

        System.out.print("Edad del cliente: ");
        int edadCliente = solicitarNumeroEntero(scanner);

        System.out.print("Número de unidades del producto: ");
        int numeroProductos = solicitarNumeroEntero(scanner);

        System.out.print("Precio unitario del producto: ");
        double precioUnitario = solicitarNumeroDecimal(scanner);

        System.out.print("Tipo de envío (1: estándar, 2: exprés, 3: urgente): ");
        int tipoEnvio = solicitarNumeroEntero(scanner);

        System.out.print("Código de descuento: ");
        int cuponDescuento = solicitarNumeroEntero(scanner);

        if (!esCantidadValida(numeroProductos)) {
            System.out.println(mensajeCantidadNoValida());
        } else if (!esPrecioValido(precioUnitario)) {
            System.out.println(mensajePrecioNoValido());
        } else if (!esTipoEnvioValido(tipoEnvio)) {
            System.out.println(mensajeTipoEnvioNoValido());
        } else {
            // Éxito
            double subtotal = calcularSubtotal(numeroProductos, precioUnitario);
            double envio = calcularEnvio(tipoEnvio);

            int descuentoPorCupon = 0;
            if (esCuponValido(cuponDescuento)) {
                descuentoPorCupon = cuponDescuento;
            }

            double descuentoPorJoven = 0;
            if (edadCliente < 25) {
                descuentoPorJoven = subtotal / 100 * 5;
            }

            double total = calcularTotal(subtotal, envio, descuentoPorCupon, edadCliente);

            // Imprimir el ticket
            imprimirTicket(nombreCliente, numeroProductos, precioUnitario, subtotal, envio, descuentoPorCupon,
                    descuentoPorJoven, total);
        }

        scanner.close();
    }

    private static boolean esCantidadValida(int cantidad) {
        return cantidad > 0;
    }

    private static boolean esPrecioValido(double precio) {
        return precio >= 10 && precio <= 2000;
    }

    private static boolean esTipoEnvioValido(int tipoEnvio) {
        return tipoEnvio == 1 || tipoEnvio == 2 || tipoEnvio == 3;
    }

    private static double calcularEnvio(int tipoEnvio) {
        double envio = 0;

        if (tipoEnvio == 1) {
            envio = 5;
        } else if (tipoEnvio == 2) {
            envio = 10;
        } else if (tipoEnvio == 3) {
            envio = 20;
        } else {
            // Nunca debe darse
        }

        return envio;
    }

    private static boolean esCuponValido(int cupon) {
        return cupon % 10 == 0;
    }

    private static double calcularSubtotal(int cantidad, double precio) {
        return cantidad * precio;
    }

    private static double calcularTotal(double subtotal, double envio, int cupon, int edadCliente) {
        double descuentoJoven = calcularDescuentoJoven(edadCliente, subtotal);
        return subtotal + envio - cupon - descuentoJoven;
    }

    private static double calcularDescuentoJoven(int edadCliente, double subtotal) {
        double descuentoJoven = 0;
        if (edadCliente < 20) {
            descuentoJoven = subtotal / 100 * 5;
        }
        return descuentoJoven;
    }

    private static void imprimirTicket(String nombreCliente, int numeroProductos, double precioUnitario,
            double subtotal, double envio,
            double descuentoPorCupon, double descuentoPorJoven, double total) {
        System.out.print("Subtotal: " + subtotal);
        System.out.print("Envío: " + envio);
        System.out.println(total);

        System.out.println("--- TICKET DE PEDIDO ---");
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Cantidad: " + numeroProductos);
        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Envío: " + envio);
        System.out.println("Descuento cupón: " + descuentoPorCupon);
        System.out.println("Descuento joven: " + descuentoPorJoven);
        System.out.println("TOTAL: " + total);
    }

    private static String mensajeCantidadNoValida() {
        return "La cantidad indicada no es válida";
    }

    private static String mensajePrecioNoValido() {
        return "El precio indicado no es válido";
    }

    private static String mensajeTipoEnvioNoValido() {
        return "El tipo de envío indicado no es válido";
    }

    private static int solicitarNumeroEntero(Scanner scanner) {
        int numero = scanner.nextInt();
        scanner.nextLine();
        return numero;
    }

    private static double solicitarNumeroDecimal(Scanner scanner) {
        double numero = scanner.nextDouble();
        scanner.nextLine();
        return numero;
    }

    private static String solicitarTexto(Scanner scanner) {
        String texto = scanner.nextLine();
        return texto;
    }
}
