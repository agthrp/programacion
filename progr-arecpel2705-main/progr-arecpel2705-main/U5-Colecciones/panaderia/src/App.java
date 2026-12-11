/* Un familiar nos ha pedido encarecidamente que le implementemos un aplicativo para la
gestión de su panadería. En este primer prototipo sólo contemplaremos el nombre del
producto, su precio unitario, las unidades vendidas y las unidades disponibles. Inicialmente
el catálogo de productos estará vacío siempre tendrá un tamaño de 5. Las opciones que
debe contemplar el aplicativo son las siguientes:
● Añadir producto. Se introducirá el nombre del nuevo producto, su precio unitario y el
total de unidades disponibles. Si el producto ya existe no podrá ser añadido de
nuevo. Siempre se imprimirá un mensaje con el resultado.
● Registrar venta. Se solicitará un producto y un número de unidades, verificando si la
venta es posible (el producto existe y hay unidades de ese producto). Siempre se
imprimirá un mensaje con el resultado.
● Reponer producto. Se solicitará un producto y el número de unidades repuestas,
comprobando que el producto existe y quedan menos de 5 unidades en ese
momento. Siempre se imprimirá un mensaje con el resultado.
● Actualizar precio. Se solicitará un producto y se indicará el nuevo precio. Si el
producto no existe o ya se ha vendido alguna unidad entonces se denegará la
operación. Siempre se imprimirá un mensaje con el resultado.
● Mostrar informe. Se imprimirá por pantalla toda la información disponible, incluido el
total facturado.
● Salir. Finaliza el aplicativo con un mensaje de despedida. */
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int opcion;
        while(opcion != 0) {
            opcion = menu(sc);
            // switch
        }
        sc.close();
    }

    // catalogo
    private static int menu(Scanner sc){
        System.out.println("---Catálogo de Panadería---");
        System.out.println("1. Añadir Producto");
        System.out.println("2. Registrar Venta");
        System.out.println("3. Reponer Producto");
        System.out.println("4. Actualizar Precio");
        System.out.println("5. Mostrar Informe");
        System.out.println("0. Salir");
        System.out.println("Introduce una opcion...");

        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }
    // añadir producto
    private static void añadirProducto(Scanner sc, String[] nombres, double[] preciosUnitarios, int[] unidadesVendidas, int[] unidadesDisponibles) {
        System.out.println("Dime el nombre del producto");
        String nombre = sc.nextLine();
        System.out.println("Dime elprecio unitario del producto");
        double precioUnitario = sc.nextDouble();
        System.out.println("Dime cuantas unidades desea");
        int unidad = sc.nextInt();

    }
    // registrar venta
    // reponer producto
    // actualizar precio
    // mostrar informe
    // salir
}
