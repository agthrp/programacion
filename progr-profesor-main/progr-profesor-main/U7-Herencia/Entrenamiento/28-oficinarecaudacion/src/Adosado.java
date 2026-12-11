public class Adosado extends Vivienda {

    public Adosado(String referenciaCatastral, int añoConstruccion, Persona persona) {
        super(referenciaCatastral, añoConstruccion, persona);
    }

    @Override
    public double calcularIBI() {
        int añosViviendaHabilitada = super.añosHabitados();
        return añosViviendaHabilitada * 45;
    }
}
