public class Programador extends Empleado {
    private boolean esProgramadorJava;

    private final double SALARIO_MENSUAL_EXTRA = 50;

    public Programador(String dni, String nombre, String apellidos, int añoContratacion, boolean esProgramadorJava) {
        super(dni, nombre, apellidos, añoContratacion);
        this.esProgramadorJava = esProgramadorJava;
    }

    @Override
    public double bonusAnual() {
        return 0;
    }

    @Override
    public double salarioAnual() {
        double salarioMensualEspecifico = super.calculoAntiguedad() * SALARIO_MENSUAL_EXTRA * 12;
        double extraJava = esProgramadorJava ? 500 : 0;
        return super.salarioAnual() + salarioMensualEspecifico + +extraJava;
    }

    @Override
    protected String textoBasico() {
        return super.textoBasico() + " - Java: %s" + (this.esProgramadorJava ? "Si" : "No"); // mapeo al boolean, en vez de hacer un if else
    }
}