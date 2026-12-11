public class Enfermero {
    private String nombre;

    public Enfermero(String nombre) {
        this.nombre = nombre;
    }

    public String info() {
        return String.format("Nombre: %s", this.nombre);
    }
}
