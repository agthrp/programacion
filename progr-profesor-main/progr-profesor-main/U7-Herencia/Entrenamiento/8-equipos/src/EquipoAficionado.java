public class EquipoAficionado extends Equipo {
    private double cuotaSocio;

    public EquipoAficionado(String nombre, String ciudad,
            double cuotaSocio) {
        super(nombre, ciudad);
        this.cuotaSocio = cuotaSocio;
    }

    public EquipoAficionado(String nombre, double cuotaSocio) {
        super(nombre);
        this.cuotaSocio = cuotaSocio;
    }

    public double getCuotaSocio() {
        return this.cuotaSocio;
    }

    public String mostrarCuota() {
        return String.format("La cuota de socio del equipo %s es de %.2f€/mes.", getNombre(), this.cuotaSocio);
    }
}