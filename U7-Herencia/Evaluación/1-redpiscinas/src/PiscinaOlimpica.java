public class PiscinaOlimpica extends Piscina {

    // Constructor
    public PiscinaOlimpica(String nombre, String direccion, String telefono,
            int aforoMaximo) {
        super(nombre, direccion, telefono, aforoMaximo);
    }

    // Admite abonados reservando un 15% del aforo para competiciones.
    // Sobrescribe completamente sin super.
    @Override
    public boolean admiteAbonados() {
        int aforoEfectivo = (int) (super.aforoMaximo * 0.85);
        return super.abonados.size() < aforoEfectivo;
    }

    // La recaudación mensual es la suma de las cuotas de todos los abonados.
    // Cuota base: 50€. Si tiene clases: +30€.
    // Si supera 2/3 del aforo: +15% sobre cuota base.
    // Utiliza un bucle for-each con acumulador.
    @Override
    public double calcularRecaudacionMensual() {
        boolean altaDemanda = super.abonados.size() > super.aforoMaximo * 2 / 3;
        double recaudacion = 0;
        for (Abonado abonado : this.abonados) {
            double cuota = 50.0;
            if (abonado.isTieneClases()) {
                cuota += 30.0;
            }
            if (altaDemanda) {
                cuota += cuota * 15 / 100;
            }
            recaudacion += cuota;
        }
        return recaudacion;
    }

    // Representación textual: amplía la de Piscina indicando el tipo
    // y el aforo efectivo disponible para abonados.
    @Override
    public String toString() {
        return String.format("%s [Olímpica - Aforo efectivo: %d]",
                super.toString(), (int) (super.aforoMaximo * 0.85));
    }
}