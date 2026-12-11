public class Hotel extends Alojamiento {
    private int estrellas;

    public Hotel(String nombre, String localidad, double precioPorNoche,
            int estrellas) {
        super(nombre, localidad, precioPorNoche);
        this.estrellas = estrellas;
    }

    public int getEstrellas() {
        return this.estrellas;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %.2f€/noche - %d estrellas", super.nombre, super.localidad,
                super.precioPorNoche, this.estrellas);
    }

    @Override
    public double calcularCosteEstancia(int noches) {
        double costeBase = super.precioPorNoche * noches;
        return costeBase + (costeBase * 10 / 100);
    }
}