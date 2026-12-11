import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * La empresa MiPizza se ha puesto en contacto con el centro para que
         * implementemos una
         * aplicación que permita gestionar los pedidos que realizan los clientes a
         * través del teléfono.
         * En esta primera versión interesa sólo recoger el pedido realizado e imprimir
         * el ticket.
         * La información por cliente que se desea recoger es la siguiente:
         * ● Nombre y apellidos
         * ● Número de teléfono
         * ● Dirección
         * Existen tres diferentes tamaños de pizzas, con sus respectivos precios base:
         * ● Pequeña 8€
         * ● Mediana 12€
         * ● Grande 15€
         * Todas las pizzas incluyen siempre los ingredientes tomate y queso, y
         * adicionalmente
         * pueden seleccionarse un número variable de ingredientes sumando 1€ al precio:
         * ● Jamón
         * ● Cebolla
         * ● Bacon
         * ● Atún
         * ● Pimiento
         * Una vez realizado el pedido, el ticket deberá mostrar toda la información. A
         * continuación un
         * ejemplo:
         * TICKET DE PEDIDO
         * CLIENTE: Paco Pérez Pérez
         * DIRECCIÓN: Calle Juan de la Cierva 1
         * TELÉFONO: 666777888
         * PIZZA No1: Mediana
         * INGREDIENTES: Tomate Queso Cebolla Atún
         * PRECIO: 10€
         * PIZZA No2: Grande
         * INGREDIENTES: Tomate Queso Bacon
         * PRECIO: 16€
         * TOTAL: 26€
         * Para asegurarnos que nos ceñimos a los requerimientos de la aplicación nos
         * han
         * puntualizado algunos aspectos:
         * 1. Para perder el menor tiempo posible en la recepción del pedido, todas las
         * opciones serán codificadas con números.
         * 2. La aplicación preguntará en primer lugar si se desea realizar pedido
         * (opción 1) o salir
         * (opción 0). Cada pedido es independiente.
         * 3. El proceso de la realización de cada pedido es como sigue:
         * a. Se preguntará por separado el nombre del cliente, su dirección y su
         * teléfono.
         * b. Se le pedirá que indique el tamaño de la pizza no1 (opciones 1, 2 o 3).
         * Existirá
         * también una opción 0 para finalizar (no se quieren añadir más pizzas a este
         * pedido).
         * Se asume que al menos siempre se pedirá una pizza.
         * c. Se le pedirá sucesivamente que añada ingredientes a la pizza no1. Se asume
         * que el
         * cliente nunca pedirá dos veces el mismo ingrediente para una misma pizza. Los
         * ingredientes serán codificados del 1 al 5, siendo el ingrediente 0 la señal
         * de que ya
         * no se quieren más ingredientes.
         * d. Volvemos al paso b y comenzamos con la pizza nº2, y así sucesivamente.
         * e. Una vez no se quieran añadir más pizzas al pedido se imprime
         * automáticamente el
         * ticket y se vuelve al paso 1 para iniciar otro pedido o salir.
         */

        int total = 0;
        int pizzaNumero = 0;

        System.out.println("Bienvenido a MiPizza, ¿desea realizar un pedido? (1: Sí, 0: No)");
        int realizarPedido = sc.nextInt();
        sc.nextLine();

        //realizamos el bucle principal
        while (realizarPedido == 1) {
            // preguntamos las cosas
            System.out.println("Introduzca su nombre y apellidos:");
            String nombre = sc.nextLine();

            System.out.println("Introduzca su dirección:");
            String direccion = sc.nextLine();

            System.out.println("Introduzca su número de teléfono:");
            String telefono = sc.nextLine();

            // variables acumuladores
            total = 0;
            pizzaNumero++;

            System.out.println("Seleccione el tamaño de la pizza Nº" + pizzaNumero + " (1: Pequeña, 2: Mediana, 3: Grande, 0: Finalizar pedido):");
            int tamañoPizza = sc.nextInt();

            // hacemos un buble para las pizzas, por si son más de una
            while (tamañoPizza != 0) {
                int precioBase = 0;
                // tamaño pizzas
                if (tamañoPizza == 1) {
                    precioBase = 8;
                } else if (tamañoPizza == 2) {
                    precioBase = 12;
                } else if (tamañoPizza == 3) {
                    precioBase = 15;
                } else {
                    System.out.println("Opción no válida. Intente de nuevo.");
                }

                // ingredientes
                int ingredientesPrecio = 0;
                System.out.println("Añada ingredientes a la pizza Nº" + pizzaNumero + " (1: Jamón, 2: Cebolla, 3: Bacon, 4: Atún, 5: Pimiento, 0: Finalizar ingredientes):");
                int ingrediente = sc.nextInt();
                sc.nextLine();

                while (ingrediente != 0) {
                    ingredientesPrecio += 1; // Cada ingrediente suma 1€
                    ingrediente = sc.nextInt();
                }

                int precioPizza = precioBase + ingredientesPrecio;
                total += precioPizza;

                System.out.println("Pizza Nº" + pizzaNumero + " añadida. Precio: " + precioPizza + "€");

                pizzaNumero++;
                // ponemos lo de tamaño pizza otra vez para seguir o terminar el bucle
                System.out.println("Seleccione el tamaño de la pizza Nº" + pizzaNumero + " (1: Pequeña, 2: Mediana, 3: Grande, 0: Finalizar pedido):");
                tamañoPizza = sc.nextInt();
            }

            // realizamos el ticket
            System.out.println("TICKET DE PEDIDO");
            System.out.println("CLIENTE: " + nombre);
            System.out.println("DIRECCIÓN: " + direccion);
            System.out.println("TELÉFONO: " + telefono);
            System.out.println("TOTAL: " + total + "€");

            realizarPedido = 0;
            sc.close();
        }
    }
}
