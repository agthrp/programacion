public class Pez extends Animal {
    private boolean esAguaDulce;

    public Pez(String nombre, String especie, int edad, boolean esAguaDulce) {
        super(nombre, especie, edad);
        this.esAguaDulce = esAguaDulce;
    }

    public boolean getEsAguaDulce() {
        return this.esAguaDulce = esAguaDulce;
    }

    public String nadar() {
        String tipoAgua;
        if (esAguaDulce = true) {
            tipoAgua = "dulce";
        } else {
            tipoAgua = "salada";
        }
        return String.format("%s esta nadando en agua %s", getNombre(), tipoAgua);
    }
}
