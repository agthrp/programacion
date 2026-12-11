import java.time.LocalDate;

public class Adosado extends Vivienda {

    @Override
    public abstract double calcularIBI() {
        int añosViviendaHabilitada =super.añosHabilitados();
        return this.añoConstruccion * 45;
    }
}
