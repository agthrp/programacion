public class Dispositivo {
    private String marca;
    private String modelo;
    private double precio;

    public Dispositivo(String marca, String modelo, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }    

    public String info() {
        return String.format("Marca: %s - Modelo: %s - Precio: %f", this.marca, this.modelo, this.precio);
    }   
}
