public class CuentaAhorro extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorro(String numeroCuenta, String titular,
            double saldo, double tasaInteres) {
        super(numeroCuenta, titular, saldo);
        this.tasaInteres = tasaInteres;
    }

    public double getTasaInteres() {
        return this.tasaInteres;
    }

    public String calcularInteresAnual() {
        double interes = getSaldo() * this.tasaInteres / 100;
        return String.format("Interés anual de la cuenta %s: %.2f€", getNumeroCuenta(), interes);
    }
}