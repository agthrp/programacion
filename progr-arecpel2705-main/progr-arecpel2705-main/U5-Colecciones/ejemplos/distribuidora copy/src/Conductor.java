public class Conductor {
    private int codigo;
    private String nombreYApellidos;
    private boolean activo;

    public Conductor(int codigo, String nombreYApellidos) {
        this.codigo = codigo;
        this.nombreYApellidos = nombreYApellidos;
        this.activo = true;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombreYApellidos() {
        return nombreYApellidos;
    }

    public boolean getActivo() {
        return this.activo;
    }

    public void descanso() {
        // Implementar
    }

    public String info() {
        // Implementar
        return "";
    }
}
