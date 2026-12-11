public class Producto {
    private String nombre;
    private double precio;
    private int numeroUnidades;

    public Producto(String nombre, double precio, int numeroUnidades) {
        this.nombre = nombre;
        this.precio = precio;
        this.numeroUnidades = numeroUnidades;
    }

    // modificamos el precio
    public void modificarPrecio(double cantidad) {
        precio += cantidad;
    }

    // comprobamos que haya suficiente stock
    public void comprobarStock(int cantidad) {
        if (cantidad > numeroUnidades) {
            System.out.println("No hay suficiente");
        }
    }

    // mensaje de informacion
    public String info() {
        return String.format("Nombre: %s, Precio: %s, Número de unidades en stock: %s", 
            this.nombre, this.precio, this.numeroUnidades
        );
    }
}
