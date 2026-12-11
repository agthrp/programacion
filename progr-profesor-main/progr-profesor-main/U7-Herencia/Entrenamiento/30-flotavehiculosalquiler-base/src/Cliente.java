public class Cliente {

    // Atributos
    private String dni;
    private String nombre;
    private String apellidos;
    private String numeroCarne;

    // Constructor
    public Cliente(String dni, String nombre, String apellidos,
            String numeroCarne) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.numeroCarne = numeroCarne;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s - %s %s - Carné: %s",
                this.dni, this.nombre, this.apellidos, this.numeroCarne);
    }
}