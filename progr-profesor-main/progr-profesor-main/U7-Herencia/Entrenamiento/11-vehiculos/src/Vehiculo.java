public class Vehiculo {
    protected String matricula;
    protected String marca;
    protected int kilometraje;

    public Vehiculo(String matricula, String marca, int kilometraje) {
        this.matricula = matricula;
        this.marca = marca;
        this.kilometraje = kilometraje;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public String getMarca() {
        return this.marca;
    }

    public int getKilometraje() {
        return this.kilometraje;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %d km", this.matricula, this.marca, this.kilometraje);
    }
}