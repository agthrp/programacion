public class Conductor {
    private int codigo;
    private String nombre;
    private boolean activo;

    public Conductor(int codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.activo = true;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public boolean getActivo() {
        return this.activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        String textoActivo = (this.activo) ? "activo" : "inactivo";
        return String.format("CÓDIGO: %d - NOMBRE: %s - ESTADO: %s ", this.codigo, this.nombre, textoActivo);
    }
}
