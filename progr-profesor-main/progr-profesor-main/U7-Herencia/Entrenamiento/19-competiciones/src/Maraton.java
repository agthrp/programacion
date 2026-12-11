public class Maraton extends Competicion {
    private double distanciaKm;
    private int tiempoLimiteMinutos;

    public Maraton(String nombre, String sede, int anio,
            double presupuesto, double distanciaKm,
            int tiempoLimiteMinutos) {
        super(nombre, sede, anio, presupuesto);
        this.distanciaKm = distanciaKm;
        this.tiempoLimiteMinutos = tiempoLimiteMinutos;
    }

    public Maraton(String nombre, String sede, int anio,
            double distanciaKm, int tiempoLimiteMinutos) {
        super(nombre, sede, anio);
        this.distanciaKm = distanciaKm;
        this.tiempoLimiteMinutos = tiempoLimiteMinutos;
    }

    public double getDistanciaKm() {
        return this.distanciaKm;
    }

    public int getTiempoLimiteMinutos() {
        return this.tiempoLimiteMinutos;
    }

    @Override
    public double calcularPremioTotal() {
        return this.getPresupuesto() + (this.distanciaKm * 1000);
    }

    @Override
    public String toString() {
        return String.format("%s - %.1f km - límite: %d min",
                super.toString(), this.distanciaKm, this.tiempoLimiteMinutos);
    }

    public String calcularVelocidadMedia(int tiempoMinutos) {
        double velocidad = this.distanciaKm / (tiempoMinutos / 60.0);
        return String.format("Velocidad media en %s: %.2f km/h",
                this.nombre, velocidad);
    }
}