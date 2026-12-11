public class Escultura extends ObraDeArte {
    private String material;
    private double peso;

    public Escultura(String titulo, String autor, int anio,
            double valorEstimado, String material, double peso) {
        super(titulo, autor, anio, valorEstimado);
        this.material = material;
        this.peso = peso;
    }

    public Escultura(String titulo, String autor, int anio,
            String material, double peso) {
        super(titulo, autor, anio);
        this.material = material;
        this.peso = peso;
    }

    public String getMaterial() {
        return this.material;
    }

    public double getPeso() {
        return this.peso;
    }

    @Override
    public double calcularSeguro() {
        return (this.getValorEstimado() * 3 / 100) +
                (500 * (this.peso / 100));
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %.1f kg",
                super.toString(), this.material, this.peso);
    }

    public double calcularCosteTransporte() {
        return 50 * (this.peso / 10);
    }
}