public class CursoIntensivo extends Curso {

    // Atributo específico
    private int horasDiarias;

    // Constructor
    public CursoIntensivo(String codigo, String idioma, int numeroMaximoAlumnos,
                          int duracionSemanas, int horasDiarias) {
        super(codigo, idioma, numeroMaximoAlumnos, duracionSemanas);
        this.horasDiarias = horasDiarias;
    }

    // Precio base: 350€. Si tiene tutoría: +80€.
    // Descuento del 5% por cada semana de duración.
    // No sobrescribe obtenerDescripcion(), usa la de la superclase directamente.
    @Override
    public double calcularPrecioMatricula(Alumno a) {
        double precio = 350.0;
        if (a.isTieneTutoria()) {
            precio += 80.0;
        }
        precio -= precio * 5 / 100 * this.getDuracionSemanas();
        return precio;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s - Horas diarias: %d",
                super.toString(), this.horasDiarias);
    }
}