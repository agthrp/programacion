import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Vivienda {

    private final double ES_VEHICULOS_BASE = 240;
    private final double ES_VEHICULOS_DESCUENTO_BASE_POR_AÑO = 2;

    private String referenciaCastastral;
    private int añoConstruccion;
    protected List<Persona> residentes;

    public Vivienda(String referenciaCatastral, int añoConstruccion, Persona persona) {
        this.referenciaCastastral = referenciaCatastral;
        this.añoConstruccion = añoConstruccion;
        this.residentes = new ArrayList<>();
        this.residentes.add(persona);
    }

    public abstract double calcularIBI();

    public double calcularESVehiculos() {
        int añosHabilitada = this.añosHabitados();
        double descuentoPorNumeroResidentes = this.residentes.size() > 1 ? 50 : 0;
        return ES_VEHICULOS_BASE 
            - añosHabilitada * ES_VEHICULOS_DESCUENTO_BASE_POR_AÑO 
            - descuentoPorNumeroResidentes;
    }

    public boolean existePersona(Persona persona) {
        return this.residentes.contains(persona);
    }

    public void registrarPersona(Persona persona) throws Exception {
        // Hay que comprobar si la persona ya existe
        if (this.residentes.contains(persona)) {
            throw new Exception("La persona ya está registrada en la vivienda");
        }
        else {
            this.residentes.add(persona);
        }
    }

    protected int añosHabitados() {
        return LocalDate.now().getYear() - this.añoConstruccion;
    }

    @Override
    public String toString() {
        String textoResidentes = "RESIDENTES:\n";
        for (Persona residente : residentes) {
            textoResidentes += residente.toString() + "\n";
        }

        double ibi = calcularIBI();
        double esVehiculos = calcularESVehiculos();

        return String.format("RC : %s AÑO: %d\n%s%f\n%f",
            this.referenciaCastastral,
            this.añoConstruccion,
            textoResidentes,
            ibi,
            esVehiculos);
    }
}
