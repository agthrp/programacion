public class SmartphoneGamaMedia extends Smartphone {
    private int bateriaMAh;

    public SmartphoneGamaMedia(String marca, String modelo,
            int almacenamiento, Camara camara,
            int bateriaMAh) {
        super(marca, modelo, almacenamiento, camara);
        this.bateriaMAh = bateriaMAh;
    }

    public SmartphoneGamaMedia(String marca, String modelo,
            int almacenamiento, int bateriaMAh) {
        super(marca, modelo, almacenamiento);
        this.bateriaMAh = bateriaMAh;
    }

    public int getBateriaMAh() {
        return bateriaMAh;
    }

    public String activarAhorroBateria() {
        return String.format("Ahorro de batería activado en %s %s. Batería: %d mAh.", getMarca(), getModelo(),
                getBateriaMAh());
    }
}