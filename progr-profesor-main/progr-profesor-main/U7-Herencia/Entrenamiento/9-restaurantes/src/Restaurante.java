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

    public void añadirPlato(Plato p) {
        this.carta.add(p);
    }

    public String mostrarCarta() {
        StringBuilder sb = new StringBuilder();
        sb.append("Carta de ").append(this.nombre).append(":\n");
        for (Plato p : this.carta) {
            sb.append(p.mostrarPlato()).append("\n");
        }
        return sb.toString();
    }

    public int obtenerNumeroPlatos() {
        return this.carta.size();
    }
}