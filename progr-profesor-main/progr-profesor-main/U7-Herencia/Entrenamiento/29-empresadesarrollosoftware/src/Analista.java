public class Analista extends Empleado {

    private final double SALARIO_MENSUAL_EXTRA = 100;
    private final double BONUS = 1000;

    public Analista(String dni, String nombre, String apellidos, int añoContratacion) {
        super(dni, nombre, apellidos, añoContratacion);
    }

    @Override
    public double bonusAnual() {
        double bonus = 0;
        if (super.proyectos.size() > 1) {
            int numeroProyectosParaBonus = super.proyectos.size() - 1;
            bonus = numeroProyectosParaBonus * BONUS;
        }
        return bonus;
    }

    @Override
    public double salarioAnual() {
        double salarioMensualEspecifico = super.calculoAntiguedad() * SALARIO_MENSUAL_EXTRA * 12;
        return super.salarioAnual() + salarioMensualEspecifico + bonusAnual();
    }
}
