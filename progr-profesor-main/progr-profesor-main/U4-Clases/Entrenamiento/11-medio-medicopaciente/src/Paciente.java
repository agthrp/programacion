public class Paciente {
    private String nombre;
    private int edad;
    private Medico medicoCabecera;
    private Enfermero enfermeroCabecera;

    public Paciente(String nombre, int edad, Medico medico, Enfermero enfermero) {
        this.nombre = nombre;
        this.edad = edad;
        this.medicoCabecera = medico;
        this.enfermeroCabecera = enfermero;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setMedicoCabecera(Medico medico) {
        this.medicoCabecera = medico;
    }

    public String info() {
        return String.format("Nombre: %s - Edad: %d - Medico: %s - Enfermero: %s", this.nombre, this.edad,
                this.medicoCabecera.info(), this.enfermeroCabecera.info());
    }
}
