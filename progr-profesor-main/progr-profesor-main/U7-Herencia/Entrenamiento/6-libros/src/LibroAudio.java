public class LibroAudio extends Libro {
    private int duracionMinutos;

    public LibroAudio(String titulo, String autor, int anioPublicacion,
            int numeroPaginas, int duracionMinutos) {
        super(titulo, autor, anioPublicacion, numeroPaginas);
        this.duracionMinutos = duracionMinutos;
    }

    public LibroAudio(String titulo, String autor, int duracionMinutos) {
        super(titulo, autor);
        this.duracionMinutos = duracionMinutos;
    }

    public int getDuracionMinutos() {
        return this.duracionMinutos;
    }

    public String reproducir() {
        return String.format("Reproduciendo %s - Duración: %d minutos.",
                this.getTitulo(), this.getDuracionMinutos());
    }
}