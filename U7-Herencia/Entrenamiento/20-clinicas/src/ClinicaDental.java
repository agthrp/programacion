public class ClinicaDental extends Clinica {
    private int numeroSillones;
    private boolean tieneOrtodoncia;

    public ClinicaDental(String nombre, String direccion, String telefono,
            double presupuestoAnual, int numeroSillones,
            boolean tieneOrtodoncia) {
        super(nombre, direccion, telefono, presupuestoAnual);
        this.numeroSillones = numeroSillones;
        this.tieneOrtodoncia = tieneOrtodoncia;
    }

    public ClinicaDental(String nombre, String direccion, String telefono,
            int numeroSillones, boolean tieneOrtodoncia) {
        super(nombre, direccion, telefono);
        this.numeroSillones = numeroSillones;
        this.tieneOrtodoncia = tieneOrtodoncia;
    }

    public int getNumeroSillones() {
        return this.numeroSillones;
    }

    public boolean isTieneOrtodoncia() {
        return this.tieneOrtodoncia;
    }

    @Override
    public double calcularCosteOperativo() {
        double coste = this.getPresupuestoAnual();
        coste += this.numeroSillones * 8000;
        if (this.tieneOrtodoncia) {
            coste += 15000;
        }
        return coste;
    }

    public String calcularCapacidadDiaria(int pacientesPorSillon) {
        int capacidad = this.numeroSillones * pacientesPorSillon;
        return String.format("Capacidad diaria de %s: %d pacientes",
                this.nombre, capacidad);
    }
}