public class CuentaCorriente extends CuentaBancaria {
    private double limiteDescubierto;

    public CuentaCorriente(String numeroCuenta, String titular,
            double saldo, double limiteDescubierto) {
        super(numeroCuenta, titular, saldo);
        this.limiteDescubierto = limiteDescubierto;
    }

    public double getLimiteDescubierto() {
        return this.limiteDescubierto;
    }

    public String domiciliarRecibo() {
        return String.format("Recibo domiciliado en la cuenta %s.", getNumeroCuenta());
    }
}