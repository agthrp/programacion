import java.util.List;

public class App {
    public static void main(String[] args) {

        Liga liga = new Liga("Liga Nacional de Deportes");

        Maraton m1 = new Maraton("Maratón de Madrid", "Madrid", 2024,
                30000.00, 42.195, 360);
        m1.inscribirDeportista(new Deportista("Carlos López", "España", 28));
        m1.inscribirDeportista(new Deportista("Eliud Kipchoge", "Kenia", 39));
        m1.inscribirDeportista(new Deportista("Mo Farah", "Reino Unido", 41));
        liga.agregarCompeticion(m1);

        Maraton m2 = new Maraton("Maratón de Sevilla", "Sevilla", 2024,
                21.0975, 240);
        m2.inscribirDeportista(new Deportista("Ana García", "España", 25));
        m2.inscribirDeportista(new Deportista("Tigist Assefa", "Etiopía", 29));
        liga.agregarCompeticion(m2);

        Torneo t1 = new Torneo("Torneo de Tenis", "Barcelona", 2024,
                50000.00, "Tenis", 5);
        t1.inscribirDeportista(new Deportista("Carlos Alcaraz", "España", 21));
        t1.inscribirDeportista(new Deportista("Novak Djokovic", "Serbia", 37));
        t1.inscribirDeportista(new Deportista("Rafael Nadal", "España", 38));
        liga.agregarCompeticion(t1);

        Torneo t2 = new Torneo("Torneo de Ajedrez", "Valencia", 2024,
                "Ajedrez", 7);
        t2.inscribirDeportista(new Deportista("Magnus Carlsen", "Noruega", 33));
        t2.inscribirDeportista(new Deportista("Fabiano Caruana", "EEUU", 32));
        liga.agregarCompeticion(t2);

        Campeonato c1 = new Campeonato("Campeonato de Natación", "Málaga",
                2024, 25000.00, "Natación", true);
        c1.inscribirDeportista(new Deportista("Michael Phelps", "EEUU", 39));
        c1.inscribirDeportista(new Deportista("Katie Ledecky", "EEUU", 27));
        c1.inscribirDeportista(new Deportista("Mireia Belmonte", "España", 33));
        liga.agregarCompeticion(c1);

        Campeonato c2 = new Campeonato("Campeonato de Ciclismo", "Bilbao",
                2024, "Ciclismo", false);
        c2.inscribirDeportista(new Deportista("Tadej Pogacar", "Eslovenia", 25));
        c2.inscribirDeportista(new Deportista("Jonas Vingegaard", "Dinamarca", 27));
        liga.agregarCompeticion(c2);

        System.out.println("=== COMPETICIONES ===");
        System.out.println(liga.mostrarCompeticiones());

        System.out.println("=== PRESUPUESTO TOTAL ===");
        System.out.println(String.format("%.2f€%n",
                liga.calcularPresupuestoTotal()));

        System.out.println("=== PREMIO TOTAL DE LA LIGA ===");
        System.out.println(String.format("%.2f€%n",
                liga.calcularPremioTotalLiga()));

        System.out.println("=== BÚSQUEDA POR NOMBRE ===");
        Competicion encontrada = liga.buscarCompeticionPorNombre("Torneo de Tenis");
        if (encontrada != null) {
            System.out.println(encontrada);
        } else {
            System.out.println("Competición no encontrada.");
        }

        System.out.println("\n=== COMPETICIONES CON MÁS DE 2 PARTICIPANTES ===");
        List<Competicion> conMasParticipantes = liga.obtenerCompeticionesConMasDeNParticipantes(2);
        for (Competicion c : conMasParticipantes) {
            System.out.println(c.getNombre());
        }

        System.out.println("\n=== DEPORTISTAS ESPAÑOLES EN EL TORNEO DE TENIS ===");
        List<Deportista> españoles = t1.obtenerDeportistasPorNacionalidad("España");
        for (Deportista d : españoles) {
            System.out.println(d);
        }

        System.out.println("\n=== MÉTODOS PROPIOS ===");
        System.out.println(m1.calcularVelocidadMedia(210));
        System.out.println(t1.calcularDuracionEstimada(3));
        System.out.println(c1.obtenerCategoria());
        System.out.println(c2.obtenerCategoria());
    }
}