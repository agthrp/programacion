public class CuentaAhorro extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorro(String numeroCuenta, String titular, double saldo, double tasaInteres) {
        super(numeroCuenta, titular, saldo);
        this.tasaInteres = tasaInteres;
    }

    public double getTasaInteres() {
        return this.tasaInteres;
    }

    public double calcularInteres() {
        return getSaldo() * this.tasaInteres / 100;
    }

    public String calcularInteresAnual() {
        return String.format("Interés anual de\r\n" + //
                        "la cuenta %s: %f€", 
                        getNumeroCuenta(), calcularInteres()
                    );
    }
}
