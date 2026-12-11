public class App {
    public static void main(String[] args) {

        Coche c = new Coche("Seat", "Ibiza", 180, 5);
        System.out.println(c.describir());
        System.out.println(c.abrirMaletero());

        System.out.println("---");

        Moto m = new Moto("Honda", "CBR 600", 240, false);
        System.out.println(m.describir());
        System.out.println(m.hacerCaballito());
    }
}
