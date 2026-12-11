public class Piano extends Instrumento {
    private int numeroTeclas;

    public Piano(String nombre, String origen, int anioFabricacion,
            int numeroTeclas) {
        super(nombre, origen, anioFabricacion);
        this.numeroTeclas = numeroTeclas;
    }

    public int getNumeroTeclas() {
        return this.numeroTeclas;
    }

    public String tocarAcorde() {
        return String.format("Tocando un acorde en el piano %s.", getNombre());
    }
}