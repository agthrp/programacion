public class App {
    public static void main(String[] args) {

        Museo museo = new Museo("Museo Nacional", "Madrid");

        museo.agregarObra(new Pintura("La Gioconda", "Leonardo da Vinci",
                1503, 800000000.00, "Óleo", "77x53 cm"));
        museo.agregarObra(new Pintura("Starry Night", "Van Gogh",
                1889, "Óleo", "74x92 cm"));
        museo.agregarObra(new Escultura("El pensador", "Rodin",
                1904, 5000000.00, "Bronce", 680.0));
        museo.agregarObra(new Escultura("Venus de Milo", "Desconocido",
                -100, "Mármol", 900.0));
        museo.agregarObra(new Fotografia("Migrant Mother", "Dorothea Lange",
                1936, 250000.00, 10));
        museo.agregarObra(new Fotografia("Afghan Girl", "Steve McCurry",
                1984, 50));

        System.out.println("=== COLECCIÓN COMPLETA ===");
        System.out.println(museo.mostrarColeccion());

        System.out.println("=== COSTE TOTAL DEL SEGURO ===");
        System.out.println(String.format("%.2f€%n", museo.calcularSeguroTotal()));

        System.out.println("=== SEGURO POR OBRA ===");
        System.out.println(museo.mostrarSeguroPorObra());

        System.out.println("=== MÉTODOS PROPIOS ===");
        Pintura p = new Pintura("Las Meninas", "Velázquez", 1656,
                150000000.00, "Óleo", "318x276 cm");
        System.out.println(p.restaurar());

        Escultura e = new Escultura("David", "Miguel Ángel", 1504,
                200000000.00, "Mármol", 5660.0);
        System.out.println(String.format("Coste transporte David: %.2f€",
                e.calcularCosteTransporte()));

        Fotografia f = new Fotografia("Lunch atop a Skyscraper",
                "Charles Ebbets", 1932, 150000.00, 25);
        System.out.println(f.imprimirCopia());
    }
}