public class LibroDigital extends Libro {
    private String formatoArchivo;

    // constructor con todos los atributos
    public LibroDigital(String titulo, String autor, int anioPublicacion, int numeroPaginas, String formatoArchivo) {
        super(titulo, autor, anioPublicacion, numeroPaginas);
        this.formatoArchivo = formatoArchivo;
    }

    // constructor acortado
    public LibroDigital(String titulo, String autor, String formatoArchivo) {
        super(titulo, autor);
        this.formatoArchivo = formatoArchivo;
    }

    public String getFormatoArchivo() {
        return this.formatoArchivo;
    }

    public String descargar() {
        return String.format("Descangando %s en formato %s", 
            getTitulo(), this.formatoArchivo
        );
    }
}
