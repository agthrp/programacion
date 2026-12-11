import java.util.ArrayList;
import java.util.List;

public class ProyectoMovil extends Proyecto {
    private List<String> plataformas;
    private boolean requiereBackend;

    public ProyectoMovil(String codigo, String nombre, String fechaInicio,
            double presupuesto, boolean requiereBackend) {
        super(codigo, nombre, fechaInicio, presupuesto);
        this.requiereBackend = requiereBackend;
        this.plataformas = new ArrayList<>();
    }

    public ProyectoMovil(String codigo, String nombre, String fechaInicio,
            boolean requiereBackend) {
        super(codigo, nombre, fechaInicio);
        this.requiereBackend = requiereBackend;
        this.plataformas = new ArrayList<>();
    }

    public boolean isRequiereBackend() {
        return this.requiereBackend;
    }

    public void agregarPlataforma(String plataforma) {
        this.plataformas.add(plataforma);
    }

    public int obtenerNumeroPlataformas() {
        return this.plataformas.size();
    }

    @Override
    public double calcularCosteTotal() {
        double coste = this.getPresupuesto();
        coste += this.plataformas.size() * 1000;
        if (this.requiereBackend) {
            coste += 3000;
        }
        return coste;
    }

    @Override
    public String toString() {
        String backend = this.requiereBackend ? "sí" : "no";
        return String.format("%s - Móvil - Backend: %s",
                super.toString(), backend);
    }
}