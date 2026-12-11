import java.util.ArrayList;
import java.util.List;

public abstract class Proyecto {
    private String codigo;
    private String nombre;
    private String fechaInicio;
    private double presupuesto;
    private List<Tecnologia> tecnologias;

    public Proyecto(String codigo, String nombre, String fechaInicio,
            double presupuesto) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.presupuesto = presupuesto;
        this.tecnologias = new ArrayList<>();
    }

    public Proyecto(String codigo, String nombre, String fechaInicio) {
        this(codigo, nombre, fechaInicio, 0.0);
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getFechaInicio() {
        return this.fechaInicio;
    }

    public double getPresupuesto() {
        return this.presupuesto;
    }

    public void agregarTecnologia(Tecnologia t) {
        this.tecnologias.add(t);
    }

    public String mostrarTecnologias() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Tecnologías del proyecto %s:%n", this.nombre));
        for (Tecnologia t : this.tecnologias) {
            sb.append(String.format("  %s%n", t));
        }
        return sb.toString();
    }

    public Tecnologia buscarTecnologia(String nombre) {
        Tecnologia resultado = null;
        for (Tecnologia t : this.tecnologias) {
            if (t.getNombre().equals(nombre)) {
                resultado = t;
            }
        }
        return resultado;
    }

    public abstract double calcularCosteTotal();

    @Override
    public String toString() {
        return String.format("%s - %s - %s",
                this.codigo, this.nombre, this.fechaInicio);
    }
}