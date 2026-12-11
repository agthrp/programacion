public class Piso extends Vivienda {

    private int numeroViviendas;

    public Piso(String referenciaCatastral, int añoConstruccion, int numeroViviendas, Persona persona) {
        super(referenciaCatastral, añoConstruccion, persona);
        this.numeroViviendas = numeroViviendas;
    }    

    @Override
    public double calcularIBI() {
        int residentesContabilizados = super.residentes.size() - 1;
        return 300 - residentesContabilizados * 10;
    }

    @Override
    public double calcularESVehiculos() {
        return super.calcularESVehiculos() / this.numeroViviendas;
    }

    @Override
    public String toString() {
        return super.toString() + "\nNº viviendas: " + this.numeroViviendas;
    }    
}
