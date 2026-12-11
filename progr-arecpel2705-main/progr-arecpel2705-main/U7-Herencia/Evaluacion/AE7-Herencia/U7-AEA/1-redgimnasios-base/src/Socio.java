public class Socio {
    private String numeroSocio;
    private String nombre;
    private String apellidos;
    private String fechaAlta;
    private boolean tieneNutricion;

    public Socio(String numeroSocio, String nombre, String apellidos, String fechaAlta, boolean tieneNutricion) {
        this.numeroSocio = numeroSocio;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaAlta = fechaAlta;
        this.tieneNutricion = tieneNutricion;
    }

    public String getNumeroSocio() {
        return this.numeroSocio;
    }

    public boolean isTieneNutricion() {
        return tieneNutricion;
    }

    @Override
    public String toString() {
        return String.format(
                "Numero Socio: %S - Nombre: %s - Apellidos: %s - Fecha Alta: %s - Servicio Nutricion"
                        + (this.tieneNutricion ? "tiene" : "no tiene"),
                this.numeroSocio,
                this.nombre,
                this.apellidos,
                this.fechaAlta);
    }
}
