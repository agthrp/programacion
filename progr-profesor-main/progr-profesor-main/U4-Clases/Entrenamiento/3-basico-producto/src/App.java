public class App {
    public static void main(String[] args) throws Exception {
        Producto p1 = new Producto("Libro", 12.5, 10);
        Producto p2 = new Producto("Cuaderno", 2.0, 50);
        System.out.println(p1.info());
        System.out.println(p2.info());
        p1.vender(2);
        p2.reponer(10);
        p1.actualizarPrecio(13.0);
        System.out.println(p1.info());

        // Nuevas formas de crear objetos (paso a paso)

        // En dos pasos (declaración y creación)
        Producto p3;
        p3 = new Producto("Estuche", 5.0, 20);
        System.out.println(p3.info());

        // En dos pasos (declaración y creación) con inicialización previa a null
        Producto p4 = null;
        p4 = new Producto("Mochila", 25.0, 5);
        System.out.println(p4.info());

        Producto p5 = null;
        // Decomenta la línea y comprueba qué ocurre ¿Es razonable intentar acceder a
        // un objeto a través de una referencia nula (no apunta a nada)?
        // System.out.println(p5.info());
    }
}
