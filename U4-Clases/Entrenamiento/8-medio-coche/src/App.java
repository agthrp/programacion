public class App {
    public static void main(String[] args) throws Exception {
        Coche coche1 = new Coche("Renault", "Megane");
        coche1.repostar(200);
        System.out.println(coche1.mostrarEstado());
        coche1.recorrer(70);
        System.out.println(coche1.mostrarEstado());
    }
}
