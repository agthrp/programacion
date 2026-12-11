public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private int numeroPaginas;

    public Libro(String titulo, String autor, int anioPublicacion,
            int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.numeroPaginas = numeroPaginas;
    }

    public Libro(String titulo, String autor) {
        // Así se reutiliza el otro constructor
        this(titulo, autor, 0, 0);
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getAutor() {
        return this.autor;
    }

    public int getAnioPublicacion() {
        return this.anioPublicacion;
    }

    public int getNumeroPaginas() {
        return this.numeroPaginas;
    }

    public String mostrarFicha() {
        return String.format("Título: %s\nAutor: %s\nAño de publicación: %d\nNúmero de páginas: %d",
                this.getTitulo(), this.getAutor(), this.getAnioPublicacion(), this.getNumeroPaginas());
    }
}
