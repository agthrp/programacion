public class Camion extends Vehiculo {
    private int numeroEjes;
    private boolean tieneRemolque;

    public Camion(String matricula, String marca, int kilometraje,
            int numeroEjes, boolean tieneRemolque) {
        super(matricula, marca, kilometraje);
        this.numeroEjes = numeroEjes;
        this.tieneRemolque = tieneRemolque;
    }

    public int getNumeroEjes() {
        return this.numeroEjes;
    }

    public boolean isTieneRemolque() {
        return this.tieneRemolque;
    }

    @Override
    public String toString() {
        String remolque = this.tieneRemolque ? "sí" : "no";
        return String.format("%s - %s - %d km - Ejes: %d - Remolque: %s", super.matricula, super.marca, super.kilometraje, this.numeroEjes, remolque);
    }
}