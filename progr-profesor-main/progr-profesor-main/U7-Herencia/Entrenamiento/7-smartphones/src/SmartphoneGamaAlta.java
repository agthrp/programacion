public class SmartphoneGamaAlta extends Smartphone {
    private int frecuenciaRefresco;

    public SmartphoneGamaAlta(String marca, String modelo,
            int almacenamiento, Camara camara,
            int frecuenciaRefresco) {
        super(marca, modelo, almacenamiento, camara);
        this.frecuenciaRefresco = frecuenciaRefresco;
    }

    public SmartphoneGamaAlta(String marca, String modelo,
            int almacenamiento, int frecuenciaRefresco) {
        super(marca, modelo, almacenamiento);
        this.frecuenciaRefresco = frecuenciaRefresco;
    }

    public int getFrecuenciaRefresco() {
        return this.frecuenciaRefresco;
    }

    public String activarModoJuego() {
        return String.format("Modo juego activado en %s %s a %d Hz.", getMarca(), getModelo(), getFrecuenciaRefresco());
    }
}