public class Portatil extends Dispositivo {
    public Portatil(String marca, String modelo, double precio) {
        super(marca, modelo, precio);
    } 
    
    @Override
    public double calcularPrecio() {
        return getPrecio() + 10;
    }
}
