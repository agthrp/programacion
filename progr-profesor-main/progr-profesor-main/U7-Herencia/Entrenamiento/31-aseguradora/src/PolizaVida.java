public class PolizaVida extends Poliza {

    // Atributo específico: beneficiario
    private String beneficiario;

    // Constructor
    public PolizaVida(String numeroPoliza, String descripcion,
            double capitalAsegurado, String beneficiario) {
        super(numeroPoliza, descripcion, capitalAsegurado);
        this.beneficiario = beneficiario;
    }

    // Getter
    public String getBeneficiario() { return this.beneficiario; }

    // Prima base: 1% del capital asegurado.
    // Riesgo medio: +20%. Riesgo alto: +50%.
    @Override
    public double calcularPrimaAnual(Asegurado a) {
        double prima = super.capitalAsegurado * 1 / 100;
        if (a.getNivelRiesgo().equalsIgnoreCase("medio")) {
            prima += prima * 20 / 100;
        } else if (a.getNivelRiesgo().equalsIgnoreCase("alto")) {
            prima += prima * 50 / 100;
        }
        return prima;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s [Vida - Beneficiario: %s]",
                super.toString(), this.beneficiario);
    }
}