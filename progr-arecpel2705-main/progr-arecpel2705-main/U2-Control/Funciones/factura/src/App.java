// Implementa un programa que genere una factura para un cliente. Del cliente debemos conocer su nombre,
// la cantidad de productos que ha comprado (siempre será el mismo producto) y el precio unitario sin
// IVA de cada producto (puede ser decimal).
// La factura constará de los siguientes conceptos:
// - Precio total sin IVA (con un posible descuento aplicado)
// - IVA
// - Precio total con IVA
// Siempre se aplicará un IVA del 21%.
// Si el número de productos está entre 1 y 5 no se aplica descuento.
// Si el número de productos está entre 6 y 10 se aplica un descuento del 5%.
// Si el número de productos es mayor que 10 se aplica un descuento del 10%.
// Implementa y usa las siguientes funciones
// Cálculo del precio sin iva y sin descuento (cantidad, precioUnitario)
// Cálculo del porcentaje de descuento (cantidad)
// Cálculo del precio sin iva y con descuento (precioSinIVASinDescuento, porcentajeDescuento)
// Cálculo del iva (pecioSinIvaConDescuento, precioIVA)
// Cálculo del precio total (precioConDescuento, iva)

// double calculaDescuento()
// double calculaPrecioFinal()

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca su nombre");
        String nombre = sc.nextLine();

        System.out.println("Introduzca la cantidad de productos que ha comprado");
        int cantidad = sc.nextInt();
        sc.nextLine();

        System.out.println("Introduzca el precio unitario sin iva");
        double precioUnitario = sc.nextDouble();
        sc.nextLine();

        double pecioSinIVASinDescuento = cantidad * precioUnitario;
        double descuento = calculaDescuento(cantidad);
        double precioSinIvConDescuento = precioSinIvaConDescuento - descuento;
        double iva = Porcentaje_Iva(cantidad) / 100 * precioSinIvaConDescuento;
        double precioTotal = calculaPrecioFinal(precioSinIvaConDescuento, iva);

        sc.close();
    }

    private static double calculaDescuento(int cantidad) {
        int descuentos = 0;
        if (cantidad >= 1 && cantidad <= 5){
            descuentos = 0;
        } else if (cantidad >= 6 && cantidad <= 10) {
            descuentos = 5;
        } else {
            descuentos = 10;
        }

        return calculaDescuento(cantidad);
    }

    private static double precioSinIVASinDescuento(int cantidad, double precioUnitario) {
        double precioSinINSSinDescuento = cantidad * precioUnitario;
        return precioSinINSSinDescuento;
    }

    private static double Porcentaje_Iva(int porcentaje) {
        int porcentaje = 21;
        return Porcentaje_Iva(porcentaje);
    }
    
    private static double calculaPrecioFinal(double precioConDescuento, double iva) {
        double calculaPrecioFinal = precioConDescuento * iva;
        return calculaPrecioFinal;
    }

    private static double precioSinIvaConDescuento(double precioSinINSSinDescuento, double descuento) {
        double precioSinIvaConDescuento = precioSinINSSinDescuento + descuento;
        return precioSinIvaConDescuento(precioSinINSSinDescuento, precioSinIvaConDescuento);
    }
}
