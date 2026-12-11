public class Furgoneta extends Vehiculo {
    private double cargaMaxima;

    public Furgoneta(String matricula, String marca, int kilometraje, double cargaMaxima) {
        super(matricula, marca, kilometraje);
        this.cargaMaxima = cargaMaxima;
    }

    public double getCargaMaxima() {
        return this.cargaMaxima;
    }

    @Override
    public String toString() {
        return String.format("Matrícula: %s - Marca: %s - Kilometraje: %s - Carga máx: %f", 
        this.matricula, this.marca, this.kilometraje, this.cargaMaxima);
    }
}
