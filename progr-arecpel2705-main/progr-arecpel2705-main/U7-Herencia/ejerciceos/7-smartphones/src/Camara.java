public class Camara {
    private int megapixeles;
    private double aperturaFocal;

    public Camara (int megapixeles, double aperturaFocal) {
        this.megapixeles = megapixeles;
        this.aperturaFocal = aperturaFocal;
    }

    public int getMegapixeles() {
        return this.megapixeles;
    }

    public double getAperturaFocal() {
        return this.aperturaFocal;
    }

    public String hacerFoto() {
        return String.format("Haciendo foto con %s MP y apertura f/ %s",
            this.megapixeles, this.aperturaFocal
        );
    }
}
