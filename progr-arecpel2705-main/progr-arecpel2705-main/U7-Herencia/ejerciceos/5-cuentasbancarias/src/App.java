/* Proyecto 5-cuentasbancarias
Define la siguiente jerarquía de clases para modelar diferentes tipos de cuentas bancarias:
● La clase CuentaBancaria tiene los atributos numeroCuenta (String), titular
(String) y saldo (double). Incluye un constructor con todos los atributos, sus getters
y el método consultarSaldo() que genera el mensaje "Cuenta
[numeroCuenta] - Titular: [titular] - Saldo: [saldo]€".
● La clase CuentaCorriente hereda de CuentaBancaria y añade el atributo
limitDescubierto (double). Incluye un constructor con todos los atributos, su
getter y el método domiciliarRecibo() que genera el mensaje "Recibo
domiciliado en la cuenta [numeroCuenta].".
● La clase CuentaAhorro hereda de CuentaBancaria y añade el atributo
tasaInteres (double). Incluye un constructor con todos los atributos, su getter y el
método calcularInteresAnual() que genera el mensaje "Interés anual de
la cuenta [numeroCuenta]: [interes]€", donde interes se calcula como
saldo * tasaInteres / 100.
En la clase App crea un objeto de cada tipo, muestra su información con
consultarSaldo() y llama al método propio de cada subclase. */

public class App {
    public static void main(String[] args) throws Exception {
        CuentaCorriente cc = new CuentaCorriente("1446874", "EWFWSEF", 100, 410);
        CuentaAhorro ca = new CuentaAhorro("SDFSF", "wefdwef", 155, 521);

        System.out.println(cc.consultarSaldo());
        System.out.println(cc.domiciliarRecibo());

        System.out.println(ca.consultarSaldo());
        System.out.println(ca.calcularInteresAnual());
    }
}
