public class Directivo extends Empleado {
    private String departamento;
    private double bonus;

    public Directivo(int id, String nombre, double salarioBase, String departamento, double bonus) {
        super(id, nombre, salarioBase);
        this.departamento = departamento;
        this.bonus = bonus;
    }

    public String getDepartamento() {
        return this.departamento;
    }

    public double getBonus() {
        return this.bonus;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %.2f €/mes - Departamento: %s - Bonus: %.2f €", 
            super.id,
            super.nombre,
            super.salarioBase,
            this.departamento,
            this.bonus
        );
    }

    @Override
    public  double calcularSalarioAnual() {
        double salarioAnualBase = super.salarioBase * 12;
        return salarioAnualBase + bonus;
    }
}
