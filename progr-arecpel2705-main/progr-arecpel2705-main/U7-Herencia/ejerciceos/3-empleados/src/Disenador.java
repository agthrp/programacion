public class Disenador extends Empleado {
    private String software;

    public Disenador(String nombre, String apellidos, double salarioBase, String software) {
        super(nombre, apellidos, salarioBase);
        this.software = software;
    }

    public String getSoftware() {
        return this.software;
    }

    public String disenar() {
        return String.format("%s esta diseñando con %s",
                getNombre(), this.software);
    }
}
