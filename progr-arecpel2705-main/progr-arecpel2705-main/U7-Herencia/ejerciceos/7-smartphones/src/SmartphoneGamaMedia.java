public class SmartphoneGamaMedia extends Smartphone {
    private int bateriaMAh;

    public SmartphoneGamaMedia(String marca, String modelo, int almacenamiento, Camara camara, int bateriaMAh) {
        super(marca, modelo, almacenamiento, camara);
        this.bateriaMAh = bateriaMAh;
    }

    public SmartphoneGamaMedia(String marca, String modelo, int almacenamiento, int bateriaMAh) {
        super(marca, modelo, almacenamiento);
        this.bateriaMAh = bateriaMAh;
    }

    public int getBateriaMAh() {
        return this.bateriaMAh;
    }

    public String activarAhorroBateria() {
        return String.format("Ahorro de bateria activado en %s %s . Batería: %f mAh", 
            getMarca(), getModelo(), this.bateriaMAh
        );
    }
}
