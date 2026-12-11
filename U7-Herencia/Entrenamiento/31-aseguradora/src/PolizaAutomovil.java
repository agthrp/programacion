public class PolizaAutomovil extends Poliza {

    // Atributo específico: matrícula del vehículo asegurado
    private String matricula;

    // Constructor
    public PolizaAutomovil(String numeroPoliza, String descripcion,
            double capitalAsegurado, String matricula) {
        super(numeroPoliza, descripcion, capitalAsegurado);
        this.matricula = matricula;
    }

    // Getter
    public String getMatricula() { return this.matricula; }

    // Prima base: 3% del capital asegurado.
    // Riesgo medio: +15%. Riesgo alto: +40%.
    @Override
    public double calcularPrimaAnual(Asegurado a) {
        double prima = super.capitalAsegurado * 3 / 100;
        if (a.getNivelRiesgo().equalsIgnoreCase("medio")) {
            prima += prima * 15 / 100;
        } else if (a.getNivelRiesgo().equalsIgnoreCase("alto")) {
            prima += prima * 40 / 100;
        }
        return prima;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s [Automóvil - Matrícula: %s]",
                super.toString(), this.matricula);
    }
}