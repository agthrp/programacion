import java.time.LocalDate;
import java.util.List;

public abstract class Vivienda {

    private final double ES_VEHICULOS_BASE = 240;
    private final double ES_VEHICULOS_DESCUENTO_BASE_POR_AÑO = 2;

    private String referenciaCatastral;
    private int añoConstruccion;
    protected List<Persona> residentes;

    public abstract double calcularIBI();

    public double calcularESVehiculos() {
        double base = 240;
        int añosHabilitada = LocalDate.now().getYear() - this.añoConstruccion;
        int numeroResidentes = this.residentes.size();
        double descuentoPorNumeroResidentes = this.residentes.size() > 1 ? 50 : 0;
        return base - añosHabilitada * 2 - descuentoPorNumeroResidentes;
    }

    public void registrarPErsona(Persona persona) {
        // comprobamos que la pesona ya existe o no
        this.residentes.add(persona);
    }

    protected int añosHabilitados() {
        return LocalDate.now().getYear() - this.añoConstruccion;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
