public class Autor {
    // atributos
    private String nombre;
    private String nacionalidad;

    // constructor
    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;

        // metodos
        public String info() {
            return String.format("Nombre: %s - Naciodalidad: %s", this.nombre, this.nacionalidad);
        }
    }
}
