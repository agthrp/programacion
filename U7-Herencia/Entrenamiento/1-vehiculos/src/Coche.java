public class Coche extends Vehiculo {
    private int numeroPuertas;

    public Coche(String marca, String modelo, int velocidadMaxima,
            int numeroPuertas) {
        super(marca, modelo, velocidadMaxima);
        this.numeroPuertas = numeroPuertas;
    }

    public int getNumeroPuertas() {
        return this.numeroPuertas;
    }

    public String abrirMaletero() {
        return String.format("Maletero del %s %s abierto.", getMarca(), getModelo());
    }
}
