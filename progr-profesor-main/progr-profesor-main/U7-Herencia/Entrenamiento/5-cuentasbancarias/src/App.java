public class App {
    public static void main(String[] args) {

        CuentaCorriente cc = new CuentaCorriente("ES12 1234 5678 90", 
                                                  "Ana García", 
                                                  1500.00, 300.00);
        System.out.println(cc.consultarSaldo());
        System.out.println(cc.domiciliarRecibo());

        System.out.println("---");

        CuentaAhorro ca = new CuentaAhorro("ES98 8765 4321 01", 
                                            "Luis Martínez", 
                                            5000.00, 2.5);
        System.out.println(ca.consultarSaldo());
        System.out.println(ca.calcularInteresAnual());
    }
}