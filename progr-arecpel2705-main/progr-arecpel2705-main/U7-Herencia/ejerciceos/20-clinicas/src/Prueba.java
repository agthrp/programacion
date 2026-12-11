public class Prueba {
    private String nombre;
    private double coste;
    private int duracionMinutos;

    public Prueba(String nombre, double coste, int duracionMinutos) {
        this.nombre = nombre;
        this.coste = coste;
        this.duracionMinutos = duracionMinutos;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getCoste() {
        return this.coste;
    }

    public int getDuracionMinutos() {
        return this.duracionMinutos;
    }

    @Override
    public String toString() {
        return String.format("%s - %.2f € - %s min", 
            this.nombre,
            this.coste,
            this.duracionMinutos
        );
    }
}
