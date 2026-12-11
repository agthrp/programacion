import java.util.ArrayList;
import java.util.List;

public class GrupoClinicas {
    private String nombre;
    private List<Clinica> clinicas;

    public GrupoClinicas(String nombre) {
        this.nombre = nombre;
        this.clinicas = new ArrayList<>();
    }

    public String getNombre() {
        return this.nombre;
    }

    public void agregarClinica(Clinica c) {
        this.clinicas.add(c);
    }

    public String mostrarClinicas() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Clínicas del grupo %s:%n", this.nombre));
        for (Clinica c : this.clinicas) {
            sb.append(String.format("  %s%n", c));
        }
        return sb.toString();
    }

    public double calcularCosteOperativoTotal() {
        double total = 0;
        for (Clinica c : this.clinicas) {
            total += c.calcularCosteOperativo();
        }
        return total;
    }

    public Clinica buscarClinicaPorNombre(String nombre) {
        Clinica encontrada = null;
        for (Clinica c : this.clinicas) {
            if (c.getNombre().equals(nombre)) {
                encontrada = c;
            }
        }
        return encontrada;
    }

    public List<Clinica> obtenerClinicasConPresupuestoSuperiorA(double cantidad) {
        List<Clinica> resultado = new ArrayList<>();
        for (Clinica c : this.clinicas) {
            if (c.getPresupuestoAnual() > cantidad) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public String mostrarResumenEspecializadas() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Resumen de clínicas especializadas del grupo %s:%n",
                this.nombre));
        for (Clinica c : this.clinicas) {
            if (c instanceof ClinicaEspecializada) {
                ClinicaEspecializada ce = (ClinicaEspecializada) c;
                sb.append(String.format("  %s - Especialidad: %s - Coste pruebas: %.2f€%n",
                        ce.getNombre(), ce.getEspecialidad(),
                        ce.calcularCosteTotalPruebas()));
            }
        }
        return sb.toString();
    }
}