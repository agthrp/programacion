public class Medico {
    private String nombre;
    private String especialidad;

    public Medico(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String info() {
        return String.format("Nombre: %s - Especialidad: %s", this.nombre, this.especialidad);
    }
}
