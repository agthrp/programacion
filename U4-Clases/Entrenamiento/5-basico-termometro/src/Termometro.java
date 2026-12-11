public class Termometro {
    // Atributos
    private String marca;
    private double temperaturaActual;
    private double temperaturaMaxima;
    private double temperaturaMinima;

    // Constructor
    public Termometro(String marca, double temperaturaActual, double temperaturaMaxima, double temperaturaMinima) {
        this.marca = marca;
        this.temperaturaActual = temperaturaActual;
        this.temperaturaMaxima = temperaturaMaxima;
        this.temperaturaMinima = temperaturaMinima;
    }

    // Métodos

    public void subirTemperatura(double incremento) {
        if (this.temperaturaActual + incremento > this.temperaturaMaxima) {
            // No se puede superar la temperatura máxima
            this.temperaturaActual = this.temperaturaMaxima;
        } else {
            this.temperaturaActual += incremento;
        }
    }

    public void bajarTemperatura(double decremento) {
        if (this.temperaturaActual - decremento < this.temperaturaMinima) {
            // No se puede superar la temperatura mínima
            this.temperaturaActual = this.temperaturaMinima;
        } else {
            this.temperaturaActual -= decremento;
        }
    }

    public double getTemperaturaActual() {
        return temperaturaActual;
    }

    public String info() {
        return "Termómetro: " + marca + ", Actual: " + temperaturaActual + ", Max: " + temperaturaMaxima + ", Min: "
                + temperaturaMinima;
    }
}