public class App {
    public static void main(String[] args) {

        Perro p = new Perro("Rex", "Canis lupus", 3, "Pastor Alemán");
        System.out.println(p.dormir());
        System.out.println(p.buscarPelota());

        System.out.println("---");

        Pajaro pj = new Pajaro("Piolín", "Serinus canaria", 1, 15.5);
        System.out.println(pj.dormir());
        System.out.println(pj.volar());

        System.out.println("---");

        Pez pz = new Pez("Nemo", "Amphiprioninae", 2, false);
        System.out.println(pz.dormir());
        System.out.println(pz.nadar());
    }
}