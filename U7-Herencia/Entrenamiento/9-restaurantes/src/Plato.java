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

    public boolean isEsVegetariano() {
        return this.esVegetariano;
    }

    public String mostrarPlato() {
        String tipo = this.esVegetariano ? "vegetariano" : "no vegetariano";
        return String.format("%s - %.2f€ [%s]", this.nombre, this.precio, tipo);    
    }
}