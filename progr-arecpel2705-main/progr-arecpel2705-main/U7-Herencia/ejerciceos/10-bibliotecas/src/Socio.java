public class Socio {
    private String nombre;
    private String apellidos;
    private int numeroSocio;

    public Socio(String nombre, String apellidos, int numeroSocio) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.numeroSocio = numeroSocio;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public int getNumeroSocio() {
        return this.numeroSocio;
    }

    public String mostrarSocio() {
        return String.format("Socio nº %s: %s %s", 
        this.numeroSocio, this.nombre, this.apellidos
        );
    }
}
