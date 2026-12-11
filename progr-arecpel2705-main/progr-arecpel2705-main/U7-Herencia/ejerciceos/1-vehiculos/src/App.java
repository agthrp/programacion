public class App {
    public static void main(String[] args) throws Exception {
        Moto moto = new Moto("queso", "tostada", 120, false);
        Coche coche = new Coche("BMW", "4k", 120, 4);

        System.out.println(coche.describir());
        System.out.println(coche.abrirMaletero());
        System.out.println(moto.describir());
        System.out.println( moto.hacerCaballito());
    }
}
