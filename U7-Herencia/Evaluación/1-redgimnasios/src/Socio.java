public class Socio {

    // Atributos
    private String numeroSocio;
    private String nombre;
    private String apellidos;
    private String fechaAlta;
    private boolean tieneNutricion;

    // Constructor
    public Socio(String numeroSocio, String nombre, String apellidos,
            String fechaAlta, boolean tieneNutricion) {
        this.numeroSocio = numeroSocio;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaAlta = fechaAlta;
        this.tieneNutricion = tieneNutricion;
    }

    // Getters
    public String getNumeroSocio() {
        return this.numeroSocio;
    }

    public boolean isTieneNutricion() {
        return this.tieneNutricion;
    }

    // Representación textual
    @Override
    public String toString() {
        String nutricion = this.tieneNutricion ? "Sí" : "No";
        return String.format("Socio nº%s - %s %s - Alta: %s - Nutrición: %s", this.numeroSocio, this.nombre,
                this.apellidos, this.fechaAlta, nutricion);
    }
}