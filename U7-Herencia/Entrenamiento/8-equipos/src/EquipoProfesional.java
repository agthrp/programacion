public class EquipoProfesional extends Equipo {
    private double presupuesto;

    public EquipoProfesional(String nombre, String ciudad,
            double presupuesto) {
        super(nombre, ciudad);
        this.presupuesto = presupuesto;
    }

    public EquipoProfesional(String nombre, double presupuesto) {
        super(nombre);
        this.presupuesto = presupuesto;
    }

    public double getPresupuesto() {
        return this.presupuesto;
    }

    public String mostrarPresupuesto() {
        return String.format("El equipo %s tiene un presupuesto de %.2f€.", getNombre(), this.presupuesto);
    }
}