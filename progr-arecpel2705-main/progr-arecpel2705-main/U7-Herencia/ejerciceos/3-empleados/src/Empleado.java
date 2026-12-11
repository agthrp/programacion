public class Empleado {
    private String nombre;
    private String apellidos;
    private double salarioBase;

    public Empleado(String nombre, String apellidos, double salarioBase) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.salarioBase = salarioBase;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public String fichar() {
        return String.format("%s %s ha fichado",
                this.nombre, this.apellidos);
    }
}
