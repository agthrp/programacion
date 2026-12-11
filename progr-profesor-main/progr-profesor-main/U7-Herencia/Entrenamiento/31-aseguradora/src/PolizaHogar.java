public class PolizaHogar extends Poliza {

    // Constructor
    public PolizaHogar(String numeroPoliza, String descripcion,
            double capitalAsegurado) {
        super(numeroPoliza, descripcion, capitalAsegurado);
    }

    // Prima base: 0,5% del capital asegurado.
    // Riesgo medio: +10%. Riesgo alto: +25%.
    @Override
    public double calcularPrimaAnual(Asegurado a) {
        double prima = super.capitalAsegurado * 0.5 / 100;
        if (a.getNivelRiesgo().equalsIgnoreCase("medio")) {
            prima += prima * 10 / 100;
        } else if (a.getNivelRiesgo().equalsIgnoreCase("alto")) {
            prima += prima * 25 / 100;
        }
        return prima;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s [Hogar]", super.toString());
    }
}