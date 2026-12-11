public class Jarra {
    // Atributos
    private double capacidad;
    private double contenidoActual;

    // Constructores

    public Jarra(double capacidad) {
        this.capacidad = capacidad;
        this.contenidoActual = 0;
    }

    public Jarra(double capacidad, double contenidoActual) {
        this.capacidad = capacidad;
        this.contenidoActual = contenidoActual;
    }

    // Métodos

    public void rellenar() {
        // Rellena la jarra completamente
        this.contenidoActual = this.capacidad;
    }

    public void rellenar(double cantidad) {
        if (this.capacidad - this.contenidoActual >= cantidad) {
            // Sólo se rellena si la cantidad que se ha solicitado es menor o igual a la capacidad restante de la jarra
            this.contenidoActual += cantidad;
        }
    }

    public void vertir(double cantidad) {
        if (this.contenidoActual >= cantidad) {
            // Sólo se vierte si la cantidad que se ha solicitado es menor o igual al contenido actual de la jarra
            this.contenidoActual -= cantidad;
        }
    }

    public double vertir() {
        return this.contenidoActual;
    }

    public double getCapacidad() {
        return this.capacidad;
    }

    public double getContenidoActual() {
        return this.contenidoActual;
    }

    public String info() {
        return String.format("Capacidad: %f - Contenido: %f", this.capacidad, this.contenidoActual);
    }
}
