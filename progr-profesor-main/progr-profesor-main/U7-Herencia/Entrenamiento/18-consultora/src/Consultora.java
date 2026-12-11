import java.util.ArrayList;
import java.util.List;

public class Consultora {
    private String nombre;
    private List<Proyecto> proyectos;

    public Consultora(String nombre) {
        this.nombre = nombre;
        this.proyectos = new ArrayList<>();
    }

    public String getNombre() {
        return this.nombre;
    }

    public void agregarProyecto(Proyecto p) {
        this.proyectos.add(p);
    }

    public String mostrarProyectos() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Proyectos de %s:%n", this.nombre));
        for (Proyecto p : this.proyectos) {
            sb.append(String.format("  %s%n", p));
        }
        return sb.toString();
    }

    public double calcularFacturacionTotal() {
        double total = 0;
        for (Proyecto p : this.proyectos) {
            total += p.calcularCosteTotal();
        }
        return total;
    }

    public Proyecto buscarProyectoPorCodigo(String codigo) {
        Proyecto resultado = null;
        for (Proyecto p : this.proyectos) {
            if (p.getCodigo().equals(codigo)) {
                resultado = p;
            }
        }
        return resultado;
    }

    public List<Proyecto> obtenerProyectosConPresupuestoSuperiorA(double cantidad) {
        List<Proyecto> resultado = new ArrayList<>();
        for (Proyecto p : this.proyectos) {
            if (p.getPresupuesto() > cantidad) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}