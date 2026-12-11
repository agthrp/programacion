public class Plato {
    private String nombre;
    private double precio;
    private boolean esVegetariano;

    public Plato(String nombre, double precio, boolean esVegetariano) {
        this.nombre = nombre;
        this.precio = precio;
        this.esVegetariano = esVegetariano;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public boolean getEsVegetariano() {
        return this.esVegetariano;
    }

    public String mostrarPlato() {
        return String.format("Nombre:  %s - Precio: %s - " + (this.esVegetariano ? "Vegetariano" : "No Vegetariano"), 
        this.nombre, 
        this.precio
    );
    }
}
