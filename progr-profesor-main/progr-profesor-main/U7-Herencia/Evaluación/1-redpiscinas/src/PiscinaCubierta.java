public class PiscinaCubierta extends Piscina {

    // Constructor
    public PiscinaCubierta(String nombre, String direccion, String telefono,
            int aforoMaximo) {
        super(nombre, direccion, telefono, aforoMaximo);
    }

    // La recaudación mensual es la suma de las cuotas de todos los abonados.
    // Cuota base: 35€. Si tiene clases: +20€.
    // Utiliza un bucle for-each con acumulador.
    @Override
    public double calcularRecaudacionMensual() {
        double recaudacion = 0;
        for (Abonado abonado : this.abonados) {
            double cuota = 35.0;
            if (abonado.isTieneClases()) {
                cuota += 20.0;
            }
            recaudacion += cuota;
        }
        return recaudacion;
    }

    // Representación textual: amplía la de Piscina indicando el tipo.
    @Override
    public String toString() {
        return String.format("%s [Cubierta]", super.toString());
    }
}