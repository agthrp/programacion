public class Tablet extends Dispositivo {
    public Tablet(String marca, String modelo, double precio) {
        super(marca, modelo, precio);
    }  
    
    @Override
    public double calcularPrecio() {
        return getPrecio() + 20;
    }
}
