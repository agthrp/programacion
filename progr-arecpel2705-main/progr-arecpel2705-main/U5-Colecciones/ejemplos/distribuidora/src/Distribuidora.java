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
        this.conductores = conductores;
        this.productos = productos;
        this.repartosPendientes = new ArrayList<>();
        this.repartosEnTransito = new ArrayList<>();
        this.repartosRealizados = new ArrayList<>();
    }

    public void nuevoRepartoPendiente(Producto producto) {
        // Implementar
        Reparto reparto = new Reparto(producto);
        this.repartosPendientes.add(reparto);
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

    public Producto buscarProductoPorCodigo(String codigo)  {
        Producto producto = null;
        List<Producto> productosPorCodigo = this.productos.stream().filter(p -> p.getCodigo().equals(codigo)).toList();
        if (productosPorCodigo.size() > 0) {
            producto = productosPorCodigo.getFirst();
        }
        return producto;
    }
}