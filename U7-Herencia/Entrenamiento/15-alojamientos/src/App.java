import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        List<Alojamiento> alojamientos = new ArrayList<>();

        alojamientos.add(new Hotel("Hotel Palace", "Madrid", 250.00, 5));
        alojamientos.add(new Hotel("Hotel Costa", "Málaga", 89.00, 3));
        alojamientos.add(new Apartamento("Apto. Sol", "Marbella",
                120.00, 3, true));
        alojamientos.add(new Apartamento("Apto. Centro", "Sevilla",
                75.00, 2, false));
        alojamientos.add(new Camping("Camping Pinar", "Ronda",
                35.00, true));
        alojamientos.add(new Camping("Camping Mar", "Nerja",
                45.00, false));

        // Recorrido completo
        System.out.println("=== ALOJAMIENTOS DISPONIBLES ===");
        for (Alojamiento a : alojamientos) {
            System.out.println(a);
        }

        // Recorrido filtrado: alojamientos por debajo de 100€/noche
        System.out.println("\n=== ALOJAMIENTOS POR DEBAJO DE 100€/NOCHE ===");
        alojamientos.stream().filter(a -> a.getPrecioPorNoche() < 100)
                .forEach(a -> System.out.println(a));

        // Coste de 7 noches para cada alojamiento
        System.out.println("\n=== COSTE DE 7 NOCHES ===");
        for (Alojamiento a : alojamientos) {
            System.out.println(a.getNombre() + " -> " +
                    a.calcularCosteEstancia(7) + "€");
        }
    }
}