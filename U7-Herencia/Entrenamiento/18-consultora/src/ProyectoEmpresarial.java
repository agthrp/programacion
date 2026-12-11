public class ProyectoEmpresarial extends Proyecto {
    private int numeroUsuarios;
    private boolean requiereIntegracion;

    public ProyectoEmpresarial(String codigo, String nombre,
            String fechaInicio, double presupuesto,
            int numeroUsuarios, boolean requiereIntegracion) {
        super(codigo, nombre, fechaInicio, presupuesto);
        this.numeroUsuarios = numeroUsuarios;
        this.requiereIntegracion = requiereIntegracion;
    }

    public ProyectoEmpresarial(String codigo, String nombre,
            String fechaInicio,
            int numeroUsuarios, boolean requiereIntegracion) {
        super(codigo, nombre, fechaInicio);
        this.numeroUsuarios = numeroUsuarios;
        this.requiereIntegracion = requiereIntegracion;
    }

    public int getNumeroUsuarios() {
        return this.numeroUsuarios;
    }

    public boolean isRequiereIntegracion() {
        return this.requiereIntegracion;
    }

    @Override
    public double calcularCosteTotal() {
        double coste = this.getPresupuesto();
        coste += this.numeroUsuarios * 50;
        if (this.requiereIntegracion) {
            coste += 5000;
        }
        return coste;
    }

    public double calcularCosteMantenimiento() {
        return this.calcularCosteTotal() * 20 / 100;
    }
}