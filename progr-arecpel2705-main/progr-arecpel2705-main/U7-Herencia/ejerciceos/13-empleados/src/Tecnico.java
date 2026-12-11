public class Tecnico extends Empleado {
    private String especialidad;

    public Tecnico(int id, String nombre, double salarioBase, String especialidad) {
        super(id, nombre, salarioBase);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %.2f €/mes - Especialidad: %s", 
            super.id,
            super.nombre,
            super.salarioBase,
            this.especialidad
        );
    }
}
