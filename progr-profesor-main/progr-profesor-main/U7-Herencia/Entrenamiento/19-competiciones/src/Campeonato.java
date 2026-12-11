public class Campeonato extends Competicion {
    private String modalidad;
    private boolean esOlimpico;

    public Campeonato(String nombre, String sede, int anio,
            double presupuesto, String modalidad,
            boolean esOlimpico) {
        super(nombre, sede, anio, presupuesto);
        this.modalidad = modalidad;
        this.esOlimpico = esOlimpico;
    }

    public Campeonato(String nombre, String sede, int anio,
            String modalidad, boolean esOlimpico) {
        super(nombre, sede, anio);
        this.modalidad = modalidad;
        this.esOlimpico = esOlimpico;
    }

    public String getModalidad() {
        return this.modalidad;
    }

    public boolean isEsOlimpico() {
        return this.esOlimpico;
    }

    @Override
    public double calcularPremioTotal() {
        return this.esOlimpico
                ? this.getPresupuesto() + 10000
                : this.getPresupuesto() + 5000;
    }

    public String obtenerCategoria() {
        return this.esOlimpico
                ? String.format("El campeonato %s es de categoría olímpica.",
                        this.nombre)
                : String.format("El campeonato %s es de categoría regional.",
                        this.nombre);
    }
}