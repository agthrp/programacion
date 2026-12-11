public class Parcela extends Vivienda {

    private int metrosCuadrados;

    public Parcela(String referenciaCatastral, int añoConstruccion, int metrosCuadrados, Persona persona) {
        super(referenciaCatastral, añoConstruccion, persona);
        this.metrosCuadrados = metrosCuadrados;
    }

    @Override
    public double calcularIBI() {
        return this.metrosCuadrados * 35;
    }

    @Override
    public double calcularESVehiculos() {
        return 0;
    }

    @Override
    public String toString() {
        return super.toString() + "\nm²: " + this.metrosCuadrados;
    }
}
