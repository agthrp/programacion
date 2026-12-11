public class Furgoneta extends Vehiculo {
    private double cargaMaxima;

    public Furgoneta(String matricula, String marca, int kilometraje,
            double cargaMaxima) {
        super(matricula, marca, kilometraje);
        this.cargaMaxima = cargaMaxima;
    }

    public double getCargaMaxima() {
        return this.cargaMaxima;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %d km - Carga máx: %.2ft", super.matricula, super.marca, super.kilometraje,
                this.cargaMaxima);
    }
}