public class Gimnasio24horas extends Gimnasio {

    public Gimnasio24horas(String nombre, String direccion, String telefono, int aforoMaximo) {
        super(nombre, direccion, telefono, aforoMaximo);
    }

    @Override
    public boolean admiteSocios() {
        return this.socios.size() < this.aforoMaximo;
    }

    @Override
    public double calcularRecaudacionMensual() {
        double total = 0;
        for (Socio s : socios) {
            total += 40 + 5 + (s.isTieneNutricion() ? 15 : 0);
        }
        return total;
    }
}
