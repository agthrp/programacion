import java.util.ArrayList;
import java.util.List;

public class Flota {
    private String nombre;
    private String aerolinea;
    private List<Aeronave> aeronaves;

    public Flota(String nombre, String aerolinea) {
        this.nombre = nombre;
        this.aerolinea = aerolinea;
        this.aeronaves = new ArrayList<>();
    }

    public Flota(String nombre) {
        this(nombre, "Sin aerolínea");
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getAerolinea() {
        return this.aerolinea;
    }

    public void agregarAeronave(Aeronave a) {
        this.aeronaves.add(a);
    }

    public String mostrarFlota() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Flota %s (%s):%n", this.nombre, this.aerolinea));
        for (Aeronave a : this.aeronaves) {
            sb.append(String.format("  %s%n", a));
        }
        return sb.toString();
    }

    public double calcularAutonomiaMedia() {
        double total = 0;
        for (Aeronave a : this.aeronaves) {
            total += a.calcularAutonomia();
        }
        return total / this.aeronaves.size();
    }

    public String mostrarAutonomiaPorAeronave() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Autonomía por aeronave de la flota %s:%n",
                this.nombre));
        for (Aeronave a : this.aeronaves) {
            sb.append(String.format("  %s -> %d km%n",
                    a.getMatricula(), a.calcularAutonomia()));
        }
        return sb.toString();
    }
}