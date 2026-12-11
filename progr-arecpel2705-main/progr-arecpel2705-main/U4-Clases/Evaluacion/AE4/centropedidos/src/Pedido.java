import java.time.LocalDateTime;

public class Pedido {
    private Cliente cliente;
    private Producto producto;
    private LocalDateTime fechaHora;
    private Producto numeroUnidades;
    private Producto precio;

    public Pedido(Cliente cliente, Producto producto, LocalDateTime fechaHora, Producto numeroUnidades,
            Producto precio) {
        this.cliente = cliente;
        this.producto = producto;
        this.fechaHora = fechaHora;
        this.numeroUnidades = numeroUnidades;
        this.precio = precio;
    }

    /*
    // calculamos el importe total
    public void importeTotal(double precioTotal) {
        precioTotal = (precio) * (numeroUnidades);
    }

    // si se puede realizar o no el pedido
    public void realizarPedido(int cantidad) {
        if (numeroUnidades) {
            System.out.println("No se puede realizar el pedido");
        }
    }
        */

    public void fechaHoraConcreta() {
        fechaHora = LocalDateTime.now();

    }

    // descripcion de todo
    public String info() {
        return String.format("Cliente: %s, Producto: %s, Fecha y hora: %d, Número de Unidades: %s",
                this.cliente, this.producto, this.fechaHora, this.numeroUnidades);
    }
}
