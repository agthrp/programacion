import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private String nombre;
    private String ciudad;
    private List<Jugador> jugadores;

    // constructorcompleto con listas vacias
    public Equipo(String nombre, String ciudad, List<Jugador> jugadores) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        jugadores = new ArrayList<>();
    }

    // constructor reducido
    public Equipo(String nombre) {
        this(nombre, "Desconocida", new ArrayList<>());
        // para poner lista de jugadores vacia ponemos new arraylist
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    // como añadir algo a una lista
    public void ficharJugador(Jugador j) {
        jugadores.add(j);
    }
}
