import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        List<Mascota> mascotas = new ArrayList<>();

        mascotas.add(new Perro("Rex", "Canis lupus", 3, "Pastor Alemán"));
        mascotas.add(new Perro("Toby", "Canis lupus", 7, "Golden Retriever"));
        mascotas.add(new Gato("Misi", "Felis catus", 2, true));
        mascotas.add(new Gato("Garfield", "Felis catus", 6, false));
        mascotas.add(new Ave("Piolín", "Serinus canaria", 1, 15.5, true));
        mascotas.add(new Ave("Kiwi", "Apteryx", 4, 30.0, false));

        // Recorrido completo
        System.out.println("=== MASCOTAS REGISTRADAS ===");
        for (Mascota m : mascotas) {
            System.out.println(m);
        }

        // Recorrido filtrado: mascotas con menos de 5 años
        System.out.println("\n=== MASCOTAS CON MENOS DE 5 AÑOS ===");
        for (Mascota m : mascotas) {
            if (m.getEdad() < 5) {
                System.out.println(m);
            }
        }

        // Descripción detallada de cada mascota
        System.out.println("\n=== DESCRIPCIÓN DETALLADA ===");
        mascotas.stream().forEach(m -> System.out.println(m.describir()));
    }
}