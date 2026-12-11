public class Autobus extends Vehiculo {
    private int numeroPasajeros;

    public Autobus(String matricula, String marca, int kilometraje,
            int numeroPasajeros) {
        super(matricula, marca, kilometraje);
        this.numeroPasajeros = numeroPasajeros;
    }

    public int getNumeroPasajeros() {
        return this.numeroPasajeros;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %d km - Pasajeros: %d", super.matricula, super.marca, super.kilometraje, this.numeroPasajeros);
    }
}