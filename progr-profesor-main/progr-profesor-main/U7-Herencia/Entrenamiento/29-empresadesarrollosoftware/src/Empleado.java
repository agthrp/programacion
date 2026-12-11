import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Empleado {
    private String dni;
    private String nombre;
    private String apellidos;
    private int añoContratacion;
    protected List<Proyecto> proyectos;

    private final double SALARIO_BASE = 1500;

    public Empleado(String dni, String nombre, String apellidos, int añoContratacion) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.añoContratacion = añoContratacion;
        this.proyectos = new ArrayList<Proyecto>();
    }

    public double salarioAnual() {
        return this.SALARIO_BASE * 12;
    }

    public abstract double bonusAnual();

    public void asignarProyecto(Proyecto proyecto) throws Exception {
        if (this.proyectos.contains(proyecto)) {
            throw new Exception("El proyecto ya está asignado al empleado.");
        }
        else {
            this.proyectos.add(proyecto);
        }
    }

    protected String textoBasico() {
        return String.format("DNI: %s - Nombre: %s - Apellidos: %s - Año: %d", 
            this.dni,
            this.nombre,
            this.apellidos,
            this.añoContratacion
        );
    }

    private String textoProyectos() {
        String texto = "PROYECTOS\n";
        for (Proyecto proyecto : this.proyectos) {
            texto += proyecto.toString();
            texto += "\n";
        }
        return texto;
    }

    private String textoSalarioYBonus() {
        return String.format("Salario anual: %f - Bonus: %f",
            this.salarioAnual(),
            this.bonusAnual()
        );
    }

    @Override
    public String toString() {
        return textoBasico() + "\n" + textoProyectos() + "\n" + textoSalarioYBonus();
    }

    protected int calculoAntiguedad() {
        return LocalDate.now().getYear() - this.añoContratacion;
    }
}
