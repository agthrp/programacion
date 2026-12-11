public class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return this.numeroCuenta;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public String consultarSaldo() {
        return String.format("Cuenta: %s - Titular: %s - Saldo: %s", 
            this.numeroCuenta, this,titular, this.saldo
        );
    }
}
