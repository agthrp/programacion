public abstract class ObraDeArte {
    private String titulo;
    private String autor;
    private int anio;
    private double valorEstimado;

    public ObraDeArte(String titulo, String autor, int anio,
            double valorEstimado) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.valorEstimado = valorEstimado;
    }

    public ObraDeArte(String titulo, String autor, int anio) {
        this(titulo, autor, anio, 0.0);
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getAutor() {
        return this.autor;
    }

    public int getAnio() {
        return this.anio;
    }

    public double getValorEstimado() {
        return this.valorEstimado;
    }

    public abstract double calcularSeguro();

    @Override
    public String toString() {
        return String.format("%s - %s (%d)",
                this.titulo, this.autor, this.anio);
    }
}