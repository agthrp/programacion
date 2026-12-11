public class Televisor extends Producto {
    private int pulgadas;

    public Televisor(String codigo, String nombre, double precio, int pulgadas) {
        super(codigo, nombre, precio);
        this.pulgadas = pulgadas;
    }

    public int getPulgadas() {
        return this.pulgadas;
    }

    @Override
    public String toString() {
        return String.format("%s - %s - %f€ - %s", 
            super.codigo,
            super.nombre,
            super.precio,
            this.pulgadas
        );
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
         double resultado = super.precio - (super.precio * porcentaje / 100);
        if (this.pulgadas > 50) {
            resultado -= 5; // Descuento de5 para+50 pulgadas
        }
        return resultado;
    }
}
