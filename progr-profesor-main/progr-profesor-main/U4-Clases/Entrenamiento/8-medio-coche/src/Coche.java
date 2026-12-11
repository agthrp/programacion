public class Coche {
    // Constantes
    private final double PRECIO_LITRO = 1.48;
    private final double CONSUMO_LITRO_KM = 0.07;

    // Atributos
    private String marca;
    private String modelo;
    private int kilometraje;
    private double combustible;
    private int dinero;

    // Constructor
    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.kilometraje = 0;
        this.combustible = 0;
        this.dinero = 0;
    }

    // Métodos
    public void recorrer(int distancia) {
        if (distancia > 0 && this.combustible / this.CONSUMO_LITRO_KM >= distancia) {
            // Sólo recorremos si tenemos suficiente combustible para la distancia
            this.kilometraje += distancia;
            this.combustible -= distancia * this.CONSUMO_LITRO_KM;
        }
    }

    public void repostar(double cantidad) {
        double maximaCantidadPosible = 50 - this.combustible;
        if (cantidad > 0 && maximaCantidadPosible >= cantidad) {
            // Sólo repostamos si la cantidad cabe en el depósito
            this.combustible += cantidad;
            this.dinero += cantidad * this.PRECIO_LITRO;
        }
    }

    public String mostrarEstado() {
        return String.format("Marca: %s, Modelo: %s, Kilometraje: %d, Combustible: %2f, Dinero: %d",
                this.marca, this.modelo, this.kilometraje, this.combustible, this.dinero);
    }
}
