import java.time.LocalDateTime;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        // Creamos un cliente
        System.out.print("Dime tu nombre:");
        String nombreCliente = scanner.nextLine();

        System.out.print("Dime tu edad:");
        int edadCliente = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Dime tu correo electronico:");
        String correoElectronico = scanner.nextLine();

        Cliente cliente = new Cliente(nombreCliente, edadCliente, correoElectronico);

        System.out.println(cliente.info());

        if (cliente.esMayorDeEdad()) {
            System.out.println("Es mayor de edad");
        } else {
            System.out.println("No es mayor de edad");
        }

        cliente.setCorreoElectronico("prueba@hotmail.com");

        System.out.println(cliente.info());

        // Creamos un producto
        Producto producto = new Producto("Manzana", 12, 100);

        System.out.println(producto.info());

        // CAMBIAR PRECIO
        System.out.print("Cambia el precio:");
        int nuevoPrecio = scanner.nextInt();
        scanner.nextLine();

        producto.setPrecio(nuevoPrecio);

        System.out.println(producto.info());

        Pedido pedido = new Pedido(cliente, producto, LocalDateTime.now(), 5);

        if (pedido.puedeRealizarse()) {
            System.out.println("El pedido se puede realizar");
        } else {
            System.out.println("El pedido no se puede realizar");
        }   

        System.out.println("El importe del pedido es: " + pedido.importe());

        System.out.println(pedido.info());

        scanner.close();
    }
}
