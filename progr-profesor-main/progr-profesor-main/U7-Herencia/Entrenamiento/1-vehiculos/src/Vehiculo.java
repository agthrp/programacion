public class Vehiculo {
    private String marca;
    private String modelo;
    private int velocidadMaxima;

    public Vehiculo(String marca, String modelo, int velocidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String getMarca() {
        return this.marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    public int getVelocidadMaxima() {
        return this.velocidadMaxima;
    }

    public String describir() {
        return String.format("Marca: %s\nModelo: %s\nVelocidad máxima: %d km/h", this.marca, this.modelo, this.velocidadMaxima);
    }
}
