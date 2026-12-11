import java.time.LocalDate;

public class Libro {
    // atributos
    private String titulo;
    private int añoPublicacion;
    private Autor autor; //enlazar con la clase autor

    //constructor
    public Libro(String titulo, int añoPublicacion, Autor autor) {
        this.titulo = titulo;
        this.añoPublicacion = añoPublicacion;
        this.autor = autor; // enlazamos relaciones
    }

    public Libro(String titulo, int añoPublicacion, String autorNombre, String autorNacionalidad) {
        this.titulo = titulo;
        this.añoPublicacion = añoPublicacion;
        this.autor = new Autor(autorNombre, autorNacionalidad);
    }

    public String info() {
        return String.format("Titulo: %s - Año de publicación: %d - Autor: %s", 
        this.titulo, 
        this.añoPublicacion,
        this.autor.info()
    );
    }
}
