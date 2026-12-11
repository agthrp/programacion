public class PiscinaAlAireLibre extends Piscina {

    // Atributo específico: plazas de temporada
    private int plazasTemporada;

    // Constructor
    public PiscinaAlAireLibre(String nombre, String direccion, String telefono,
            int aforoMaximo, int plazasTemporada) {
        super(nombre, direccion, telefono, aforoMaximo);
        this.plazasTemporada = plazasTemporada;
    }

    // Admite abonados si hay plazas en el aforo Y no se han agotado
    // las plazas de temporada. Sobrescribe usando super.
    @Override
    public boolean admiteAbonados() {
        return super.admiteAbonados() &&
                super.abonados.size() < this.plazasTemporada;
    }

    // La recaudación mensual es la suma de las cuotas de todos los abonados.
    // Cuota base: 20€. Si tiene clases: +10€.
    // Utiliza un bucle for-each con acumulador.
    @Override
    public double calcularRecaudacionMensual() {
        double recaudacion = 0;
        for (Abonado abonado : this.abonados) {
            double cuota = 20.0;
            if (abonado.isTieneClases()) {
                cuota += 10.0;
            }
            recaudacion += cuota;
        }
        return recaudacion;
    }

    // Representación textual: amplía la de Piscina con las plazas de temporada.
    @Override
    public String toString() {
        return String.format("%s [Aire libre - Plazas temporada: %d]",
                super.toString(), this.plazasTemporada);
    }
}