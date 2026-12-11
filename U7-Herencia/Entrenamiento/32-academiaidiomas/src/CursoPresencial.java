public class CursoPresencial extends Curso {

    // Atributos específicos
    private String aula;
    private String horario;

    // Constructor
    public CursoPresencial(String codigo, String idioma, int numeroMaximoAlumnos,
            int duracionSemanas, String aula, String horario) {
        super(codigo, idioma, numeroMaximoAlumnos, duracionSemanas);
        this.aula = aula;
        this.horario = horario;
    }

    // Precio base: 200€. Si tiene tutoría: +50€.
    // No sobrescribe obtenerDescripcion() de forma completa,
    // sino que la amplía usando super.obtenerDescripcion().
    @Override
    public double calcularPrecioMatricula(Alumno a) {
        double precio = 200.0;
        if (a.isTieneTutoria()) {
            precio += 50.0;
        }
        return precio;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s - Aula: %s - Horario: %s",
                super.toString(), this.aula, this.horario);
    }
}