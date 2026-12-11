import java.time.LocalDateTime;

public class Urgencia {
    // Atributos
    private int codigo;
    private Paciente paciente;
    private Medico medicoTriaje;
    private Medico medicoConsulta;
    private String dolencia;
    private String diagnostico;

    private int generaCodigo() {
        LocalDateTime ahora = LocalDateTime.now();
        return ahora.getHour() * 10000 + ahora.getMinute() * 100 + ahora.getSecond();
    }
}
