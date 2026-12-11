public class App {
    public static void main(String[] args) {

        Guitarra g = new Guitarra("Stratocaster", "EEUU", 1965, 6);
        System.out.println(g.afinar());
        System.out.println(g.rasguear());

        System.out.println("---");

        Piano p = new Piano("Steinway", "Alemania", 1990, 88);
        System.out.println(p.afinar());
        System.out.println(p.tocarAcorde());

        System.out.println("---");

        Bateria b = new Bateria("Pearl", "Japón", 2005, 3);
        System.out.println(b.afinar());
        System.out.println(b.tocarRedoble());
    }
}