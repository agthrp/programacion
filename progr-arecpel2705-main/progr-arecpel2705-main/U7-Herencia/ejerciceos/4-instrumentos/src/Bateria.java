public class Bateria extends Instrumento {
    private int numeroPlatos;

    public Bateria(String nombre, String origen, int anioFabricacion, int numeroPlatos) {
        super(nombre, origen, anioFabricacion);
        this.numeroPlatos = numeroPlatos;
    }

    public int getNumeroPlatos() {
        return this.numeroPlatos;
    }

    public String tocarRedoble() {
        return String.format("Redoble en la bateria %s", 
            getNombre()
        );
    }
}
