public class CursoOnline extends Curso {

    // Atributo específico
    private String plataforma;

    // Constructor
    public CursoOnline(String codigo, String idioma, int numeroMaximoAlumnos,
            int duracionSemanas, String plataforma) {
        super(codigo, idioma, numeroMaximoAlumnos, duracionSemanas);
        this.plataforma = plataforma;
    }

    // Getter
    public String getPlataforma() {
        return this.plataforma;
    }

    // Precio base: 120€. Si tiene tutoría: +30€.
    // Si el número de alumnos supera 2/3 del máximo: +10% sobre precio base.
    @Override
    public double calcularPrecioMatricula(Alumno a) {
        double precio = 120.0;
        if (a.isTieneTutoria()) {
            precio += 30.0;
        }
        if (super.alumnos.size() > super.numeroMaximoAlumnos * 2 / 3) {
            precio += 120.0 * 10 / 100;
        }
        return precio;
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format("%s - Plataforma: %s",
                super.toString(), this.plataforma);
    }
}