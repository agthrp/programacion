public class Producto {
    private String codigo;
    private String descripcion;
    private double coste;
    private double precio;

    public Producto(String codigo, String descripcion, double coste, double precio) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.coste = coste;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getCoste() {
        return coste;
    }

    public double getPrecio() {
        return precio;
    }

    public String info() {
        // Implementar
        return String.format("Codigo: %s - Descripcion: %s - Coste: %f - Precio: %f", 
            this.codigo, this.descripcion, this.coste, this.precio
        );
    }
}
