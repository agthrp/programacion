public class App {
    public static void main(String[] args) throws Exception {
        Perro perro = new Perro("Dari", "Perro", 7, "canoche");
        Pajaro pajaro = new Pajaro("Deivi", "Colibri", 4, 120);
        Pez pez = new Pez("Tontin", "Sardina", 4, false);

        System.out.println(perro.dormir());
        System.out.println(pajaro.dormir());
        System.out.println(pez.dormir());
    }
}
