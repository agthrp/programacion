public class Alojamiento {
    protected String nombre;
    protected String localidad;
    protected double precioPorNoche;

    public Alojamiento(String nombre, String localidad,
            double precioPorNoche) {
        this.nombre = nombre;
        this.localidad = localidad;
        this.precioPorNoche = precioPorNoche;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getLocalidad() {
        return this.localidad;
    }

    public double getPrecioPorNoche() {
        return this.precioPorNoche;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %.2f€/noche", this.nombre, this.localidad, this.precioPorNoche);
    }

    public double calcularCosteEstancia(int noches) {
        return this.precioPorNoche * noches;
    }
}