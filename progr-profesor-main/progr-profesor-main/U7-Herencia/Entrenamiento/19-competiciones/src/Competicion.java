import java.util.ArrayList;
import java.util.List;

public abstract class Competicion {
    protected String nombre;
    protected String sede;
    protected int anio;
    private double presupuesto;
    private List<Deportista> participantes;

    public Competicion(String nombre, String sede, int anio,
            double presupuesto) {
        this.nombre = nombre;
        this.sede = sede;
        this.anio = anio;
        this.presupuesto = presupuesto;
        this.participantes = new ArrayList<>();
    }

    public Competicion(String nombre, String sede, int anio) {
        this(nombre, sede, anio, 0.0);
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getSede() {
        return this.sede;
    }

    public int getAnio() {
        return this.anio;
    }

    public double getPresupuesto() {
        return this.presupuesto;
    }

    public void inscribirDeportista(Deportista d) {
        this.participantes.add(d);
    }

    public int getNumeroParticipantes() {
        return this.participantes.size();
    }

    public String mostrarParticipantes() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Participantes de %s:%n", this.nombre));
        for (Deportista d : this.participantes) {
            sb.append(String.format("  %s%n", d));
        }
        return sb.toString();
    }

    public Deportista buscarDeportistaPorNombre(String nombre) {
        for (Deportista d : this.participantes) {
            if (d.getNombre().equals(nombre)) {
                return d;
            }
        }
        return null;
    }

    public List<Deportista> obtenerDeportistasPorNacionalidad(String nacionalidad) {
        List<Deportista> resultado = new ArrayList<>();
        for (Deportista d : this.participantes) {
            if (d.getNacionalidad().equals(nacionalidad)) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public abstract double calcularPremioTotal();

    @Override
    public String toString() {
        return String.format("%s - %s (%d)",
                this.nombre, this.sede, this.anio);
    }
}