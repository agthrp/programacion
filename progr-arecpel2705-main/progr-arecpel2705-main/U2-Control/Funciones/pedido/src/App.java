import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int precioEnvio = 0;

        System.out.println("Dime tu nombre");
        String nombre = sc.nextLine();

        System.out.println("Dime el numero de productos");
        int numProductos = sc.nextInt();
        sc.nextLine();

        System.out.println("Dime el precio unitario");
        int precioUnitario = sc.nextInt();
        sc.nextLine();

        System.out.println("Di el tipo de envío 1.Normal, 2.Rápido, 3.Express");
        int tipoEnvio = sc.nextInt();
        sc.nextLine();

        System.out.println("Dime el código de descuento");
        int codigoDescuento = sc.nextInt();
        sc.nextLine();

        System.out.println("Dime tu edad");
        int edadCliente = sc.nextInt();
        sc.nextLine();

        if (!cantidadValida(numProductos)) {
            
        } else if (!precioValido(precioUnitario)) {

        } else if (!tipoEnvioValido(tipoEnvio)) {

        } else {
            double subTotal = calcularSubTotal(numProductos, precioUnitario);
            double envio = calcularEnvio(tipoEnvio);
            int descuentoCupon = 0;
            if (codigoDescuento % 10 = 0) {

                
            }

            double descuentoJoven = 0;



            double total = calcularTotal(subTotal, envio, cupon, edadCliente);
        }

        sc.close();
    }

    private static boolean cantidadValida(int cantidad) {
        boolean cantidadValida = false;
        if (cantidad < 0) {
            cantidadValida = false;
        } else {
            cantidadValida = true;
        }
        return cantidadValida;
    }

    private static boolean precioValido(double precio) {
        return precio >= 10 && precio <=2000;
        /* boolean precioValido = false;
        if (precio < 10 && precio > 2000) {
            precioValido = false;
        } else {
            precioValido = true;
        }
        return precioValido; */
    }

    private static boolean tipoEnvioValido(int tipoEnvio) {
        return tipoEnvio == 1 || tipoEnvio == 2 || tipoEnvio == 3;
        /* boolean tipoEnvioValido = false;
        if (tipoEnvio >= 1 && tipoEnvio <= 3) {
            tipoEnvioValido = true;
        } else {
            tipoEnvioValido = false;
        }
        return tipoEnvioValido; */
    }

    private static double calcularEnvio(int tipoEnvio) {
        double envio = 0;
        switch (tipoEnvio) {
            case 1:
                envio = 5;
                break;
            case 2:
                envio = 10;
                break;
            case 3:
                envio = 20;
                break;
            default:
                break;
        }
        return envio; 
    }

    private static boolean cuponValido(int cupon) {
        return cupon % 10 == 0;
        
        /* boolean cuponValido = false;
        if (cupon % 10 == 0) {
            cuponValido = true;
        } else {
            cuponValido = false;
        }
        return cuponValido; */
    } 

    private static double calcularSubTotal(int cantidad, double precio) {
        return cantidad * precio;
    }

    private static double calcularTotal(double subTotal, double envio, int cupon, int edadCliente) {
        double descuentoJoven = 0;
        if (edadCliente < 25) {
            descuentoJoven = subTotal / 100 * 5;
        }
        return subTotal + envio - cupon - descuentoJoven;
    }
}
