public class Producto {
    // Atributos
    private String nombre;
    private double precio;
    private int stock;

    // Constructor
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Métodos

    public void actualizarPrecio(double nuevoPrecio) {
        this.precio = nuevoPrecio;
    }

    public void vender(int cantidad) {
        if (cantidad <= this.stock) {
            // Sólo se vende si hay suficiente stock
            this.stock -= cantidad;
        }
    }

    public void reponer(int cantidad) {
        this.stock += cantidad;
    }

    public String info() {
        return String.format("Producto: %s, Precio: %.2f, Stock: %d", this.nombre, this.precio, this.stock);
    }
}