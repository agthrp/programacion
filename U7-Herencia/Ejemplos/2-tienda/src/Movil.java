public class Movil extends Dispositivo {
    private String pinSim;

    public Movil(String marca, String modelo, double precio, String pinSim) {
        super(marca, modelo, precio);
        this.pinSim = pinSim;
    }

    public String getPinSim() {
        return this.pinSim;
    }

    @Override
    public String toString() {
        return String.format(
            "Marca: %s - Modelo: %s - Precio: %f - PINSIM: %s ", 
            getMarca(), getModelo(), getPrecio(), this.pinSim);
    }


}
