public class GimnasioEstandar extends Gimnasio {

    // Constructor
    public GimnasioEstandar(String nombre, String direccion, String telefono, int aforoMaximo) {
        super(nombre, direccion, telefono, aforoMaximo);
    }

    // Admite socios si hay plazas disponibles reservando un 10% del aforo
    // para altas de último momento. Sobrescribe completamente sin super.
    @Override
    public boolean admiteSocios() {
        int aforoEfectivo = (int) (super.aforoMaximo * 0.9);
        return super.socios.size() < aforoEfectivo;
    }

    // La recaudación mensual es la suma de las cuotas de todos los socios.
    // Cuota base: 30€. Si tiene nutrición: +15€.
    // Utiliza un bucle for-each con acumulador.
    @Override
    public double calcularRecaudacionMensual() {
        double recaudacion = 0;
        for (Socio socio : this.socios) {
            double cuota = 30.0;
            if (socio.isTieneNutricion()) {
                cuota += 15.0;
            }
            recaudacion += cuota;
        }
        return recaudacion;
    }

    // Representación textual: amplía la de Gimnasio indicando el tipo.
    @Override
    public String toString() {
        return String.format("%s [Estándar - Aforo efectivo: %d]",
                super.toString(), (int) (super.aforoMaximo * 0.9));
    }
}