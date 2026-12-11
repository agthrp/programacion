public class Proyecto {
    private int id;
    private String descripcion;

    public Proyecto(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return String.format("Proyecto: %s - %s", this.id, this.descripcion);
    }
}
