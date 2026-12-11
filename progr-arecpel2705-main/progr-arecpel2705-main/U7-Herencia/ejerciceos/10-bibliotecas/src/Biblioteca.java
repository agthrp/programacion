import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private String localidad;
    private List<Socio> socios;
    private List<String> libros;

    // constructor que inicializa las listas
    public Biblioteca(String nombre, String localidad) {
        this.nombre = nombre;
        this.localidad = localidad;
        this.socios = new ArrayList<>();
        this.libros = new ArrayList<>();
    }

    // constructor reducido
    public Biblioteca(String nombre) {
        this(nombre, "sin localidad");
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getLocalidad() {
        return this.localidad;
    }

    public List<Socio> getSocio() {
        return this.socios;
    }

    public List<String> getLibros() {
        return this.libros;
    }

    
}
