import java.util.ArrayList;
import java.util.List;

public abstract class Clinica {
    protected String nombre;
    protected String direccion;
    protected String telefono;
    private double presupuestoAnual;
    private List<Medico> medicos;

    public Clinica(String nombre, String direccion, String telefono, double presupuestoAnual) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.presupuestoAnual = presupuestoAnual;
        List<Medico> medicos = new ArrayList<>();
    }

    public Clinica(String nombre, String direccion, String telefono) {
        this(nombre, direccion, telefono, 0);
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public double  getPresupuestoAnual() {
        return this.presupuestoAnual;
    }

    public void contratarMedico(Medico m) {
        medicos.add(m);
    }

    public String mostrarMedicos() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.nombre).append(":\n");
        for (Medico medico : medicos) {
            sb.append(medico.toString()).append(":\n");
        }
        return sb.toString();
    }
}
