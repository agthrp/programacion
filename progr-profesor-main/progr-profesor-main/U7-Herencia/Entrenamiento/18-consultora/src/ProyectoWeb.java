import java.util.ArrayList;
import java.util.List;

public class ProyectoWeb extends Proyecto {
    private List<String> dominios;
    private boolean requiereSSL;

    public ProyectoWeb(String codigo, String nombre, String fechaInicio,
            double presupuesto, boolean requiereSSL) {
        super(codigo, nombre, fechaInicio, presupuesto);
        this.requiereSSL = requiereSSL;
        this.dominios = new ArrayList<>();
    }

    public ProyectoWeb(String codigo, String nombre, String fechaInicio,
            boolean requiereSSL) {
        super(codigo, nombre, fechaInicio);
        this.requiereSSL = requiereSSL;
        this.dominios = new ArrayList<>();
    }

    public boolean isRequiereSSL() {
        return this.requiereSSL;
    }

    public void agregarDominio(String dominio) {
        this.dominios.add(dominio);
    }

    @Override
    public double calcularCosteTotal() {
        double coste = this.getPresupuesto();
        coste += this.dominios.size() * 500;
        if (this.requiereSSL) {
            coste += 200;
        }
        return coste;
    }

    @Override
    public String toString() {
        String ssl = this.requiereSSL ? "sí" : "no";
        return String.format("%s - Web - SSL: %s", super.toString(), ssl);
    }

    public List<String> buscarDominiosPorExtension(String extension) {
        List<String> resultado = new ArrayList<>();
        for (String dominio : this.dominios) {
            if (dominio.endsWith(extension)) {
                resultado.add(dominio);
            }
        }
        return resultado;
    }
}