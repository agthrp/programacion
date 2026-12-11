public class BibliotecaUniversitaria extends Biblioteca {
    private String universidad;

    public BibliotecaUniversitaria(String nombre, String localidad,
            String universidad) {
        super(nombre, localidad);
        this.universidad = universidad;
    }

    public BibliotecaUniversitaria(String nombre, String universidad) {
        super(nombre);
        this.universidad = universidad;
    }

    public String getUniversidad() {
        return this.universidad;
    }

    public String mostrarUniversidad() {
        return String.format("La biblioteca %s pertenece a la universidad %s.", getNombre(), getUniversidad());
    }
}