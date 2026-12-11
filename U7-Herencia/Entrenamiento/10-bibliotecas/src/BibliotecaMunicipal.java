public class BibliotecaMunicipal extends Biblioteca {
    private String horario;

    public BibliotecaMunicipal(String nombre, String localidad,
            String horario) {
        super(nombre, localidad);
        this.horario = horario;
    }

    public BibliotecaMunicipal(String nombre, String horario) {
        super(nombre);
        this.horario = horario;
    }

    public String getHorario() {
        return this.horario;
    }

    public String mostrarHorario() {
        return String.format("La biblioteca %s abre en el siguiente horario: %s.", getNombre(), getHorario());
    }
}