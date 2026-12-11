public class Deportista {
    private String nombre;
    private String nacionalidad;
    private int edad;

    public Deportista(String nombre, String nacionalidad, int edad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.edad = edad;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getNacionalidad() {
        return this.nacionalidad;
    }

    public int getEdad() {
        return this.edad;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %d años",
                this.nombre, this.nacionalidad, this.edad);
    }
}