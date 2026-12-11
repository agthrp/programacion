import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        final int PORCENTAJE_IVA = 21;

        System.out.println("FACTURACIÓN AUTOMÁTICA");

        System.out.println("Cliente:");
        String cliente = scanner.nextLine();

        System.out.println("Cantidad:");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Precio unitario:");
        double precioUnitario = scanner.nextDouble();
        scanner.nextLine();

        double precioSinIvaSinDescuento = calculaPrecioSinIVASinDescuento(cantidad, precioUnitario);
        int porcentajeDescuento = calculaPorcentajeDescuento(cantidad);
        double precioSinIVAConDescuento = calculaPrecioSinIvaConDescuento(precioSinIvaSinDescuento, porcentajeDescuento);
        double iva = calculaIVA(precioSinIVAConDescuento, PORCENTAJE_IVA);
        double precioTotal = calculaPrecioTotal(precioSinIVAConDescuento, iva);

        System.out.println("FACTURA");
        System.out.println("Cliente: " + cliente);
        System.out.println("Precio total sin IVA: " + precioSinIVAConDescuento);
        System.out.println("IVA: " + iva);
        System.out.println("Precio total con IVA: " + precioTotal);

        scanner.close();
    }

    private static double calculaPrecioSinIVASinDescuento(int cantidad, double precioUnitario) {
        return cantidad * precioUnitario;
    }

    private static int calculaPorcentajeDescuento(int cantidad) {
        int porcentajeDescuento = 0;
        
        if (cantidad >= 6 && cantidad <= 10) {
            porcentajeDescuento = 5;
        }
        else if (cantidad > 10) {
            porcentajeDescuento = 10;
        }
        else {
            // Nada
        }

        return porcentajeDescuento;
    }

    private static double calculaPrecioSinIvaConDescuento(double precioSinIvaSinDescuento, int porcentajeDescuento) { 
        return precioSinIvaSinDescuento - (precioSinIvaSinDescuento * porcentajeDescuento / 100);
    }

    private static double calculaIVA(double precioSinIvaConDescuento, int porcentajeIva) {
        return precioSinIvaConDescuento * porcentajeIva / 100;
    }

    private static double calculaPrecioTotal(double precioSinIva, double iva) {
        return precioSinIva + iva;
    }
}
