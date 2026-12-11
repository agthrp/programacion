public class App {
    public static void main(String[] args) {

        // Restaurante italiano
        RestauranteItaliano ri = new RestauranteItaliano("La Trattoria",
                                                          "Calle Mayor 10",
                                                          "Toscana");
        ri.añadirPlato(new Plato("Pizza Margherita", 10.50, true));
        ri.añadirPlato(new Plato("Pasta Carbonara", 12.00, false));
        ri.añadirPlato(new Plato("Tiramisú", 5.50, true));
        System.out.println(ri.mostrarCarta());
        System.out.println(ri.mostrarEspecialidad());

        System.out.println("---");

        // Restaurante japonés (constructor reducido)
        RestauranteJapones rj = new RestauranteJapones("Sakura", true);
        rj.añadirPlato(new Plato("Sushi variado", 15.00, false));
        rj.añadirPlato(new Plato("Ramen", 11.50, false));
        rj.añadirPlato(new Plato("Edamame", 4.00, true));
        System.out.println(rj.mostrarCarta());
        System.out.println(rj.mostrarBarra());
    }
}