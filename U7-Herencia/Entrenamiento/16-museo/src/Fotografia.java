public class Fotografia extends ObraDeArte {
    private int edicion;

    public Fotografia(String titulo, String autor, int anio,
            double valorEstimado, int edicion) {
        super(titulo, autor, anio, valorEstimado);
        this.edicion = edicion;
    }

    public Fotografia(String titulo, String autor, int anio, int edicion) {
        super(titulo, autor, anio);
        this.edicion = edicion;
    }

    public int getEdicion() {
        return this.edicion;
    }

    @Override
    public double calcularSeguro() {
        return (this.getValorEstimado() * 1 / 100) / this.edicion;
    }

    public String imprimirCopia() {
        return String.format("Imprimiendo copia de %s - Edición de %d copias.",
                this.getTitulo(), this.edicion);
    }
}