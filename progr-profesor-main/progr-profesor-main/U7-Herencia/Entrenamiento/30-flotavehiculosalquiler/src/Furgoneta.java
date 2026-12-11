public class Furgoneta extends Vehiculo {

    // Atributo específico: carga máxima en toneladas
    private double cargaMaxima;

    // Constructor
    public Furgoneta(String matricula, String marca, String modelo,
            int kilometros, double cargaMaxima) {
        super(matricula, marca, modelo, kilometros);
        this.cargaMaxima = cargaMaxima;
    }

    // Getter
    public double getCargaMaxima() { return this.cargaMaxima; }

    // Precio base: 70€/día. Si carga máxima > 2t: +15%.
    @Override
    public double calcularPrecioPorDia() {
        double precio = 70.0;
        if (this.cargaMaxima > 2.0) {
            precio += precio * 15 / 100;
        }
        return precio;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s [Furgoneta - Carga máx: %.1ft]",
                super.toString(), this.cargaMaxima);
    }
}