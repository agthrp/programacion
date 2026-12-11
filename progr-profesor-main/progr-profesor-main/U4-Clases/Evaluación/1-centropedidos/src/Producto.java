public class Producto {
    // Atributos
    private String nombre;
    private int precio;
    private int stock;

    // Constructor
    public Producto(String nombre, int precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Métodos

    public int getPrecio() {
        return this.precio;
    }   

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public boolean hayStockSuficiente(int cantidad) {
        return this.stock >= cantidad;
    }

    public String info() {
        return String.format("Nombre: %s | Precio: %s |  Stock: %d |", this.nombre, this.precio, this.stock);
    }
}