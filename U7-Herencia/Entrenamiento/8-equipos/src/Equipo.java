import java.util.List;
import java.util.ArrayList;

public class Equipo {
    private String nombre;
    private String ciudad;
    private List<Jugador> jugadores;

    public Equipo(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.jugadores = new ArrayList<>();
    }

    public Equipo(String nombre) {
        this(nombre, "Desconocida");
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public void ficharJugador(Jugador j) {
        this.jugadores.add(j);
    }

    public String listarJugadores() {
        // Una clase nueva: StringBuilder, que nos ayuda a construir cadenas de texto de forma eficiente y compacta.
        StringBuilder sb = new StringBuilder();
        sb.append("Jugadores del equipo ").append(this.nombre).append(":\n");
        for (Jugador j : this.jugadores) {
            sb.append(j.presentarse()).append("\n");
        }
        return sb.toString();
    }

    public int obtenerNumeroJugadores() {
        return this.jugadores.size();
    }
}