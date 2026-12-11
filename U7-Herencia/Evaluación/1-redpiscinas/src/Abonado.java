public class Abonado {

    // Atributos
    private String numeroAbono;
    private String nombre;
    private String apellidos;
    private String fechaAlta;
    private boolean tieneClases;

    // Constructor
    public Abonado(String numeroAbono, String nombre, String apellidos,
            String fechaAlta, boolean tieneClases) {
        this.numeroAbono = numeroAbono;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaAlta = fechaAlta;
        this.tieneClases = tieneClases;
    }

    // Getters
    public String getNumeroAbono() {
        return this.numeroAbono;
    }

    public boolean isTieneClases() {
        return this.tieneClases;
    }

    // Representación textual
    @Override
    public String toString() {
        String clases = this.tieneClases ? "Sí" : "No";
        return String.format("Abonado nº%s - %s %s - Alta: %s - Clases: %s",
                this.numeroAbono, this.nombre, this.apellidos,
                this.fechaAlta, clases);
    }
}