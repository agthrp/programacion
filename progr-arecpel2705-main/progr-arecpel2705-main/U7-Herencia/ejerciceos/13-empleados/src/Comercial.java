public class Comercial extends Empleado {
    private double comision;

    public Comercial(int id, String nombre, double salarioBase, double comision) {
        super(id, nombre, salarioBase);
        this.comision = comision;
    }

    public double getComision() {
        return this.comision;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %.2f €/mes - Comision: %.2f %", 
            super.id,
            super.nombre,
            super.salarioBase,
            this.comision
        );
    }

    @Override
    public  double calcularSalarioAnual() {
        double salarioAnualBase = super.salarioBase * 12;
        return salarioAnualBase + (salarioAnualBase * this.comision / 100);
    }
}
