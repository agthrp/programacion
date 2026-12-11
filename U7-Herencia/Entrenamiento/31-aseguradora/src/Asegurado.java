public class Asegurado {

    // Atributos
    private String dni;
    private String nombre;
    private String apellidos;
    private String fechaNacimiento;
    private String nivelRiesgo;

    // Constructor
    public Asegurado(String dni, String nombre, String apellidos,
            String fechaNacimiento, String nivelRiesgo) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.nivelRiesgo = nivelRiesgo;
    }

    // Getters
    public String getDni() {
        return this.dni;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public String getNivelRiesgo() {
        return this.nivelRiesgo;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s - %s %s - Nacimiento: %s - Riesgo: %s",
                this.dni, this.nombre, this.apellidos,
                this.fechaNacimiento, this.nivelRiesgo);
    }
}