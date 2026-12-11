import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        List<Producto> catalogo = new ArrayList<>();

        catalogo.add(new Televisor("TV001", "Samsung QLED", 799.99, 55));
        catalogo.add(new Televisor("TV002", "LG OLED", 499.99, 43));
        catalogo.add(new Ordenador("OR001", "MacBook Air", 1299.99, 16, 512));
        catalogo.add(new Ordenador("OR002", "Lenovo IdeaPad", 449.99, 8, 256));
        catalogo.add(new Auricular("AU001", "Sony WH-1000XM5", 349.99, true));
        catalogo.add(new Auricular("AU002", "Sennheiser HD 400", 79.99, false));

        // Recorrido completo
        System.out.println("=== CATÁLOGO COMPLETO ===");
        for (Producto p : catalogo) {
            System.out.println(p);
        }

        // Recorrido filtrado: productos por debajo de 500€
        System.out.println("\n=== PRODUCTOS POR DEBAJO DE 500€ ===");
        for (Producto p : catalogo) {
            if (p.getPrecio() < 500) {
                System.out.println(p);
            }
        }

        // Descuento del 10% sobre cada producto
        System.out.println("\n=== APLICANDO DESCUENTO DEL 10% ===");
        for (Producto p : catalogo) {
            System.out.println(p.getNombre() + " -> " + 
                               p.aplicarDescuento(10) + "€");
        }
    }
}