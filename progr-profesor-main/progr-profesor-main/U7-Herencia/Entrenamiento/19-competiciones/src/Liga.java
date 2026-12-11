import java.util.ArrayList;
import java.util.List;

public class Liga {
    private String nombre;
    private List<Competicion> competiciones;

    public Liga(String nombre) {
        this.nombre = nombre;
        this.competiciones = new ArrayList<>();
    }

    public String getNombre() {
        return this.nombre;
    }

    public void agregarCompeticion(Competicion c) {
        this.competiciones.add(c);
    }

    public String mostrarCompeticiones() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Competiciones de la liga %s:%n", this.nombre));
        for (Competicion c : this.competiciones) {
            sb.append(String.format("  %s%n", c));
        }
        return sb.toString();
    }

    public double calcularPresupuestoTotal() {
        double total = 0;
        for (Competicion c : this.competiciones) {
            total += c.getPresupuesto();
        }
        return total;
    }

    public double calcularPremioTotalLiga() {
        double total = 0;
        for (Competicion c : this.competiciones) {
            total += c.calcularPremioTotal();
        }
        return total;
    }

    public Competicion buscarCompeticionPorNombre(String nombre) {
        Competicion resultado = null;
        for (Competicion c : this.competiciones) {
            if (c.getNombre().equals(nombre)) {
                resultado = c;
                break;
            }
        }
        return resultado;
    }

    public List<Competicion> obtenerCompeticionesConMasDeNParticipantes(int n) {
        List<Competicion> resultado = new ArrayList<>();
        for (Competicion c : this.competiciones) {
            if (c.getNumeroParticipantes() > n) {
                resultado.add(c);
            }
        }
        return resultado;
    }
}