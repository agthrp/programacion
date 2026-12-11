public class Pintura extends ObraDeArte {
    private String tecnica;
    private String dimensiones;

    public Pintura(String titulo, String autor, int anio,
            double valorEstimado, String tecnica, String dimensiones) {
        super(titulo, autor, anio, valorEstimado);
        this.tecnica = tecnica;
        this.dimensiones = dimensiones;
    }

    public Pintura(String titulo, String autor, int anio,
            String tecnica, String dimensiones) {
        super(titulo, autor, anio);
        this.tecnica = tecnica;
        this.dimensiones = dimensiones;
    }

    public String getTecnica() {
        return this.tecnica;
    }

    public String getDimensiones() {
        return this.dimensiones;
    }

    @Override
    public double calcularSeguro() {
        return this.getValorEstimado() * 2 / 100;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %s",
                super.toString(), this.tecnica, this.dimensiones);
    }

    public String restaurar() {
        return String.format("Restaurando la pintura %s con técnica %s.",
                this.getTitulo(), this.tecnica);
    }
}