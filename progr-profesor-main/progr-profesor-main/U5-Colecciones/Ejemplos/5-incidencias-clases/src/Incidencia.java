public class Incidencia {
    // Atributos
    private int codigo;
    private String dni;
    private String descripcion;
    private boolean finalizada;
    private String observaciones;

    // Constructor
    public Incidencia(int codigo, String dni, String descripcion) {
        this.codigo = codigo;
        this.dni = dni;
        this.descripcion = descripcion;
        this.finalizada = false;
        this.observaciones = "";
    }

    // Métodos

    public int getCodigo() {
        return this.codigo;
    }

    public String getDni() {
        return this.dni;
    }

    public boolean getFinalizada() {
        return this.finalizada;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void resuelve(String observaciones) {
        this.observaciones = observaciones;
        this.finalizada = true;
    }

    public String info() {
        String finalizadaTexto = this.finalizada ? "Finalizada" : "No finalizada";
        return String.format("%s - %s - %s - %s - %s", this.codigo, this.dni, this.descripcion, finalizadaTexto, this.observaciones);
    }
}
