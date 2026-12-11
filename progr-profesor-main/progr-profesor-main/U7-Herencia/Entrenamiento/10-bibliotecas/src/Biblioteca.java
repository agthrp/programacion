import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private String localidad;
    private List<Socio> socios;
    private List<String> libros;

    public Biblioteca(String nombre, String localidad) {
        this.nombre = nombre;
        this.localidad = localidad;
        this.socios = new ArrayList<>();
        this.libros = new ArrayList<>();
    }

    public Biblioteca(String nombre) {
        this(nombre, "Sin localidad");
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getLocalidad() {
        return this.localidad;
    }

    public List<Socio> getSocios() {
        return this.socios;
    }

    public List<String> getLibros() {
        return this.libros;
    }

    public void darDeAltaSocio(Socio s) {
        this.socios.add(s);
    }

    public void añadirLibro(String titulo) {
        this.libros.add(titulo);
    }

    public String mostrarSocios() {
        StringBuilder sb = new StringBuilder();
        sb.append("Socios de ").append(this.nombre).append(":\n");
        for (Socio s : this.socios) {
            sb.append(s.mostrarSocio()).append("\n");
        }
        return sb.toString();
    }

    public String mostrarLibros() {
        StringBuilder sb = new StringBuilder();
        sb.append("Libros de ").append(this.nombre).append(":\n");
        for (String libro : this.libros) {
            sb.append("- ").append(libro).append("\n");
        }
        return sb.toString();
    }
}