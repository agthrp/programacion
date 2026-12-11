public class LibroDigital extends Libro {
    private String formatoArchivo;

    public LibroDigital(String titulo, String autor, int anioPublicacion,
            int numeroPaginas, String formatoArchivo) {
        super(titulo, autor, anioPublicacion, numeroPaginas);
        this.formatoArchivo = formatoArchivo;
    }

    public LibroDigital(String titulo, String autor, String formatoArchivo) {
        super(titulo, autor);
        this.formatoArchivo = formatoArchivo;
    }

    public String getFormatoArchivo() {
        return this.formatoArchivo;
    }

    public String descargar() {
        return String.format("Descargando %s en formato %s...",
                this.getTitulo(), this.getFormatoArchivo());
    }
}
