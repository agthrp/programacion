public class Persona {
    private String dni;
    private String nombre;
    private String apellidos;

    // como dice que algunos no tienen dni entonces 2 constrructores
    public Persona(String dni, String nombre, String apellidos) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public Persona(String nombre, String apellidos) {
        this("", nombre, apellidos);
    }
}
