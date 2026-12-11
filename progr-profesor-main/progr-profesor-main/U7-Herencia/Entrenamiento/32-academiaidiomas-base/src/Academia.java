import java.util.List;

public class Academia {

    // Atributos
    private String nombre;
    private List<Curso> cursos;

    // Constructor
    public Academia(String nombre) {
        // COMPLETAR (escribe tu código aquí)
    }

    // Añade un curso presencial a la academia
    public void agregaCursoPresencial(String codigo, String idioma,
            int numeroMaximoAlumnos,
            int duracionSemanas, String aula,
            String horario) {
        // COMPLETAR (escribe tu código aquí)
    }

    // Añade un curso online a la academia
    public void agregaCursoOnline(String codigo, String idioma,
            int numeroMaximoAlumnos,
            int duracionSemanas, String plataforma) {
        // COMPLETAR (escribe tu código aquí)
    }

    // Añade un curso intensivo a la academia
    public void agregaCursoIntensivo(String codigo, String idioma,
            int numeroMaximoAlumnos,
            int duracionSemanas, int horasDiarias) {
        // COMPLETAR (escribe tu código aquí)
    }

    // Devuelve una cadena con todos los cursos de la academia
    // utilizando un bucle for-each
    public String muestraCursos() {
        // COMPLETAR (escribe tu código aquí)
        return "";
    }

    // Comprueba si existe un curso con el código indicado.
    public boolean existeCurso(String codigoCurso) {
        // COMPLETAR (escribe tu código aquí)
        return false;
    }

    // Comprueba si un curso tiene plazas disponibles. Lanza una excepción si el
    // curso no existe.
    public boolean cursoConPlazasDisponibles(String codigoCurso) throws Exception {
        // COMPLETAR (escribe tu código aquí)
        return false;
    }

    // Comprueba si un alumno con el número de expediente indicado está matriculado
    // en el curso indicado. Lanza una excepción si el curso no existe.
    public boolean existeAlumnoEnCurso(String codigoCurso, String numeroExpediente) throws Exception {
        // COMPLETAR (escribe tu código aquí)
        return false;
    }

    // Devuelve la descripción de un curso. Lanza una excepción si el curso no
    // existe.
    public String descripcionCurso(String codigoCurso) throws Exception {
        // COMPLETAR (escribe tu código aquí)
        return "";
    }

    // Matricula un alumno en el curso indicado.
    // Comprueba que el curso existe, que hay plazas y que el alumno
    // no está ya matriculado antes de llamar al método de matriculación.
    // Lanza una excepción si el curso no existe.
    public void matriculaAlumno(String codigoCurso, String numeroExpediente, String nombre, String apellidos,
            String nivelIdioma, boolean tieneTutoria) throws Exception {
        // COMPLETAR (escribe tu código aquí)
    }

    // Devuelve una cadena con los alumnos del curso indicado.
    // Lanza una excepción si el curso no existe.
    public String muestraAlumnosDeCurso(String codigoCurso) throws Exception {
        // COMPLETAR (escribe tu código aquí)
        return "";  
    }

    // Devuelve el precio de matrícula de un alumno en un curso.
    // Lanza una excepción si el curso o el alumno no existen.
    public String consultaPrecioMatricula(String codigoCurso, String numeroExpediente) throws Exception {
        // COMPLETAR (escribe tu código aquí)
        return "";
    }

    // Devuelve la recaudación total de un curso.
    // Lanza una excepción si el curso no existe.
    public String consultaRecaudacionDeCurso(String codigoCurso) throws Exception {
        // COMPLETAR (escribe tu código aquí)
        return "";
    }

    // Devuelve la descripción de un curso.
    // Lanza una excepción si el curso no existe.
    public String descripcionDeCurso(String codigoCurso) throws Exception {
        // COMPLETAR (escribe tu código aquí)
        return "";
    }

    // Busca un curso por código. Devuelve null si no existe.
    // Utiliza stream.filter para filtrar los cursos por código y devuelve el
    // primero resultado si hay exactamente uno, o null en caso contrario.
    private Curso buscaCursoPorCodigo(String codigo) {
        Curso curso = null;
        List<Curso> filtrados = this.cursos.stream().filter(c -> c.getCodigo().equals(codigo)).toList();
        if (filtrados.size() == 1) {
            curso = filtrados.getFirst();
        }
        return curso;
    }
}