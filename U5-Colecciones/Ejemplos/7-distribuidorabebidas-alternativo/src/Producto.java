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
        return this.codigo;
    }

    public double getCoste() {
        return this.coste;
    }

    public double getPrecio() {
        return this.precio;
    }

    @Override
    public String toString() {
        return String.format("CÓDIGO: %s - DESCRIPCIÓN: %s - COSTE: %.2f - PRECIO: %.2f", this.codigo, this.descripcion,
                this.coste, this.precio);
    }
}
