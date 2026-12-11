import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        List<Vehiculo> flota = new ArrayList<>();

        flota.add(new Furgoneta("1234 ABC", "Mercedes", 85000, 1.5));
        flota.add(new Furgoneta("5678 DEF", "Renault", 120000, 2.0));
        flota.add(new Autobus("9012 GHI", "Volvo", 250000, 55));
        flota.add(new Autobus("3456 JKL", "MAN", 95000, 40));
        flota.add(new Camion("7890 MNO", "Scania", 400000, 6, true));
        flota.add(new Camion("2345 PQR", "DAF", 75000, 4, false));

        // Recorrido completo: Java llama al toString() correcto de cada objeto
        System.out.println("=== FLOTA COMPLETA ===");
        for (Vehiculo v : flota) {
            System.out.println(v);
        }

        // Recorrido filtrado: solo vehículos con más de 100.000 km
        System.out.println("\n=== VEHÍCULOS CON MÁS DE 100.000 KM ===");
        for (Vehiculo v : flota) {
            if (v.getKilometraje() > 100000) {
                System.out.println(v);
            }
        }
    }
}