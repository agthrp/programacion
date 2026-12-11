public class Ordenador extends Producto {
    private int ram;
    private int almacenamiento;

    public Ordenador(String codigo, String nombre, double precio, int ram, int almacenamiento) {
        super(codigo, nombre, precio);
        this.ram = ram;
        this.almacenamiento = almacenamiento;
    }

    public int getRam() {
        return this.ram;
    }

    public int getAlmacenamiento() {
        return this.almacenamiento;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %f - RAM: %s - Almacenamiento: %s", 
            super.codigo,
            super.nombre,
            super.precio,
            this.ram,
            this.almacenamiento
        );
    }
}
