public class Piso extends Vivienda {
    private int numeroViviendas;

    @Override
    public double calcularIBI() {
        int residentesContabilizados = super.residentes.size() - 1;
        return 300 - residentesContabilizados * 10;
    }

    @Override
    public double calcularESVehiculos() {
        return super.calcularESVehiculos() / this.numeroViviendas;
    }
}
