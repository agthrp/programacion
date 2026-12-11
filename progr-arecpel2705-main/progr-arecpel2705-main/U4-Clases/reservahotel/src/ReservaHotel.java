import java.time.LocalDate;

public class ReservaHotel {
    private String nombre;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    
    // Constructores
    public ReservaHotel(String nombre, LocalDate fechaEntrada, LocalDate fechaSalida){
        this.nombre = nombre;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
    }

    public ReservaHotel(LocalDate fechaEntrada, String nombre) {
        this.nombre = nombre;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaEntrada.plusDays(1);
    }

    public void calcularNoches(LocalDate fechaEntrada, LocalDate fechaSalida) {

    }
}
