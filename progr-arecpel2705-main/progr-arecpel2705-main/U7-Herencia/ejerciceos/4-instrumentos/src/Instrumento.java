public class Instrumento {
    private String nombre;
    private String origen;
    private int anioFabricacion;

    public Instrumento(String nombre, String origen, int anioFabricacion) {
        this.nombre = nombre;
        this.origen = origen;
        this.anioFabricacion = anioFabricacion;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getOrigen() {
        return this.origen;
    }

    public int getAnioFabricacion() {
        return this.anioFabricacion;
    }

    public String afinar() {
        return String.format("Afinando el %s", 
            this.nombre
        );
    }
}
