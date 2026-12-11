public class Medico {
    private String nombreMedico;
    private String especialidadMedico;

    public Medico(String nombreMedico, String especialidadMedico) {
        this.nombreMedico = nombreMedico;
        this.especialidadMedico = especialidadMedico;
    }

    public String info() {
        return String.format("Nombre del medico: %s, Especialidad: %s",
        this.nombreMedico, this.especialidadMedico);
    }
}
