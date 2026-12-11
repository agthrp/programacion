public class Gato extends Mascota {
    private boolean esDeInterior;

    public Gato(String nombre, String especie, int edad,
            boolean esDeInterior) {
        super(nombre, especie, edad);
        this.esDeInterior = esDeInterior;
    }

    public boolean isEsDeInterior() {
        return this.esDeInterior;
    }

    @Override
    public String toString() {
        String tipo = this.esDeInterior ? "interior" : "exterior";
        return String.format("%s (%s) - %d años - Tipo: %s", super.nombre, super.especie, super.edad, tipo);
    }
}