import java.util.ArrayList;
import java.util.List;

public abstract class Clinica {
    protected String nombre;
    protected String direccion;
    protected String telefono;
    private double presupuestoAnual;
    private List<Medico> medicos;

    public Clinica(String nombre, String direccion, String telefono,
            double presupuestoAnual) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.presupuestoAnual = presupuestoAnual;
        this.medicos = new ArrayList<>();
    }

    public Clinica(String nombre, String direccion, String telefono) {
        this(nombre, direccion, telefono, 0.0);
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public double getPresupuestoAnual() {
        return this.presupuestoAnual;
    }

    public void contratarMedico(Medico m) {
        this.medicos.add(m);
    }

    public String mostrarMedicos() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Médicos de %s:%n", this.nombre));
        for (Medico m : this.medicos) {
            sb.append(String.format("  %s%n", m));
        }
        return sb.toString();
    }

    public Medico buscarMedicoPorEspecialidad(String especialidad) {
        Medico encontrado = null;
        for (Medico m : this.medicos) {
            if (m.getEspecialidad().equals(especialidad)) {
                encontrado = m;
            }
        }
        return encontrado;
    }

    public abstract double calcularCosteOperativo();

    @Override
    public String toString() {
        return String.format("%s - %s - %s",
                this.nombre, this.direccion, this.telefono);
    }
}