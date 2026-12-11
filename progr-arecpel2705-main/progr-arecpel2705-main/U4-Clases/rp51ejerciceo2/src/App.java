import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        /*
         * Crea una clase llamada CuentaBancaria, con los siguientes
         * atributos y métodos:
         * - String titular. Representa el nombre del titular de la cuenta
         * - double saldo. Representa el saldo disponible de la cuenta
         * - void ingresar (double cantidad). Incrementa el saldo (no ingresos
         * negativos)
         * - void retirar(double cantidad). Reduce el saldo si hay suficiente disponible
         * - double getSaldo(). Devuelve el saldo actual
         * El constructor debe recibir el nombre del titular y el saldo inicial
         * A continuación, en el método main de la clase App crea una cuenta. Realiza un
         * ingreso y muestra el saldo. Realiza un retiro válido y otro que no lo sea.
         * Consulta u muestra elresultado final
         */
        Scanner sc = new Scanner(System.in);

        boolean salir = true;

        System.out.println("Dime tu nombre");
        String nombre = sc.nextLine();

        System.out.println("Dime susaldo inicial");
        double saldoInicial = sc.nextDouble();
        sc.nextLine();

        CuentaBancaria c = new CuentaBancaria(nombre, saldoInicial);
        System.out.println("Se ha creado la cuenta bancaria");

        while (salir) {
            muestraMenu();
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    consultar(c);
                    break;
                case 2:
                    ingresar(sc, c);
                    break;

                case 3:
                    retirar(sc, c);
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    salir = false;
                    break;
                default:
                    System.out.println("No valido");
                    break;
            }
        }

        sc.close();

    }

    private static void muestraMenu() {
        System.out.println("----MENU----");
        System.out.println("1.Consultar");
        System.out.println("2.Ingresar");
        System.out.println("3.Retirar");
        System.out.println("4.Exit");
    }

    private static void consultar(CuentaBancaria c) {
        System.out.println(c.getSaldo());
    }

    private static void ingresar(Scanner sc, CuentaBancaria c) {
        System.out.println("Dime la cantidad que quiere ingresar");
        double cantidad = sc.nextDouble();
        sc.nextLine();
        if (cantidad <= 0) {
            System.out.println("La cantidad debe de ser positiva");
        } else {
            c.ingresar(cantidad);
        }
    }

    private static void retirar(Scanner sc, CuentaBancaria c) {
        System.out.println("Dime la cantidad que quiere retirar");
        double cantidad = sc.nextDouble();
        sc.nextLine();
        if (cantidad > c.getSaldo()) {
            System.out.println("No tiene suficiente saldo");
        } else {
            c.retirar(cantidad);
        }
    }

}
