public class App {
    public static void main(String[] args) throws Exception {
        CuentaCorriente c1 = new CuentaCorriente("Ana", "ES001", 1000);
        System.out.println(c1.info());
        c1.ingresar(200);
        c1.ingresar(-50); // No debería hacer nada
        c1.retirar(5000); // No debería hacer nada
        if (c1.getSaldo() >= 100) {
            // Forma correcta de retirar dinero
            c1.retirar(100);
        }
        System.out.println(c1.info());


        CuentaCorriente c2 = new CuentaCorriente("Pepe", "ES002", 500);
        CuentaCorriente c3 = new CuentaCorriente("Pepe", "ES002", 500);
        CuentaCorriente c4 = c2;

        // Comprueba qué referencias apuntan al mismo objeto
        if (c2 == c3) {
            System.out.println("Las referencias apuntan al mismo objeto");
        } else {
            System.out.println("Las referencias apuntan a objetos distintos");
        }   

        if (c2 == c4) {
            System.out.println("Las referencias apuntan al mismo objeto");
        } else {
            System.out.println("Las referencias apuntan a objetos distintos");
        }
    }
}
