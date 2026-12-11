public class Producto {
    protected String codigo;
    protected String nombre;
    protected double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String  getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public double aplicarDescuento(double porcentaje) {
        return this.precio - (this.precio * porcentaje / 100);  
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %f€", 
            this.codigo,
            this.nombre,
            this.precio
        );
    }
}
