public class Libro {
    // Atributos
    private String titulo;
    private int añoPublicacion;
    private Autor autor;

    public Libro(String titulo, int añoPublicacion, Autor autor) {
        this.titulo = titulo;
        this.añoPublicacion = añoPublicacion;
        this.autor = autor;
    }

    public String info() {
        return String.format("Titulo: %s - Año de publicación: %d - Autor: %s", 
            this.titulo,
            this.añoPublicacion,
            this.autor.info()
        );
    }
}
