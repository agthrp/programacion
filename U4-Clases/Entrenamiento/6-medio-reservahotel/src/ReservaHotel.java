import java.time.LocalDate;
import java.time.Period;

public class ReservaHotel {
    // Atributos
    private String nombreCliente;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;

    // Constructores

    public ReservaHotel(String nombreCliente, LocalDate fechaEntrada, LocalDate fechaSalida) {
        this.nombreCliente = nombreCliente;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
    }

    public ReservaHotel(String nombreCliente, LocalDate fechaEntrada) {
        this.nombreCliente = nombreCliente;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaEntrada.plusDays(1);
    }

    // Métodos

    public int calcularNumeroNoches() {
        // Nueva clase: Period
        // Al igual de LocalDate no tiene habilitado un constructor, uiliza un método
        // estático para crear el objeto Period
        Period periodo = Period.between(fechaEntrada, fechaSalida);
        return periodo.getDays();
    }

    public boolean esValida() {
        return fechaSalida.isAfter(fechaEntrada);
    }

    public boolean incluyeFecha(LocalDate fecha) {
        return (fecha.isEqual(fechaEntrada) || fecha.isAfter(fechaEntrada))
                && fecha.isBefore(fechaSalida);
    }

    public String info() {
        return String.format("Reserva a nombre de %s | Entrada: %s | Salida: %s | Noches: %d",
                nombreCliente, fechaEntrada, fechaSalida, calcularNumeroNoches());
    }
}
