import java.util.List;

public class EquipoProfesional extends Equipo {
    private double presupuesto;

    public EquipoProfesional(String nombre, String ciudad, double presupuesto) {
        super(nombre, ciudad);
        this.presupuesto = presupuesto;
    }

    public EquipoProfesional(String nombre, double presupuesto) {
        this(nombre, nombre, presupuesto);
    }

    public double getPresupuesto() {
        return this.presupuesto;
    }

    public void mostrarPresupuesto() {
        System.out.println(String.format("El equipo %s tiene un presupuesto de %.2f€.", this.getNombre(), this.presupuesto));
    }
}