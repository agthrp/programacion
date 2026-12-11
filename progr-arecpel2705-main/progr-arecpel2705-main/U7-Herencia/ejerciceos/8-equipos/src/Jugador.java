public class Jugador {
    private String nombre;
    private int edad;
    private int dorsal;

    public Jugador(String nombre, int edad, int dorsal) {
        this.nombre = nombre;
        this.edad = edad;
        this.dorsal = dorsal;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public int getDorsal() {
        return this.dorsal;
    }

    public String presentarse() {
        return String.format("Soy %s, tengo %s años y llevo el dorsal %s",
            this.nombre, this.edad, this.dorsal
        );
    }
}
