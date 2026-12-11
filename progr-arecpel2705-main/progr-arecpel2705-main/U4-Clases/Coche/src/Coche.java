public class Coche {
    private String marca;
    private String modelo;
    private int kilometraje;
    private double combustible;
    private int dinero;

    public Coche(String marca, String modelo, int kilometraje, double combustible, int dinero) {
        this.marca = marca;
        this.modelo = modelo;
        this.kilometraje = kilometraje;
        this.combustible = combustible;
        this.dinero = dinero;
    }

    public void recorrer(int distancia) {
        if (distancia > 0 && this.combustible / 0.07 >= distancia) {
        this.kilometraje += distancia;
        this.combustible -= (distancia * 0.07);
        }
    }

    public void repostar(double cantidad) {
        double maximaCantidadPosible = 50 - this.combustible;
        if (cantidad > 0 && maximaCantidadPosible >= cantidad) {
            this.combustible += cantidad;
            this.dinero += cantidad * 1.48;
        }
    }

    public String mostrarEstado() {
        return String.format("Marca: %s, Modelo: %s, Kilometraje: %d, Combustible: %d, Dinero: %d", 
            this.marca, this.modelo, this.kilometraje, this.dinero);
    }
}
