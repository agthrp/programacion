import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("GESTIÓN DE PEDIDOS");

        System.out.print("Nombre del cliente: ");
        String nombreCliente = scanner.nextLine();

        System.out.print("Edad del cliente: ");
        int edadCliente = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Número de unidades del producto: ");
        int numeroProductos = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Precio unitario del producto: ");
        double precioUnitario = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Tipo de envío (1: estándar, 2: exprés, 3: urgente): ");
        int tipoEnvio = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Código de descuento: ");
        int cuponDescuento = scanner.nextInt();
        scanner.nextLine();

        if (!esCantidadValida(numeroProductos)) {
            // Muestra mensaje de error
            System.out.println("ERROR: La cantidad de productos debe ser mayor que 0.");
        }   
        else if (!esPrecioValido(precioUnitario)) {
            // Muestra mensaje de error
            System.out.println("ERROR: El precio unitario debe estar entre 10 y 2000.");
        }
        else if (!esTipoEnvioValido(tipoEnvio)) {
            // Muestra mensaje de error
            System.out.println("ERROR: El tipo de envío debe ser 1, 2 o 3.");
        }
        else {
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

            // Imprime el ticket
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
        double descuentoJoven = 0;
        if (edadCliente < 25) {
            descuentoJoven = subtotal / 100 * 5;
        }

        return subtotal + envio - cupon - descuentoJoven;
    }
}
