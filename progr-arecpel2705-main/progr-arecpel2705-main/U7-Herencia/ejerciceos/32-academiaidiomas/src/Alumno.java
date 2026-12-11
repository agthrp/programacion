public class Alumno {
    private String numeroExpediente;
    private String nombre;
    private String apellidos;
    private String nivelIdioma;
    private boolean tutoriaPersonalizada;

    public Alumno(String numeroExpediente, String nombre, String apellidos, String nivelIdioma, boolean tutoriaPersonalizada) {
        this.numeroExpediente = numeroExpediente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.nivelIdioma = nivelIdioma;
        this.tutoriaPersonalizada = tutoriaPersonalizada;
    }

    // tostring
}
