import java.time.LocalDateTime;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime tu nombre");
        String nombreCliente = sc.nextLine();

        System.out.println("Dime tu edad");
        int edadCliente = sc.nextInt();
        sc.nextLine();

        System.out.println("Dime tu correo");
        String correoCliente = sc.nextLine();

        Cliente cliente1 = new Cliente(nombreCliente, edadCliente, correoCliente);

        System.out.println("--Productos--");
        System.out.println("Pepino");
        System.out.println("Tomate");
        System.out.println("Pimiento");
        String nombreProducto = sc.nextLine();

        double precioProducto = 0;
        if (nombreProducto.equals("pepino")) {
            precioProducto = 1.49;
        } else if (nombreProducto.equals("tomate")) {
            precioProducto = 2;
        } else if (nombreProducto.equals("pimiento")) {
            precioProducto = 5;
        } else {
            System.out.println("No está ese producto");
        }

        System.out.println("Dime el número de unidades que quiere");
        int numeroUnidades = sc.nextInt();
        sc.nextLine();

        Producto producto1 = new Producto(nombreProducto, precioProducto, numeroUnidades);

        LocalDateTime fechaHora = LocalDateTime.now();

        
        sc.close();
    }
}
