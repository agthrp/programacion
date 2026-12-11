public class Alumno {

    // Atributos
    private String numeroExpediente;
    private String nombre;
    private String apellidos;
    private String nivelIdioma;
    private boolean tieneTutoria;

    // Constructor
    public Alumno(String numeroExpediente, String nombre, String apellidos,
            String nivelIdioma, boolean tieneTutoria) {
        this.numeroExpediente = numeroExpediente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.nivelIdioma = nivelIdioma;
        this.tieneTutoria = tieneTutoria;
    }

    // Getters
    public String getNumeroExpediente() {
        return this.numeroExpediente;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public boolean isTieneTutoria() {
        return this.tieneTutoria;
    }

    // Representación textual
    @Override
    public String toString() {
        String tutoria = this.tieneTutoria ? "Sí" : "No";
        return String.format("Exp. %s - %s %s - Nivel: %s - Tutoría: %s",
                this.numeroExpediente, this.nombre, this.apellidos,
                this.nivelIdioma, tutoria);
    }
}