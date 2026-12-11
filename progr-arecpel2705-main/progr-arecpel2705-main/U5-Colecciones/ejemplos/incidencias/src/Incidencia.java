public class Incidencia {
    // Atributos
    private int codigo;
    private String dni;
    private String descripcion;
    private boolean finalizada;
    private String observaciones;

    public Incidencia(int codigo, String dni, String descripcion) {
        this.codigo = codigo;
        this.dni = dni;
        this.descripcion = descripcion;
        this.finalizada = false;
        this.observaciones = "";
    }

    public int getCodigo() {
        return this.codigo;
    }

    public String getDni() {
        return this.dni;
    }

    public boolean getFinalizada() {
        return this.finalizada;
    }
}