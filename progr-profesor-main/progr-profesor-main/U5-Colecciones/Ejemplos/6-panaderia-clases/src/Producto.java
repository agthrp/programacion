public class Producto {
    private String nombre;
    private double precio;
    private int unidadesVendidas;
    private int unidadesDisponibles;

    public Producto(String nombre, double precio, int unidadesDisponibles) {
        this.nombre = nombre;
        this.precio = precio;
        this.unidadesDisponibles = unidadesDisponibles;
        this.unidadesVendidas = 0;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public int getUnidadesVendidas() {
        return this.unidadesVendidas;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void actualizarPrecio(double porcentaje) {
        double precioActual = this.precio;
        double incremento = porcentaje * precioActual / 100;
        double precioConIncremento = precioActual + incremento;
        this.precio = precioConIncremento;
    }

    public String info() {
        return String.format("Producto: %s - Precio: %f - Unidades vendidas: %d - Unidades disponibles: %d", 
            this.nombre, this.precio, this.unidadesVendidas, this.unidadesDisponibles);
    }

    public double totalFacturado() {
        return this.precio * this.unidadesDisponibles;
    }
}
