public class Moto extends Vehiculo {

    // Atributo específico: cilindrada en cc
    private int cilindrada;

    // Constructor
    public Moto(String matricula, String marca, String modelo,
            int kilometros, int cilindrada) {
        super(matricula, marca, modelo, kilometros);
        this.cilindrada = cilindrada;
    }

    // Getter
    public int getCilindrada() { return this.cilindrada; }

    // Precio base: 25€/día. Si cilindrada > 500cc: +10€.
    @Override
    public double calcularPrecioPorDia() {
        double precio = 25.0;
        if (this.cilindrada > 500) {
            precio += 10.0;
        }
        return precio;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s [Moto - %d cc]",
                super.toString(), this.cilindrada);
    }
}