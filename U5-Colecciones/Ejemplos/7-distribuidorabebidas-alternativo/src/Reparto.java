import java.time.LocalDateTime;

public class Reparto {
    private int codigo;
    private Conductor conductor;
    private Producto producto;
    private int horaPrevistaLlegada;
    private int horaRealLlegada;

    public Reparto(Producto producto, int horaPrevistaLlegada) {
        this.codigo = generaCodigo();
        this.conductor = null;
        this.producto = producto;
        this.horaPrevistaLlegada = horaPrevistaLlegada;
        this.horaRealLlegada = -1;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public Conductor getConductor() {
        return this.conductor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    public void setHoraRealLlegada(int horaRealLlegada) {
        this.horaRealLlegada = horaRealLlegada;
    }

    private int generaCodigo() {
        LocalDateTime ahora = LocalDateTime.now();
        return ahora.getHour() * 10000 + ahora.getMinute() * 100 + ahora.getSecond();
    }

    @Override
    public String toString() {
        String textoConductor = (this.conductor == null) ? "No tiene conductor asignado." : this.conductor.toString();
        String textoHoraRealLlegada = (this.horaRealLlegada == -1) ? "-" : this.horaRealLlegada + ""; // Chapucilla

        double beneficio = (this.horaRealLlegada == this.horaPrevistaLlegada) 
            ? this.producto.getPrecio() - this.producto.getCoste()
            : this.producto.getPrecio() - this.producto.getCoste() / 2;
        return String.format("CÓDIGO: %s - CONDUCTOR: %s - PRODUCTO: %s - HORA PREVISTA LLEGADA: %d - HORA REAL LLEGADA: %s - BENEFICIO: %.2f", this.codigo,
                textoConductor, this.producto.toString(), this.horaPrevistaLlegada, textoHoraRealLlegada, beneficio);
    }
}
