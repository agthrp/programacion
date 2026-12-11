public class Medico {
    private String nombre;
    private String especialidad;
    private String numeroColegiado;

    public Medico(String nombre, String especialidad, String numeroColegiado) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.numeroColegiado = numeroColegiado;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public String getNumeroColegiado() {
        return this.numeroColegiado;
    }

    @Override
    public String toString() {
        return String.format("Dr/Dra %s - %s - Colegiado: %s", 
            this.nombre,
            this.especialidad,
            this.numeroColegiado
        );
    }
}
