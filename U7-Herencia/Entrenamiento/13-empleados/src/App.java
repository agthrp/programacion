import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        List<Empleado> plantilla = new ArrayList<>();

        plantilla.add(new Comercial(1, "Ana García", 1800.00, 5.0));
        plantilla.add(new Comercial(2, "Luis Martínez", 2100.00, 7.5));
        plantilla.add(new Tecnico(3, "María López", 2400.00, "Java"));
        plantilla.add(new Tecnico(4, "Carlos Ruiz", 1950.00, "Python"));
        plantilla.add(new Directivo(5, "Pedro Sánchez", 4500.00, "IT", 10000.00));
        plantilla.add(new Directivo(6, "Laura Fernández", 5000.00, "RRHH", 12000.00));

        // Recorrido completo
        System.out.println("=== PLANTILLA COMPLETA ===");
        plantilla.stream().forEach(e -> System.out.println(e));

        // Recorrido filtrado: empleados con salario base superior a 2.000€
        System.out.println("\n=== EMPLEADOS CON SALARIO BASE SUPERIOR A 2.000€ ===");
        plantilla.stream()
                .filter(e -> e.getSalarioBase() > 2000)
                .forEach(e -> System.out.println(e));

        // Salario anual de cada empleado
        System.out.println("\n=== SALARIO ANUAL ===");
        plantilla.stream().forEach(e -> System.out.println(e.getNombre() + " -> " + e.calcularSalarioAnual() + "€"));
    }
}