public class CuentaCorriente extends CuentaBancaria {
    private double limitDescubierto;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double limitDescubierto) {
        super(numeroCuenta, titular, saldo);
        this.limitDescubierto = limitDescubierto;
    }

    public double getLimitDescubierto() {
        return this.limitDescubierto;
    }

    public String domiciliarRecibo() {
        return String.format("recibo domiciliado en la cuenta %s",
                getNumeroCuenta());
    }
}
