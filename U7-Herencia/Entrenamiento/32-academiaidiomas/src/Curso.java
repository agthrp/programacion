import java.util.ArrayList;
import java.util.List;

public abstract class Curso {

    // Atributos
    private String codigo;
    private String idioma;
    protected int numeroMaximoAlumnos;
    private int duracionSemanas;
    protected List<Alumno> alumnos;

    // Constructor
    public Curso(String codigo, String idioma, int numeroMaximoAlumnos,
            int duracionSemanas) {
        this.codigo = codigo;
        this.idioma = idioma;
        this.numeroMaximoAlumnos = numeroMaximoAlumnos;
        this.duracionSemanas = duracionSemanas;
        this.alumnos = new ArrayList<>();
    }

    // Getters
    public String getCodigo() {
        return this.codigo;
    }

    public int getDuracionSemanas() {
        return this.duracionSemanas;
    }

    // Comprueba si el curso tiene plazas disponibles
    public boolean tienePlazasDisponibles() {
        return this.alumnos.size() < this.numeroMaximoAlumnos;
    }

    // Busca un alumno por número de expediente.
    // Devuelve null si no existe. Utiliza un bucle for-each.
    public Alumno buscarAlumnoPorExpediente(String numeroExpediente) {
        Alumno alumno = null;
        List<Alumno> filtrados = this.alumnos.stream().filter(a -> a.getNumeroExpediente().equals(numeroExpediente))
                .toList();
        if (filtrados.size() == 1) {
            alumno = filtrados.getFirst();
        }
        return alumno;
    }

    // Matricula un alumno en el curso.
    // Comprueba internamente que hay plazas y que el alumno no está ya matriculado.
    // Lanza una excepción si no se cumplen las condiciones.
    public void matriculaAlumno(String numeroExpediente, String nombre, String apellidos, String nivelIdioma,
            boolean tieneTutoria) throws Exception {
        if (!this.tienePlazasDisponibles()) {
            // No hay plazas disponibles en el curso
            throw new Exception(String.format("El curso %s no tiene plazas disponibles.", this.codigo));
        } else if (this.buscarAlumnoPorExpediente(numeroExpediente) != null) {
            // El alumno ya está matriculado en este curso
            throw new Exception(
                    String.format("El alumno con expediente %s ya está matriculado en este curso.", numeroExpediente));
        }
        Alumno alumno = new Alumno(numeroExpediente, nombre, apellidos, nivelIdioma, tieneTutoria);
        this.alumnos.add(alumno);
    }

    // Devuelve una cadena con la información de todos los alumnos
    // utilizando un bucle for-each
    public String mostrarAlumnos() {
        StringBuilder sb = new StringBuilder();
        if (this.alumnos.isEmpty()) {
            sb.append(String.format("No hay alumnos matriculados en el curso %s.%n", this.codigo));
        } else {
            sb.append(String.format("Alumnos del curso %s:%n", this.codigo));
            for (Alumno a : this.alumnos) {
                sb.append(String.format("  %s%n", a));
            }
        }
        return sb.toString();
    }

    // Devuelve la recaudación total del curso.
    // Utiliza stream.filter y un bucle for-each con acumulador.
    public double calcularRecaudacionTotal() {
        double total = 0;
        for (Alumno alumno : this.alumnos) {
            total += this.calcularPrecioMatricula(alumno);
        }
        return total;
    }

    // Devuelve el precio de la matrícula de un alumno.
    // Cada tipo de curso implementa su propia lógica.
    public abstract double calcularPrecioMatricula(Alumno alumno);

    // Representación textual
    @Override
    public String toString() {
        return String.format("Código: %s - Idioma: %s - Duración: %d semanas" +
                " - Alumnos: %d/%d",
                this.codigo, this.idioma, this.duracionSemanas,
                this.alumnos.size(), this.numeroMaximoAlumnos);
    }
}