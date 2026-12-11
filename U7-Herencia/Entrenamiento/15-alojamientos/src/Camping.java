public class Camping extends Alojamiento {
    private boolean admiteMascotas;

    public Camping(String nombre, String localidad, double precioPorNoche,
            boolean admiteMascotas) {
        super(nombre, localidad, precioPorNoche);
        this.admiteMascotas = admiteMascotas;
    }

    public boolean isAdmiteMascotas() {
        return this.admiteMascotas;
    }

    @Override
    public String toString() {
        String mascotas = this.admiteMascotas ? "sí" : "no";
        return String.format("%s - %s - %.2f€/noche - mascotas: %s", super.nombre, super.localidad,
                super.precioPorNoche, mascotas);
    }

    @Override
    public double calcularCosteEstancia(int noches) {
        double costeBase = super.precioPorNoche * noches;
        return costeBase - (costeBase * 15 / 100);
    }
}