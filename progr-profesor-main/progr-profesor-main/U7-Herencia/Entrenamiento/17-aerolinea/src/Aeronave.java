public abstract class Aeronave {
    protected String matricula;
    protected String fabricante;
    protected int anioFabricacion;
    private double costeOperativoHora;

    public Aeronave(String matricula, String fabricante,
            int anioFabricacion, double costeOperativoHora) {
        this.matricula = matricula;
        this.fabricante = fabricante;
        this.anioFabricacion = anioFabricacion;
        this.costeOperativoHora = costeOperativoHora;
    }

    public Aeronave(String matricula, String fabricante, int anioFabricacion) {
        this(matricula, fabricante, anioFabricacion, 0.0);
    }

    public String getMatricula() {
        return this.matricula;
    }

    public String getFabricante() {
        return this.fabricante;
    }

    public int getAnioFabricacion() {
        return this.anioFabricacion;
    }

    public double getCosteOperativoHora() {
        return this.costeOperativoHora;
    }

    public abstract int calcularAutonomia();

    @Override
    public String toString() {
        return String.format("%s - %s (%d)",
                this.matricula, this.fabricante, this.anioFabricacion);
    }
}