public class Smartphone {
    private String marca;
    private String modelo;
    private int almacenamiento;
    private Camara camara;

    public Smartphone(String marca, String modelo, int almacenamiento,
            Camara camara) {
        this.marca = marca;
        this.modelo = modelo;
        this.almacenamiento = almacenamiento;
        this.camara = camara;
    }

    public Smartphone(String marca, String modelo, int almacenamiento) {
        this(marca, modelo, almacenamiento, new Camara(12, 1.8));
    }

    public String getMarca() {
        return this.marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    public int getAlmacenamiento() {
        return this.almacenamiento;
    }

    public Camara getCamara() {
        return this.camara;
    }

    public String mostrarEspecificaciones() {
        return String.format("Marca: %s\nModelo: %s\nAlmacenamiento: %d GB\nCámara: %d MP - f/%.1f.", 
                             this.marca, this.modelo, this.almacenamiento, 
                             this.camara.getMegapixeles(), this.camara.getAperturaFocal());
    }
}