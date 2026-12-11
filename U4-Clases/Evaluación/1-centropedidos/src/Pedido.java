import java.time.LocalDateTime;

public class Pedido {
    // Atributos
    private Cliente cliente;
    private Producto producto;
    private LocalDateTime instante;
    private int unidades;

    // Constructor
    public Pedido(Cliente cliente, Producto manzana, LocalDateTime instante, int unidades) {
        this.cliente = cliente;
        this.producto = manzana;
        this.instante = instante;
        this.unidades = unidades;
    }

    // METODOS

    public int importe() {
        return this.unidades * this.producto.getPrecio();
    }

    public boolean puedeRealizarse() {
        return this.producto.hayStockSuficiente(this.unidades);
    }

    public String info() {
        return String.format("Cliente: %s  | Producto: %s  | Instante: %s  |  Unidades solicitadas: %s",
                this.cliente.info(), this.producto.info(), this.instante, this.unidades);
    }
}