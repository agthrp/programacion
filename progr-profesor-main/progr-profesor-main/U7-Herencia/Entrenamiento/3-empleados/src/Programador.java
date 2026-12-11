public class Programador extends Empleado {
    private String lenguajePrincipal;

    public Programador(String nombre, String apellidos,
            double salarioBase, String lenguajePrincipal) {
        super(nombre, apellidos, salarioBase);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return this.lenguajePrincipal;
    }

    public String programar() {
        return String.format("%s está programando en %s.", getNombre(), this.lenguajePrincipal);
    }
}