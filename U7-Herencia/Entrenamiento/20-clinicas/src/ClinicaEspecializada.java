import java.util.ArrayList;
import java.util.List;

public class ClinicaEspecializada extends Clinica {
    private String especialidad;
    private List<Prueba> pruebas;

    public ClinicaEspecializada(String nombre, String direccion,
            String telefono, double presupuestoAnual,
            String especialidad) {
        super(nombre, direccion, telefono, presupuestoAnual);
        this.especialidad = especialidad;
        this.pruebas = new ArrayList<>();
    }

    public ClinicaEspecializada(String nombre, String direccion,
            String telefono, String especialidad) {
        super(nombre, direccion, telefono);
        this.especialidad = especialidad;
        this.pruebas = new ArrayList<>();
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public void agregarPrueba(Prueba p) {
        this.pruebas.add(p);
    }

    @Override
    public double calcularCosteOperativo() {
        return this.getPresupuestoAnual() + (this.pruebas.size() * 10000);
    }

    @Override
    public String toString() {
        return String.format("%s - Especialidad: %s",
                super.toString(), this.especialidad);
    }

    public String mostrarPruebas() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Pruebas disponibles en %s:%n", this.nombre));
        for (Prueba p : this.pruebas) {
            sb.append(String.format("  %s%n", p));
        }
        return sb.toString();
    }

    public Prueba buscarPruebaPorNombre(String nombre) {
        Prueba encontrada = null;
        for (Prueba p : this.pruebas) {
            if (p.getNombre().equals(nombre)) {
                encontrada = p;
            }
        }
        return encontrada;
    }

    public double calcularCosteTotalPruebas() {
        double total = 0;
        for (Prueba p : this.pruebas) {
            total += p.getCoste();
        }
        return total;
    }
}