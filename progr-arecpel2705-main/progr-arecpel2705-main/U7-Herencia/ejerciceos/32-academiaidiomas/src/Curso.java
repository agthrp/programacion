import java.util.ArrayList;
import java.util.List;

public abstract class Curso {
    private String codigo;
    private String idioma;
    private int maxAlumnos;
    private String descripcion;
    private List<Alumno> alumnos;

    public Curso(String codigo, String idioma, int maxAlumnos, String descripcion, List<Alumno> alumnos) {
        this.codigo = codigo;
        this.idioma = idioma;
        this.maxAlumnos = maxAlumnos;
        this.descripcion = descripcion;
        this.alumnos = alumnos;
    }

    public double calculoPrecioMatricula() {
        return 0;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }
}
