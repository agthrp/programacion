import java.time.LocalDateTime;

public class Urgencia {
    // Atributos
    private int codigo;
    private Paciente paciente;
    private Medico medicoTriaje;
    private Medico medicoConsulta;
    private String dolencia;
    private String diagnostico;

    // constructor
    public Urgencia(Paciente paciente) {
        this.codigo = generaCodigo();
        this.paciente = paciente;
        this.dolencia = "Sin registrar";
        this.diagnostico = "Sin diagnóstico";
    }

    private int generaCodigo() {
        LocalDateTime ahora = LocalDateTime.now();
        return ahora.getHour() * 10000 + ahora.getMinute() * 100 + ahora.getSecond();
    }

    //recogemos datos
    public int getCodigo() {
        return this.codigo;
    }

    public Paciente getPaciente() {
        return this.paciente;
    }

    public Medico getMedicoTriaje() {
        return this.medicoTriaje;
    }

    public Medico getMedicoConsulta() {
        return this.medicoConsulta;
    }

    // ponemos los datos del set
    public void setMedicoTriaje(Medico medico) {
        this.medicoTriaje = medico;
    }

    public void setMedicoConsulta(Medico medico) {
        this.medicoConsulta = medico;
    }

    public void setDolencia(String dolencia) {
        this.dolencia = dolencia;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String info() {
        return String.format("Codigo: %s - Paciente: %s - Medico Triaje: %s - Medico Colsulta: %s - Dolencia: %s - Diagnostico: %s", 
            this.codigo, this.paciente, this.medicoTriaje, this.medicoConsulta, this.dolencia, this.diagnostico
        );
    }
}
