public class Paciente {
    private String nombrePaciente;
    private int edadPaciente;
    private Medico medicoCabecera;
    private Enfermero enfermeroCabecera;

    public Paciente(String nombrePaciente, int edadPaciente, Medico medicoCabecera, Enfermero enfermeroCabecera) {
        this.nombrePaciente = nombrePaciente;
        this.edadPaciente = edadPaciente;
        this.medicoCabecera = medicoCabecera;
        this.enfermeroCabecera = enfermeroCabecera;
    }

    // modificamos un atributo (setters por poner setMedicoCabecera)
    // para devolver el nombre de un atributo es con get (getters)
    // Los 2 ews 1o get/set y luego el nombre talcual del atributo
    /*public String getNombre() {
    return this.nombre
    }*/

    public String getnombrePaciente(){ 
        return this.nombrePaciente;
    }

    public void cambiarMedico(Medico nuevoMedico){
        this.medicoCabecera = nuevoMedico;
    }

    public String info() {
        return String.format("Nombre del paciente: %s, Edad del paciente: %s, Medico de cabecera: %, Enfermero: %s",
        this.nombrePaciente, this.edadPaciente, this.medicoCabecera, this.enfermeroCabecera);
    }
}
