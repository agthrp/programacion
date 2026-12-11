public class ClinicaGeneral extends Clinica {
    private int numeroConsultas;
    private boolean atiende24Horas;

    public ClinicaGeneral(String nombre, String direccion, String telefono,
            double presupuestoAnual, int numeroConsultas,
            boolean atiende24Horas) {
        super(nombre, direccion, telefono, presupuestoAnual);
        this.numeroConsultas = numeroConsultas;
        this.atiende24Horas = atiende24Horas;
    }

    public ClinicaGeneral(String nombre, String direccion, String telefono,
            int numeroConsultas, boolean atiende24Horas) {
        super(nombre, direccion, telefono);
        this.numeroConsultas = numeroConsultas;
        this.atiende24Horas = atiende24Horas;
    }

    public int getNumeroConsultas() {
        return this.numeroConsultas;
    }

    public boolean isAtiende24Horas() {
        return this.atiende24Horas;
    }

    @Override
    public double calcularCosteOperativo() {
        double coste = this.getPresupuestoAnual();
        coste += this.numeroConsultas * 5000;
        if (this.atiende24Horas) {
            coste += 20000;
        }
        return coste;
    }

    @Override
    public String toString() {
        String horas = this.atiende24Horas ? "sí" : "no";
        return String.format("%s - %d consultas - 24h: %s",
                super.toString(), this.numeroConsultas, horas);
    }

    public String describirServicio() {
        String horas = this.atiende24Horas
                ? "y atiende las 24 horas."
                : "y no atiende las 24 horas.";
        return String.format("La clínica %s dispone de %d consultas %s",
                this.nombre, this.numeroConsultas, horas);
    }
}