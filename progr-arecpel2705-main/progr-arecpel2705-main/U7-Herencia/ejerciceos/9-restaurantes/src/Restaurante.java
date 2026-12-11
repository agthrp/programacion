import java.util.ArrayList;
import java.util.List;

public class Restaurante {
    private String nombre;
    private String direccion;
    private List<Plato> carta;

    public Restaurante(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.carta = new ArrayList<>();
    }

    public Restaurante(String nombre) {
        this(nombre, "Sin dirección");
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public List<Plato> getCarta() {
        return this.carta;
    }

    // todo lo que sea añadir a una lista es void
    public void añadirPlato(Plato p) {
        this.carta.add(p);
    }

    // IMPORTANTE
    public String mostrarCarta() {
        StringBuilder sb = new StringBuilder(); // lo construimos
        sb.append("Carta de ").append(this.nombre).append(":\n"); // pegamos cada cosa
        for (Plato plato : carta) {
            sb.append(plato.mostrarPlato()).append("\n"); // bucle para que recorra toda la lista
        }
        return sb.toString(); // con toString para que devuelva un String normal
    }

    // IMPORTANTE
    public int obtenerNumeroPlatos() {
        return this.carta.size();
    }
}
