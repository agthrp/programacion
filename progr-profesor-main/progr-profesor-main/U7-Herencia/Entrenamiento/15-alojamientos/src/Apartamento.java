public class Apartamento extends Alojamiento {
    private int habitaciones;
    private boolean tienePiscina;

    public Apartamento(String nombre, String localidad,
            double precioPorNoche, int habitaciones,
            boolean tienePiscina) {
        super(nombre, localidad, precioPorNoche);
        this.habitaciones = habitaciones;
        this.tienePiscina = tienePiscina;
    }

    public int getHabitaciones() {
        return this.habitaciones;
    }

    public boolean isTienePiscina() {
        return this.tienePiscina;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %.2f€/noche - %d habitaciones - piscina: %s", super.nombre, super.localidad,
                super.precioPorNoche, this.habitaciones, this.tienePiscina ? "sí" : "no");
    }
}