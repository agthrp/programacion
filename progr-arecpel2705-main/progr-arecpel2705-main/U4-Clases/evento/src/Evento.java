import java.time.LocalDateTime;

public class Evento {
    private String nombre;
    private String lugar;
    private LocalDateTime fechaHoraInicio;
    private double precio;

    public Evento(String nombre, String lugar, LocalDateTime fechaHoraInicio, double precio) {
        this.nombre = nombre;
        this.lugar = lugar;
        this.fechaHoraInicio = fechaHoraInicio;
        this.precio = precio;
    }

    
}
