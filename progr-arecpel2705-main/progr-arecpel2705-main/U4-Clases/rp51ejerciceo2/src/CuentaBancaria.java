public class CuentaBancaria {
    // Atributos
    private String titular;
    private double saldo;

    // Constructor
    public CuentaBancaria(String tit, double sal) {
        titular = tit;
        saldo = sal;
    }

    // Métodos
    public void ingresar(double cantidad) {
        if (cantidad >= 0) {
            saldo += cantidad;
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
