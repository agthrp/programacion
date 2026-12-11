public class Pez extends Animal {
    private boolean esAguaDulce;

    public Pez(String nombre, String especie, int edad,
            boolean esAguaDulce) {
        super(nombre, especie, edad);
        this.esAguaDulce = esAguaDulce;
    }

    public boolean isEsAguaDulce() {
        return this.esAguaDulce;
    }

    public String nadar() {
        String tipoAgua = this.esAguaDulce ? "dulce" : "salada";
        return String.format("%s está nadando en agua %s.", getNombre(), tipoAgua);
    }
}