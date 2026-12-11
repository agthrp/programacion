public class Turismo extends Vehiculo {

    // Constructor
    public Turismo(String matricula, String marca, String modelo,
            int kilometros) {
        super(matricula, marca, modelo, kilometros);
    }

    // Precio base: 40€/día. Si supera 50.000 km: -10%.
    @Override
    public double calcularPrecioPorDia() {
        double precio = 40.0;
        if (super.kilometros > 50000) {
            precio -= precio * 10 / 100;
        }
        return precio;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s [Turismo]", super.toString());
    }
}