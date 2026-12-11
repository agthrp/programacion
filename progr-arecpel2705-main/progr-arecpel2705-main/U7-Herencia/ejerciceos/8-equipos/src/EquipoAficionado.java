public class EquipoAficionado {
    private double cuotaSocio;

    public EquipoAficionado(String nombre, String ciudad, List<Jugador> jugadores, double cuotaSocio) {
        super(nombre, ciudad, jugadores);
        this.cuotaSocio = cuotaSocio;
    }

    public EquipoAficionado(String nombre, double cuotaSocio) {
        this(nombre, nombre, new ArrayList<>(), cuotaSocio);
    }

    public double getCuotaSocio() {
        return this.cuotaSocio;
    }

    public void mostrarCuota() {
        System.out.println(String.format("La cuota de socio del equipo %s es de %.2f€/mes.", this.getNombre(), this.cuotaSocio));
    }
}
