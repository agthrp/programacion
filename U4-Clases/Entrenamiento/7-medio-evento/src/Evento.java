import java.time.LocalDateTime;
import java.time.Duration;

public class Evento {
    // Atributos
    private String nombre;
    private String lugar;
    private LocalDateTime fechaHoraInicio;
    private double precio;

    // Constructores

    public Evento(String nombre, String lugar, LocalDateTime fechaHoraInicio, double precio) {
        this.nombre = nombre;
        this.lugar = lugar;
        this.fechaHoraInicio = fechaHoraInicio;
        this.precio = precio >= 0 ? precio : 0;
    }

    public Evento(String nombre, LocalDateTime fechaHoraInicio) {
        this.nombre = nombre;
        this.fechaHoraInicio = fechaHoraInicio;
        this.lugar = "Indeterminado";
        this.precio = 0.0;
    }

    // Métodos

    public void modificarLugar(String lugar) {
        this.lugar = lugar;
    }

    public void modificarPrecio(double precio) {
        // Método sobrecargado
        if (precio >= 0) {
            this.precio = precio;
        }
    }

    public void modificarPrecio(int porcentajeDescuento) {
        // Método sobrecargado
        if (porcentajeDescuento > 0 && porcentajeDescuento <= 100) {
            this.precio = this.precio - (this.precio * porcentajeDescuento / 100.0);
        }
    }

    public boolean enCurso() {
        return LocalDateTime.now().isAfter(fechaHoraInicio);
    }

    public long horasHastaInicio() {
        // Método sobrecargado
        long horasHastaInicio = 0;
        LocalDateTime fechaReferencia = LocalDateTime.now();
        if (fechaReferencia.isBefore(fechaHoraInicio)) {
            // Uso similar a la clase Period, pero para horas
            Duration duration = Duration.between(fechaReferencia, this.fechaHoraInicio);
            horasHastaInicio = duration.toHours();
        }

        return horasHastaInicio;
    }

    public long horasHastaInicio(LocalDateTime fechaReferencia) {
        // Método sobrecargado
        long horasHastaInicio = 0;
        if (fechaReferencia.isBefore(fechaHoraInicio)) {
            Duration duration = Duration.between(fechaReferencia, this.fechaHoraInicio);
            horasHastaInicio = duration.toHours();
        }

        return horasHastaInicio;
    }

    public String info() {
        return String.format("Evento: %s | Lugar: %s | Fecha y hora: %s | Precio: %.2f €",
                nombre, lugar, fechaHoraInicio, precio);
    }
}
