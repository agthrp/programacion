public class GimnasioEstandar extends Gimnasio {

    public GimnasioEstandar(String nombre, String direccion, String telefono, int aforoMaximo) {
        super(nombre, direccion, telefono, aforoMaximo);
    }

    @Override
    public boolean admiteSocios() {
        return this.socios.size() < (this.aforoMaximo * 90 / 100);
    }

    @Override
    public double calcularRecaudacionMensual() {
        double total = 0;
        for (Socio s : socios) {
            total += 30 + (s.isTieneNutricion() ? 15 : 0);
        }
        return total;
    }
}
