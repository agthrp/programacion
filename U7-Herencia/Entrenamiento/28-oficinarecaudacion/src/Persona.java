public class Persona {
    private String dni;
    private String nombre;
    private String apellidos;

    public Persona(String dni, String nombre, String apellidos) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public Persona(String nombre, String apellidos) {
        this("", nombre, apellidos);
    }

    @Override
    public String toString() {
        return String.format("DNI: %s - NOMBRE: %s - APELLIDOS: %s",
            this.dni,
            this.nombre,
            this.apellidos);
    }
}
