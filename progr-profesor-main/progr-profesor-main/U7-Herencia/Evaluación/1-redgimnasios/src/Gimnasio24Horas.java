public class Gimnasio24Horas extends Gimnasio {

    // Constructor
    public Gimnasio24Horas(String nombre, String direccion, String telefono, int aforoMaximo) {
        super(nombre, direccion, telefono, aforoMaximo);
    }

    // La recaudación mensual es la suma de las cuotas de todos los socios.
    // Cuota base: 40€. Si tiene nutrición: +15€. Recargo acceso nocturno: +5€.
    // Utiliza un bucle for-each con acumulador.
    @Override
    public double calcularRecaudacionMensual() {
        double recaudacion = 0;
        for (Socio socio : this.socios) {
            // Base + acceso nocturno
            double cuota = 40.0 + 5.0;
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
        return String.format("%s [24 Horas - Acceso libre]", super.toString());
    }
}