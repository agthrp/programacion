/*
Un familiar nos ha pedido encarecidamente que le implementemos
un aplicativo para la gestión de su panadería. En este primer prototipo sólo
contemplaremos el nombre del producto, su precio unitario, las unidades vendidas y
las unidades disponibles. Inicialmente el catálogo de productos estará vacío y siempre
tendrá un tamaño de 5.
Las opciones que debe contemplar el aplicativo son las siguientes:
● Añadir producto. Se introducirá el nombre del nuevo producto, su precio
unitario y el total de unidades disponibles. Si el producto ya existe no podrá
ser añadido de nuevo. Siempre se imprimirá un mensaje con el resultado.
● Registrar venta. Se solicitará un producto y un número de unidades,
verificando si la venta es posible (el producto existe y hay unidades de ese
producto). Siempre se imprimirá un mensaje con el resultado.
● Reponer producto. Se solicitará un producto y el número de unidades
repuestas, comprobando que el producto existe y quedan menos de 5
unidades en ese momento. Siempre se imprimirá un mensaje con el
resultado.
● Actualizar precio. Se solicitará un producto y se indicará el nuevo precio. Si el
producto no existe o ya se ha vendido alguna unidad entonces se denegará
la operación. Siempre se imprimirá un mensaje con el resultado.
● Mostrar informe. Se imprimirá por pantalla toda la información disponible,
incluido el total facturado.
● Actualización masiva de precios. Se solicitará un porcentaje y se incrementarán los
precios de todos los productos en función de ese porcentaje (sólo de aquellos productos
que no han registrado ninguna venta).
● Eliminar producto. Se solicitará un nombre de producto y si no se ha realizado ninguna
venta del mismo se procederá a su eliminación.
● Eliminar productos sin ventas. Se eliminarán todos aquellos productos que no hayan
registrado ninguna venta.
● Total facturado. Muestra el total facturado.
● Salir. Finaliza el aplicativo con un mensaje de despedida.
*/

import java.util.Scanner;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        // Empezamos a utilizar constantes
        final int TAMAÑO_CATALOGO = 5;

        // TODO: Estructuras de almacenamiento necesarias
        Panaderia panaderia = new Panaderia("Panadería Pepe Juan", TAMAÑO_CATALOGO);

        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int opcion;
        do {
            opcion = menu(scanner);
            switch (opcion) {
                case 1:
                    // Añadir producto
                    añadirProducto(scanner, panaderia);
                    break;
                case 2:
                    // Registrar venta
                    break;
                case 3:
                    // Reponer producto
                    break;
                case 4:
                    // Actualizar precio
                    break;
                case 5:
                    // Mostrar informe
                    mostrarInforme(panaderia);
                    break;
                case 6:
                    // Incrementar todos los precios
                    incrementarTodosLosPrecios(scanner, panaderia);
                    break;
                case 7:
                    // Eliminar producto
                    eliminarProducto(scanner, panaderia);
                case 8:
                    // Eliminar productos sin ventas
                    eliminarProductosSinVentas(panaderia);
                case 9:
                    // Eliminar productos sin ventas
                    totalFacturado(panaderia);                    
                case 0:
                    // Salir
                    break;
                default:
                    // Mensaje de error
                    break;
            }
        } while (opcion > 0);
    }

    /**
     * Muestra el menú y recoge la opción seleccionada por el usuario.
     * 
     * @param scanner Escáner para lectura desde teclado.
     * @return Opción seleccionada.
     */
    private static int menu(java.util.Scanner scanner) {
        System.out.println("PANADERÍA");
        System.out.println("1. Añadir producto");
        System.out.println("2. Registrar venta");
        System.out.println("3. Reponer producto");
        System.out.println("4. Actualizar precio");
        System.out.println("5. Mostrar informe");
        System.out.println("6. Incrementar todos los precios");
        System.out.println("7. Eliminar producto");
        System.out.println("8. Eliminar productos sin ventas");
        System.out.println("9. Total facturado");
        System.out.println("0. Salir");
        System.out.print("Introduzca una opción... ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    private static void añadirProducto(Scanner scanner, Panaderia panaderia) {

        if (panaderia.espacioDisponible()) {
            System.out.print("Introduzca el nombre... ");
            String nombre = scanner.nextLine();

            if (panaderia.existeNombreProducto(nombre)) {
                // Mensaje de error
                System.out.println("ERROR: Ya existe un producto con ese nombre");
            } else {
                System.out.print("Introduzca el precio/unidad... ");
                double precioUnidad = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Introduzca las unidades disponibles... ");
                int unidadesDisponibles = scanner.nextInt();
                scanner.nextLine();

                // Añadimos el producto a los productos de la panadería
                panaderia.añadirProducto(nombre, precioUnidad, unidadesDisponibles);

                // Mensaje de éxito
                System.out.println("OK: El producto se ha añadido a la panadería.");
            }
        } else {
            System.out.println("ERROR: No se pueden añadir más productos.");
        }
    }

    private static void mostrarInforme(Panaderia panaderia) {
        String nombrePanaderia = panaderia.getNombre();
        List<String> nombresProducto = panaderia.nombresProducto();
        imprimirPanaderia(nombrePanaderia, nombresProducto);
    }

    private static void imprimirPanaderia(String nombre, List<String> nombresProducto) {
        System.out.println(nombre);
        for (String nombreProducto : nombresProducto) {
            System.out.println(nombreProducto);
        }
    }

    private static void incrementarTodosLosPrecios(Scanner scanner, Panaderia panaderia) {
        // Solicitamos el porcentaje de incremento
        System.out.print("Introduzca el porcentaje... ");
        double porcentaje = scanner.nextDouble();
        scanner.nextLine();

        // Actualizamos los precios de todos los productos de la panadería
        panaderia.actualizarPrecios(porcentaje);

        // Mensaje de confirmación
        System.out.println("OK: Todos los precios se han actualizado correctamente.");
    }

    private static void eliminarProducto(Scanner scanner, Panaderia panaderia) {
        System.out.print("Introduzca el nombre... ");
        String nombre = scanner.nextLine();

        if (!panaderia.existeNombreProducto(nombre)) {
            // El producto no existe
            System.out.println("ERROR: El producto no existe.");
        } 
        else if (panaderia.ventasProducto(nombre) > 0) {
            // Ya se han registrado ventas del producto
            System.out.println("ERROR: Ya se han registrado ventas del producto.");
        }
        else {
            panaderia.eliminarProducto(nombre);
            System.out.println("OK: El producto se ha eliminado correctamente.");
        }
    }

    private static void eliminarProductosSinVentas(Panaderia panaderia) {
        panaderia.eliminarProductosSinVentas();
    }

    private static void totalFacturado(Panaderia panaderia) {
        double total = panaderia.totalFacturado();
        System.out.println(String.format("TOTAL FACTURADO %f €", total));
    }
}    