public class Torneo extends Competicion {
    private String deporte;
    private int numeroRondas;

    public Torneo(String nombre, String sede, int anio,
            double presupuesto, String deporte, int numeroRondas) {
        super(nombre, sede, anio, presupuesto);
        this.deporte = deporte;
        this.numeroRondas = numeroRondas;
    }

    public Torneo(String nombre, String sede, int anio,
            String deporte, int numeroRondas) {
        super(nombre, sede, anio);
        this.deporte = deporte;
        this.numeroRondas = numeroRondas;
    }

    public String getDeporte() {
        return this.deporte;
    }

    public int getNumeroRondas() {
        return this.numeroRondas;
    }

    @Override
    public double calcularPremioTotal() {
        return this.getPresupuesto() + (this.numeroRondas * 500);
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %d rondas",
                super.toString(), this.deporte, this.numeroRondas);
    }

    public String calcularDuracionEstimada(int diasPorRonda) {
        int duracion = this.numeroRondas * diasPorRonda;
        return String.format("Duración estimada del %s: %d días",
                this.nombre, duracion);
    }
}