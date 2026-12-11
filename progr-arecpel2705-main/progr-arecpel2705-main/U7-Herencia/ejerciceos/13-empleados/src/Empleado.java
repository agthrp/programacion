public class Empleado {
    protected int id;
    protected String nombre;
    protected double salarioBase;

    public  Empleado(int id, String nombre, double salarioBase) {
        this.id = id;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public int getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getSalarioBase() {
        return this.salarioBase;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %.2f €/mes", 
            this.id,
            this.nombre,
            this.salarioBase
        );
    }

    public  double calcularSalarioAnual() {
        return this.salarioBase * 12;
    }
}
