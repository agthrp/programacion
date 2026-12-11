import java.util.ArrayList;
import java.util.List;

public class Distribuidora {
    // atributos
    private List<Conductor> conductores;
    private List<Producto> productos;
    private List<Reparto> repartosPendientes;
    private List<Reparto> repartosEnTransito;
    private List<Reparto> repartosRealizados;

    // constructor
    public Distribuidora() {
        this.conductores = new ArrayList<>();
        this.productos = new ArrayList<>();
        this.repartosPendientes = new ArrayList<>();
        this.repartosEnTransito = new ArrayList<>();
        this.repartosRealizados = new ArrayList<>();
    }

    public void inicializar(List<Conductor> conductores, List<Producto> productos) {
        // Implementar
    }

    public void nuevoRepartoPendiente(Producto producto) {
        // Implementar
    }

    public void nuevoRepartoPendientePrioritario(Producto producto) {
        // Implementar
    }

    public void nuevoRepartoEnTransito(Conductor conductor, int horaPrevistaLlegada) {
        // Implementar
    }

    public void repartoFinalizado(Conductor conductor, int horaRealLlegada) {
        // Implementar
    }

    public List<Conductor> conductoresEnTransito() {
        // Implementar
        return null;
    }

    public void eliminaTodosLosRepartos() {
        // Implementar
    }

    public String info() {
        // Implementar
        return "";
    }
}