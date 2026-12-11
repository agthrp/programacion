public class Medico {
    private String codigo;
    private String nombreCompleto;

    // constructor
    public Medico(String codigo, String nombreCompleto) {
        this.codigo = codigo;
        this.nombreCompleto = nombreCompleto;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombreCompleto() {
        return this.nombreCompleto;
    }

    public String info() {
        return String.format("Código: %s - Nombre Completo: %s", 
            this.codigo, this.nombreCompleto
        );
    }
}
