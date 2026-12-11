import java.util.ArrayList;
import java.util.List;

public class Academia {

    // Atributos
    private String nombre;
    private List<Curso> cursos;

    // Constructor
    public Academia(String nombre) {
        this.nombre = nombre;
        this.cursos = new ArrayList<>();
    }

    // Añade un curso presencial a la academia
    public void agregaCursoPresencial(String codigo, String idioma,
            int numeroMaximoAlumnos,
            int duracionSemanas, String aula,
            String horario) {
        this.cursos.add(new CursoPresencial(codigo, idioma, numeroMaximoAlumnos, duracionSemanas, aula, horario));
    }

    // Añade un curso online a la academia
    public void agregaCursoOnline(String codigo, String idioma,
            int numeroMaximoAlumnos,
            int duracionSemanas, String plataforma) {
        this.cursos.add(new CursoOnline(codigo, idioma, numeroMaximoAlumnos, duracionSemanas, plataforma));
    }

    // Añade un curso intensivo a la academia
    public void agregaCursoIntensivo(String codigo, String idioma,
            int numeroMaximoAlumnos,
            int duracionSemanas, int horasDiarias) {
        this.cursos.add(new CursoIntensivo(codigo, idioma, numeroMaximoAlumnos, duracionSemanas, horasDiarias));
    }

    // Devuelve una cadena con todos los cursos de la academia
    // utilizando un bucle for-each
    public String muestraCursos() {
        StringBuilder sb = new StringBuilder();
        if (this.cursos.isEmpty()) {
            sb.append(String.format("La academia %s no tiene cursos.\n", this.nombre));
        } else {
            sb.append(String.format("Cursos de la academia %s:\n", this.nombre));
            for (Curso curso : this.cursos) {
                sb.append(String.format("  %s\n", curso.toString()));
            }
        }
        return sb.toString();
    }

    // Comprueba si existe un curso con el código indicado.
    public boolean existeCurso(String codigoCurso) {
        return this.buscaCursoPorCodigo(codigoCurso) != null;
    }

    // Comprueba si un curso tiene plazas disponibles. Lanza una excepción si el
    // curso no existe.
    public boolean cursoConPlazasDisponibles(String codigoCurso) throws Exception {
        boolean resultado = false;
        Curso curso = this.buscaCursoPorCodigo(codigoCurso);
        if (curso == null) {
            // El curso no existe en la academia
            throw new Exception(String.format("El curso con código %s no existe en la academia.", codigoCurso));
        } else {
            resultado = curso.tienePlazasDisponibles();
        }
        return resultado;
    }

    // Comprueba si un alumno con el número de expediente indicado está matriculado
    // en el curso indicado. Lanza una excepción si el curso no existe.
    public boolean existeAlumnoEnCurso(String codigoCurso, String numeroExpediente) throws Exception {
        boolean resultado = false;
        Curso curso = this.buscaCursoPorCodigo(codigoCurso);
        if (curso == null) {
            // El curso no existe en la academia
            throw new Exception(String.format("El curso con código %s no existe en la academia.", codigoCurso));
        } else {
            resultado = curso.buscarAlumnoPorExpediente(numeroExpediente) != null;
        }
        return resultado;
    }

    // Devuelve la descripción de un curso. Lanza una excepción si el curso no
    // existe.
    public String descripcionCurso(String codigoCurso) throws Exception {
        String resultado = "";
        Curso curso = this.buscaCursoPorCodigo(codigoCurso);
        if (curso == null) {
            // El curso no existe en la academia
            throw new Exception(String.format("El curso con código %s no existe en la academia.", codigoCurso));
        } else {
            resultado = curso.toString();
        }
        return resultado;
    }

    // Matricula un alumno en el curso indicado.
    // Comprueba que el curso existe, que hay plazas y que el alumno
    // no está ya matriculado antes de llamar al método de matriculación.
    // Lanza una excepción si el curso no existe.
    public void matriculaAlumno(String codigoCurso, String numeroExpediente, String nombre, String apellidos,
            String nivelIdioma, boolean tieneTutoria) throws Exception {
        Curso curso = this.buscaCursoPorCodigo(codigoCurso);
        if (curso == null) {
            // El curso no existe en la academia
            throw new Exception(String.format("El curso con código %s no existe en la academia.", codigoCurso));
        } else {
            curso.matriculaAlumno(numeroExpediente, nombre, apellidos, nivelIdioma, tieneTutoria);
        }
    }

    // Devuelve una cadena con los alumnos del curso indicado.
    // Lanza una excepción si el curso no existe.
    public String muestraAlumnosDeCurso(String codigoCurso) throws Exception {
        Curso curso = this.buscaCursoPorCodigo(codigoCurso);
        if (curso == null) {
            // El curso no existe en la academia
            throw new Exception(String.format("El curso con código %s no existe en la academia.", codigoCurso));
        }
        return curso.mostrarAlumnos();
    }

    // Devuelve el precio de matrícula de un alumno en un curso.
    // Lanza una excepción si el curso o el alumno no existen.
    public String consultaPrecioMatricula(String codigoCurso, String numeroExpediente) throws Exception {
        String resultado = "";
        Curso curso = this.buscaCursoPorCodigo(codigoCurso);
        if (curso == null) {
            // El curso no existe en la academia
            throw new Exception(String.format("El curso con código %s no existe en la academia.", codigoCurso));
        } else {
            Alumno alumno = curso.buscarAlumnoPorExpediente(numeroExpediente);
            if (alumno == null) {
                // El alumno no está matriculado en este curso
                throw new Exception(
                        String.format("El alumno con expediente %s no está matriculado en este curso.",
                                numeroExpediente));
            } else {
                resultado = String.format("Precio de matrícula de %s %s en %s: %.2f€", alumno.getNombre(),
                        alumno.getApellidos(),
                        curso.getCodigo(), curso.calcularPrecioMatricula(alumno));
            }
        }
        return resultado;
    }

    // Devuelve la recaudación total de un curso.
    // Lanza una excepción si el curso no existe.
    public String consultaRecaudacionDeCurso(String codigoCurso) throws Exception {
        Curso curso = this.buscaCursoPorCodigo(codigoCurso);
        if (curso == null) {
            // El curso no existe en la academia
            throw new Exception(String.format("El curso con código %s no existe en la academia.", codigoCurso));
        }
        return String.format("Recaudación total del curso %s: %.2f€",
                curso.getCodigo(), curso.calcularRecaudacionTotal());
    }

    // Devuelve la descripción de un curso.
    // Lanza una excepción si el curso no existe.
    public String descripcionDeCurso(String codigoCurso) throws Exception {
        Curso curso = this.buscaCursoPorCodigo(codigoCurso);
        if (curso == null) {
            // El curso no existe en la academia
            throw new Exception(String.format("El curso con código %s no existe en la academia.", codigoCurso));
        }
        return curso.toString();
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