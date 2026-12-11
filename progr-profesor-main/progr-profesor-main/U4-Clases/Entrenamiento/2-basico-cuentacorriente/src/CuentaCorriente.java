public class CuentaCorriente {
    // Atributos
    private String titular;
    private double saldo;
    private String numeroCuenta;

    // Constructor
    public CuentaCorriente(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    // Métodos

    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            // Sólo se permiten ingresos positivos
            this.saldo += cantidad;
        } else {
            // Nunca debería darse, el programa principal App debería controlar esto
            // Si se diera, todavía no conocemos cómo tratar estos casos de forma apropiada
            // Así que de momento no hacemos nada
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= this.saldo) {
            // Sólo se permite retirar si hay saldo suficiente
            this.saldo -= cantidad;
        } else {
            // Nunca debería darse, el programa principal App debería controlar esto
            // Si se diera, todavía no conocemos cómo tratar estos casos de forma apropiada
            // Así que de momento no hacemos nada
        }
    }

    public double getSaldo() {
        return this.saldo;
    }

    public String info() {
        return String.format("Titular: %s, Número de cuenta: %s, Saldo: %.2f", this.titular, this.numeroCuenta,
                this.saldo);
    }
}
