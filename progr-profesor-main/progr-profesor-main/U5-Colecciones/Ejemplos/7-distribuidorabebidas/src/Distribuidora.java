import java.util.List;
import java.util.ArrayList;

public class Distribuidora {
    // Atributos
    private List<Conductor> conductores;
    private List<Producto> productos;
    private List<Reparto> repartosPendientes;
    private List<Reparto> repartosEnTransito;
    private List<Reparto> repartosRealizados;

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
        Reparto reparto = new Reparto(producto);
        this.repartosPendientes.add(reparto);
    }

    public void nuevoRepartoPendientePrioritario(Producto producto) {
        Reparto reparto = new Reparto(producto);
        this.repartosPendientes.addFirst(reparto);
    }

    public void nuevoRepartoEnTransito(Conductor conductor, int horaPrevistaLlegada) {
        // Implementar
        Reparto reparto = this.repartosPendientes.getFirst();
        this.repartosPendientes.remove(reparto);
        reparto.setConductor(conductor);
        reparto.setHoraPrevistaLlegada(horaPrevistaLlegada);
        this.repartosEnTransito.add(reparto);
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
         // Implementar
        String cadena = "";
        cadena += "Conductores:" + "\n";
        for (Conductor conductor : this.conductores) {
            cadena += conductor.info() + "\n";
        }

        cadena += "\n";
        cadena += "Productos:" + "\n";
        for (Producto producto : this.productos) {
            cadena += producto.info() + "\n";
        }

        cadena += "\n";
        cadena += "Repartos Pendientes:" + "\n";
        for (Reparto reparto : this.repartosPendientes) {
            cadena += reparto.info() + "\n";
        }

        cadena += "\n";
        cadena += "Repartos en Transito:" + "\n";
        for (Reparto reparto : this.repartosEnTransito) {
            cadena += reparto.info() + "\n";
        }

        cadena += "\n";
        cadena += "Repartos Realizado:";
        for (Reparto reparto : this.repartosRealizados) {
            cadena += "\n" + reparto.info();
        }

        return cadena;
    }
}
