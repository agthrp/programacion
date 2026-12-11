public class Tecnologia {
    private String nombre;
    private String version;

    public Tecnologia(String nombre, String version) {
        this.nombre = nombre;
        this.version = version;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getVersion() {
        return this.version;
    }

    @Override
    public String toString() {
        return String.format("%s %s", this.nombre, this.version);
    }
}