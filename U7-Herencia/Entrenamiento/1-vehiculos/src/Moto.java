public class Moto extends Vehiculo {
    private boolean tieneSidecar;

    public Moto(String marca, String modelo, int velocidadMaxima,
            boolean tieneSidecar) {
        super(marca, modelo, velocidadMaxima);
        this.tieneSidecar = tieneSidecar;
    }

    public boolean isTieneSidecar() {
        return this.tieneSidecar;
    }

    public String hacerCaballito() {
        return String.format("¡El %s %s hace un caballito!", getMarca(), getModelo());
    }
}
