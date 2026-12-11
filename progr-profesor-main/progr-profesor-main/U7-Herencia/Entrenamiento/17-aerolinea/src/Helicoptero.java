public class Helicoptero extends Aeronave {
    private boolean usoMedical;

    public Helicoptero(String matricula, String fabricante,
            int anioFabricacion, double costeOperativoHora,
            boolean usoMedical) {
        super(matricula, fabricante, anioFabricacion, costeOperativoHora);
        this.usoMedical = usoMedical;
    }

    public Helicoptero(String matricula, String fabricante,
            int anioFabricacion, boolean usoMedical) {
        super(matricula, fabricante, anioFabricacion);
        this.usoMedical = usoMedical;
    }

    public boolean isUsoMedical() {
        return this.usoMedical;
    }

    @Override
    public int calcularAutonomia() {
        return this.usoMedical ? 800 : 600;
    }

    public String describirUso() {
        return this.usoMedical
                ? String.format("El helicóptero %s está equipado para uso médico.",
                        this.matricula)
                : String.format("El helicóptero %s no está equipado para uso médico.",
                        this.matricula);
    }
}