public class RestauranteJapones extends Restaurante {
    private boolean tieneBarra;

    public RestauranteJapones(String nombre, String direccion, boolean tieneBarra) {
        super(nombre, direccion);
        this.tieneBarra = tieneBarra;
    }

    public RestauranteJapones(String nombre, boolean tieneBarra) {
        super(nombre);
        this.tieneBarra = tieneBarra;
    }

    public boolean getTieneBarra() {
        return this.tieneBarra;
    }

    public String mostrarBarra() {
        String tiene = this.tieneBarra ? "Si" : "No";
        return String.format("El restaurante %s %s barra de shushi", 
        getNombre(),
        tiene
    );
    }
}
