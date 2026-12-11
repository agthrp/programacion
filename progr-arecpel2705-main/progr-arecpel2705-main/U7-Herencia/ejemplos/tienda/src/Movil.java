public class Movil extends Dispositivo {
    private String pinSim;

    public Movil(String marca, String modelo, double precio, String pinSim) {
        super(marca, modelo, precio);
        this.pinSim = pinSim;
    }

    public String getPimSim() {
        return this.pinSim;
    }
}
