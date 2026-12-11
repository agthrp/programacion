public class Camion extends Vehiculo {
    private int numeroEjes;
    private boolean tieneRemolque;

    public Camion(String matricula, String marca, int kilometraje, int numeroEjes, boolean tieneRemolque) {
        super(matricula, marca, kilometraje);
        this.numeroEjes = numeroEjes;
        this.tieneRemolque = tieneRemolque;
    }

    public int getNumeroEjes() {
        return this.numeroEjes;
    }

    public boolean getTieneRemolque() {
        return this.tieneRemolque;
    }

    @Override
    public String toString() {
        String tiene;
        if (this.tieneRemolque ==  false) {
            tiene = "Si";
        } else {
            tiene = "No";
        }
        return String.format("Matrícula: %s - Marca: %s - Kilometraje: %s - Ejes: %s - Remolque: %s",
                this.matricula, this.marca, this.kilometraje, this.numeroEjes, tiene);
    }
}
