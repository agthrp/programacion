public class AvionComercial extends Aeronave {
    private int capacidadPasajeros;
    private int numeroMotores;

    public AvionComercial(String matricula, String fabricante,
            int anioFabricacion, double costeOperativoHora,
            int capacidadPasajeros, int numeroMotores) {
        super(matricula, fabricante, anioFabricacion, costeOperativoHora);
        this.capacidadPasajeros = capacidadPasajeros;
        this.numeroMotores = numeroMotores;
    }

    public AvionComercial(String matricula, String fabricante,
            int anioFabricacion,
            int capacidadPasajeros, int numeroMotores) {
        super(matricula, fabricante, anioFabricacion);
        this.capacidadPasajeros = capacidadPasajeros;
        this.numeroMotores = numeroMotores;
    }

    public int getCapacidadPasajeros() {
        return this.capacidadPasajeros;
    }

    public int getNumeroMotores() {
        return this.numeroMotores;
    }

    @Override
    public int calcularAutonomia() {
        return this.capacidadPasajeros * 10;
    }

    @Override
    public String toString() {
        return String.format("%s - %d pasajeros - %d motores",
                super.toString(), this.capacidadPasajeros, this.numeroMotores);
    }

    public double calcularIngresoVuelo(double precioAsiento) {
        return this.capacidadPasajeros * precioAsiento;
    }
}