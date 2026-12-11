public class Consultor extends Empleado {
    // private final double SALARIO_BASE_CONSULTOR = 500;

    public Consultor(String dni, String nombre, String apellidos, int añoContratacion) {
        super(dni, nombre, apellidos, añoContratacion);
    }

    @Override
    public double bonusAnual() {
        double bonus = 10000;
        if (super.proyectos.size() > 0) {
            bonus += proyectos.size() * 2000;
        }
        return bonus;
    }

    @Override
    public double salarioAnual() {
        return 5000 * 12 + bonusAnual();
    }
}
