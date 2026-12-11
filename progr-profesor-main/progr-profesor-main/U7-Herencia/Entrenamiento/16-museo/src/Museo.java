import java.util.ArrayList;
import java.util.List;

public class Museo {
    private String nombre;
    private String ciudad;
    private List<ObraDeArte> coleccion;

    public Museo(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.coleccion = new ArrayList<>();
    }

    public Museo(String nombre) {
        this(nombre, "Sin ciudad");
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public void agregarObra(ObraDeArte o) {
        this.coleccion.add(o);
    }

    public String mostrarColeccion() {
        // Usamos StringBuilder para construir la cadena de texto de forma eficiente
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Colección del museo %s:%n", this.nombre));
        for (ObraDeArte o : this.coleccion) {
            sb.append(String.format("  %s%n", o));
        }
        return sb.toString();
    }

    public double calcularSeguroTotal() {
        double total = 0;
        for (ObraDeArte o : this.coleccion) {
            total += o.calcularSeguro();
        }
        return total;
    }

    public String mostrarSeguroPorObra() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Seguro por obra del museo %s:%n", this.nombre));
        for (ObraDeArte o : this.coleccion) {
            sb.append(String.format("  %s -> %.2f€%n",
                    o.getTitulo(), o.calcularSeguro()));
        }
        return sb.toString();
    }
}