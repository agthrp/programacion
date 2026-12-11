public class Libro {
    // Atributos
    private String titulo;
    private String autor;
    private int paginas;
    private boolean prestado;

    // Constructor
    public Libro(String titulo, String autor, int paginas, boolean prestado) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.prestado = prestado;
    }

    // Métodos

    public void prestar() {
        // Si el condicional sólo tiene una línea, se puede escribir sin llaves (no lo recomiendo, pero es válido)
        if (!this.prestado)
            // Solo prestar si no está ya prestado
            this.prestado = true;
    }

    public void devolver() {
        // Si el condicional sólo tiene una línea, se puede escribir sin llaves (no lo recomiendo, pero es válido)
        if (this.prestado)
            // Solo devolver si está prestado
            this.prestado = false;
    }

    public boolean estaPrestado() {
        return this.prestado;
    }

    public String info() {
        return String.format("Libro: %s, Autor: %s, Páginas: %d, Prestado: %b", this.titulo, this.autor, this.paginas,
                this.prestado);
    }
}