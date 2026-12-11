import java.util.ArrayList;
import java.util.List;

public class Distribuidora {
    private List<Conductor> conductores;
    private List<Producto> productos;
    private List<Reparto> repartosPendientes;
    private List<Reparto> repartosEnTransito;
    private List<Reparto> repartosFinalizados;

    public Distribuidora() {
        this.conductores = new ArrayList<>();
        this.productos = new ArrayList<>();
        this.repartosPendientes = new ArrayList<>();
        this.repartosEnTransito = new ArrayList<>();
        this.repartosFinalizados = new ArrayList<>();
    }

    public void reinicia() {
        this.repartosPendientes.clear();
        this.repartosEnTransito.clear();
        this.repartosFinalizados.clear();
        this.conductores.clear();
        this.productos.clear();
    }

    public void añadeConductor(int codigo, String nombre) {
        Conductor conductor = new Conductor(codigo, nombre);
        this.conductores.add(conductor);
    }

    public void añadeProducto(String codigo, String descripcion, double coste, double precio) {
        Producto producto = new Producto(codigo, descripcion, coste, precio);
        this.productos.add(producto);
    }

    public boolean existenRepartosPendientes() {
        return this.repartosPendientes.size() > 0;
    }

    public boolean existenRepartosEnTransito() {
        return this.repartosEnTransito.size() > 0;
    }

    public boolean existeProducto(String codigoProducto) {
        List<Producto> listaFiltrada = this.productos.stream().filter(p -> p.getCodigo().equals(codigoProducto))
                .toList();
        return listaFiltrada.size() == 1;
    }

    public Producto buscaProducto(String codigoProducto) {
        List<Producto> listaFiltrada = this.productos.stream().filter(p -> p.getCodigo().equals(codigoProducto))
                .toList();
        return listaFiltrada.getFirst();
    }

    public boolean existeConductor(int codigoConductor) {
        List<Conductor> listaFiltrada = this.conductores.stream().filter(c -> c.getCodigo() == codigoConductor && c.getActivo())
                .toList();
        return listaFiltrada.size() == 1;
    }

    public Conductor buscaConductor(int codigoConductor) {
        List<Conductor> listaFiltrada = this.conductores.stream().filter(c -> c.getCodigo() == codigoConductor)
                .toList();
        return listaFiltrada.getFirst();
    }

    public boolean conductorLibre(int codigoConductor) {
        List<Reparto> listaFiltrada = this.repartosEnTransito.stream()
                .filter(r -> r.getConductor().getCodigo() == codigoConductor).toList();
        return listaFiltrada.size() == 0;
    }

    public boolean existeRepartoEnTransito(int codigoReparto) {
        List<Reparto> listaFiltrada = this.repartosEnTransito.stream().filter(r -> r.getCodigo() == codigoReparto)
                .toList();
        return listaFiltrada.size() == 1;
    }

    public Reparto buscaRepartoEnTransito(int codigoReparto) {
        List<Reparto> listaFiltrada = this.repartosEnTransito.stream().filter(r -> r.getCodigo() == codigoReparto)
                .toList();
        return listaFiltrada.getFirst();
    }

    public void altaReparto(String codigoProducto, int horaPrevistaLlegada) {
        Producto producto = buscaProducto(codigoProducto);
        Reparto reparto = new Reparto(producto, horaPrevistaLlegada);
        this.repartosPendientes.add(reparto);
    }

    public void altaRepartoPrioritario(String codigoProducto, int horaPrevistaLlegada) {
        // Se puede hacer encapsulando la lógica siguiente en un método privado
        // y llamando a ese método desde este método y el anterior con un parámetro
        // booleano
        // por ejemplo esPrioritario
        Producto producto = buscaProducto(codigoProducto);
        Reparto reparto = new Reparto(producto, horaPrevistaLlegada);
        this.repartosPendientes.addFirst(reparto);
    }

    public void muevePrimerRepartoAEnTransito(int codigoConductor) {
        Reparto reparto = this.repartosPendientes.getFirst();
        this.repartosPendientes.remove(reparto);

        Conductor conductor = buscaConductor(codigoConductor);
        reparto.setConductor(conductor);

        this.repartosEnTransito.add(reparto);
    }

    public void mueveRepartoAFinalizado(int codigoReparto, int horaRealLlegada) {
        Reparto reparto = buscaRepartoEnTransito(codigoReparto);
        this.repartosEnTransito.remove(reparto);
        reparto.setHoraRealLlegada(horaRealLlegada);
        this.repartosFinalizados.add(reparto);
    }

    public void inactivaPorBuenRedimiento() {
        for (Conductor conductor : conductores) {
            List<Reparto> listaFiltrada = this.repartosFinalizados.stream().filter(r -> r.getConductor() == conductor)
                    .toList();
            if (listaFiltrada.size() >= 3) {
                conductor.setActivo(false);
            }
        }
    }

    public String toString() {
        String info = "";

        if (this.conductores.size() > 0) {
            info += "CONDUCTORES:\n";
            for (Conductor conductor : this.conductores) {
                info += conductor.toString() + "\n";
            }
        } else {
            info += "No hay ningún conductor en el sistema.";
        }

        info += "\n";

        if (this.productos.size() > 0) {
            info += "PRODUCTOS:\n";
            for (Producto producto : this.productos) {
                info += producto.toString() + "\n";
            }
        } else {
            info += "No hay ningún producto en el sistema.";
        }

        info += "\n";

        if (this.repartosPendientes.size() > 0) {
            info += "REPARTOS PENDIENTES:\n";
            for (Reparto reparto : this.repartosPendientes) {
                info += reparto.toString() + "\n";
            }
        } else {
            info += "No hay ningún reparto pendiente en el sistema.";
        }

        info += "\n";

        if (this.repartosEnTransito.size() > 0) {
            info += "REPARTOS EN TRÁNSITO:\n";
            for (Reparto reparto : this.repartosEnTransito) {
                info += reparto.toString() + "\n";
            }
        } else {
            info += "No hay ningún reparto en tránsito en el sistema.";
        }

        info += "\n";

        if (this.repartosFinalizados.size() > 0) {
            info += "REPARTOS FINALIZADOS:\n";
            for (Reparto reparto : this.repartosFinalizados) {
                info += reparto.toString() + "\n";
            }
        } else {
            info += "No hay ningún reparto finalizado en el sistema.";
        }

        return info;
    }
}
