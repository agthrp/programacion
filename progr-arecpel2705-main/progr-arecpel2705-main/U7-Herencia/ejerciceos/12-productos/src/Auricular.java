public class Auricular  extends Producto {
    private boolean esInalambrico;

    public Auricular(String codigo, String nombre, double precio, boolean esInalambrico) {
        super(codigo, nombre, precio);
        this.esInalambrico = esInalambrico;
    }

    public boolean getEsInalambrico() {
        return this.esInalambrico;
    }

    @Override
    public String toString() {
        String tipo = this.esInalambrico ? "inalámbrico" : "con cable";
        return String.format("%s - %s - %f€ - %s", 
            super.codigo,
            super.nombre,
            super.precio,
            tipo
        );
    }
}
