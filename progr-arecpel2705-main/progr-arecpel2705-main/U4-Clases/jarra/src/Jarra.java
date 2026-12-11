public class Jarra {
    private double capacidad;
    private double contenidoAcutal;

    public Jarra(double capacidad) {
        this.capacidad = capacidad;
        this.contenidoAcutal = 0;
    }

    public Jarra(double capacidad, double contenidoAcutal) {
        this.capacidad = capacidad;
        this.contenidoAcutal = contenidoAcutal;
    }

    public void rellenar() {
        this.contenidoAcutal = this.capacidad;
    }

    public void rellenar(double cantidad) {
        if (this.capacidad - this.contenidoAcutal >= cantidad) {
            this.contenidoAcutal += cantidad;
        }
    }

    public void vertir(double cantidad) {
        if (this.contenidoAcutal >= cantidad) {
            this.contenidoAcutal -= cantidad;
        }
    }

    public double getCapacidad() {
        return this.capacidad;
    }

    public double getContenidoActual() {
        return this.contenidoAcutal;
    }
}
