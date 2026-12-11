import java.time.*;

public class Reparto {
    private int codigo;
    private Conductor conductor;
    private Producto producto;
    private int horaPrevistaLlegada;
    private int horaRealLlegada;

    public Reparto(Producto producto) {
        this.codigo = generaCodigo();
        this.conductor = null;
        this.producto = producto;
        this.horaPrevistaLlegada = 0;
        this.horaRealLlegada = 0;
    }

    private int generaCodigo() {
        LocalDateTime ahora = LocalDateTime.now();
        return ahora.getHour() * 10000 + ahora.getMinute() * 100 + ahora.getSecond();
    }

    public double beneficio() {
        // Implementar
        return 0;
    }

    public void setHoraPrevistaLlegada(int horaPrevistaLlegada) {
        this.horaPrevistaLlegada = horaPrevistaLlegada;
    }

    public void setHoraRealLlegada(int horaRealLlegada) {
        this.horaRealLlegada = horaRealLlegada;
    }

    private double calcularBeneficio() {
        double beneficio = this.producto.getPrecio() - this.producto.getCoste();
        if (this.horaRealLlegada > this.horaPrevistaLlegada) {
            beneficio = beneficio / 2;
        }
        return beneficio;
    }

    public String info() {
        // Implementar
        double beneficio = calcularBeneficio();
        return String.format("Codigo: %d - Conductor: %s - Producto: %s - Beneficio: %f", 
            this.codigo, this.conductor.info(), this.producto.info(), beneficio);
    }
}
