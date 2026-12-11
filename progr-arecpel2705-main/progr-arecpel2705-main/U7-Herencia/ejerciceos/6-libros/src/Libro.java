public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private int numeroPaginas;

    // constructor
    public Libro(String titulo, String autor, int anioPublicacion, int numeroPaginas){
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.numeroPaginas = numeroPaginas;
    }

    // constructor que inicializa
    public Libro(String titulo, String autor) {
        // abreviatura
        // asi se reutiliza el otro constructor
        this(titulo, autor, 0, 0);
        /*this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = 0;
        this.numeroPaginas = 0;*/ 
    }

    public String getTitulo() {
        return this.titulo = titulo;
    }

    public String getAutor() {
        return this.autor = autor;
    }

    public int getAnioPublicacion() {
        return this.anioPublicacion = anioPublicacion;
    }

    public int getNumeroPaginas() {
        return this.numeroPaginas = numeroPaginas;
    }

    public String mostrarFicha() {
        return String.format("Título: %s - Autor: %s - Año Publicación: %d - Número Páginas: %f", 
            this.titulo, this.autor, this.anioPublicacion, this.numeroPaginas
        );
    }
}
