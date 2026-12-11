public class Autor {
    // Atributos
    private String nombre;
    private String nacionalidad;

    // Constructor
    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    // Métodos

    public String info() {
        return String.format("Nombre: %s - Nacionalidad: %s", this.nombre, this.nacionalidad);
    }
}
