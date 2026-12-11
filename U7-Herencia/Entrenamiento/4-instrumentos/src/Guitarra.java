public class Guitarra extends Instrumento {
    private int numeroCuerdas;

    public Guitarra(String nombre, String origen, int anioFabricacion,
            int numeroCuerdas) {
        super(nombre, origen, anioFabricacion);
        this.numeroCuerdas = numeroCuerdas;
    }

    public int getNumeroCuerdas() {
        return this.numeroCuerdas;
    }

    public String rasguear() {
        return String.format("¡Rasgueo en la guitarra %s!", getNombre());
    }
}