import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * La cafetería "Estarbac" quiere implementar una aplicación para gestionar los
         * pedidos de
         * bebidas que realizan los clientes a través de una terminal en la tienda. En
         * esta versión, la
         * aplicación debe recopilar los detalles de cada pedido y generar un ticket.
         * La información por cliente que se desea recoger es su nombre y número de
         * teléfono. Cada
         * cliente puede seleccionar un número indeterminado de bebidas, que pueden ser
         * café, té o
         * chocolate. Los tamaños de las bebidas pueden ser pequeño, mediano o grande.
         * Los precios base por bebidas y tamaños son los siguientes:
         * ● Café: pequeño 2€, mediano 2.5€ y grande 3€.
         * ● Té: pequeño 1.5€, mediano 1.75€ y grande 2€.
         * ● Chocolate: pequeño 3€, mediano 3.5€ y grande 4€.
         * Los ingredientes adicionales pueden ser los siguientes : leche, azúcar,
         * canela, miel o limón.
         * Por cada ingrediente el precio se incrementa 0.5€. La aplicación debe
         * permitir que el cliente
         * seleccione hasta 3 ingredientes adicionales para cada bebida, con la opción
         * de no agregar
         * más ingredientes.
         * Una vez realizado el pedido, el ticket deberá mostrar toda la información. A
         * continuación un
         * ejemplo:
         * TICKET DE PEDIDO
         * CLIENTE: Paco Pérez Pérez
         * TELÉFONO: 666777888
         * BEBIDA No1: Café mediano
         * INGREDIENTES: Leche Azucar
         * PRECIO: 3.5€
         * BEBIDA No2: Chocolate grande
         * INGREDIENTES: Miel
         * PRECIO: 4.5€
         * TOTAL: 9€
         * Para asegurarnos que nos ceñimos a los requerimientos de la aplicación nos
         * han
         * puntualizado
         * algunos aspectos:
         * 1. Para perder el menor tiempo posible en la recepción del pedido, todas las
         * opciones serán
         * codificadas con números.
         * 2. La aplicación preguntará en primer lugar si se desea realizar pedido
         * (opción 1) o salir
         * (opción 0). Cada pedido es independiente.
         * 3. El proceso de la realización de cada pedido es como sigue:
         * a. Se preguntará por separado el nombre del cliente y su teléfono.
         * b. Se le pedirá que indique el tipo y el tamaño de la bebida no1 (opciones 1,
         * 2... 9).
         * Existirá también una opción 0 para finalizar (no se quieren añadir más
         * bebidas a
         * este pedido). Se asume que al menos siempre se pedirá una bebida.
         * c. Se le pedirá sucesivamente que añada ingredientes a la bebida no1. Se
         * asume
         * que el cliente nunca pedirá dos veces el mismo ingrediente para una misma
         * bebida.
         * Los ingredientes serán codificados del 1 al 5, siendo el ingrediente 0 la
         * señal de que
         * ya no se quieren más ingredientes.
         * d. Volvemos al paso b y comenzamos con la bebida no2, y así sucesivamente.
         * e. Una vez no se quieran añadir más bebidas al pedido se imprime
         * automáticamente
         * el ticket y se vuelve al paso 1 para iniciar otro pedido o salir
         */

        boolean salir = true;

        int precioIngredientes = 0;
        int total = 0;

        System.out.println("Bienvenido a la cafetería Estarbac");

        while (salir) {
            System.out.println("¿Quiere realizar un pedido? 1 (si) - 0 (no)");
            int opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.println("Introduzca su nombre")
                String nombre = sc.nextLine();
                System.out.println("Introduzca su teléfono")
                String telefono = sc.nextLine();
                System.out.println("Introduzca el número de bebidas que va a pedir:")
                int numeroBebidas = sc.nextInt();
                sc.nextLine();

                for (int i = 1; i <= numeroBebidas; i++) {
                    total = 0;
                    System.out.println("Seleccione la bebida " + i + ":");
                    System.out.println("1. Café pequeño (2€)");
                    System.out.println("2. Café mediano (2.5€)");
                    System.out.println("3. Café grande (3€)");
                    System.out.println("4. Té pequeño (1.5€)");
                    System.out.println("5. Té mediano (1.75€)");
                    System.out.println("6. Té grande (2€)");
                    System.out.println("7. Chocolate pequeño (3€)");
                    System.out.println("8. Chocolate mediano (3.5€)");
                    System.out.println("9. Chocolate grande (4€)");
                    int bebidaOpcion = sc.nextInt();
                    sc.nextLine();

                    if (bebidaOpcion == 1) {
                        total += 2;
                    } else if (bebidaOpcion == 2) {
                        total += 2.5;
                    } else if (bebidaOpcion == 3) {
                        total += 3;
                    } else if (bebidaOpcion == 4) {
                        total += 1.5;
                    } else if (bebidaOpcion == 5) {
                        total += 1.75;
                    } else if (bebidaOpcion == 6) {
                        total += 2;
                    } else if (bebidaOpcion == 7) {
                        total += 3;
                    } else if (bebidaOpcion == 8) {
                        total += 3.5;
                    } else if (bebidaOpcion == 9) {
                        total += 4;
                    }
                    System.out.println("¿Cuántos ingredientes adicionales quiere añadir a la bebida " + i + "? (máximo 3)");
                    int numeroIngredientes = sc.nextInt();
                    sc.nextLine();

                    precioIngredientes = numeroIngredientes * 0.5;
                    total += precioIngredientes;

                    for (int x = 1; x <= numeroIngredientes; x++) {
                        System.out.println("Seleccione el ingrediente " + x + ":");
                        System.out.println("1. Leche");
                        System.out.println("2. Azúcar");
                        System.out.println("3. Canela");
                        System.out.println("4. Miel");
                        System.out.println("5. Limón");
                        int ingredienteOpcion = sc.nextInt();
                        sc.nextLine();
                    }

                }
                System.out.println("TICKET DE PEDIDO");
                System.out.println("CLIENTE: " + nombre);
                System.out.println("TELÉFONO: " + telefono);

                if (bebidaOpcion == 1) {
                    System.out.println("BEBIDA No" + i + ": Café pequeño");
                    System.out.println("PRECIO: " + (2 + precioIngredientes) + "€");
                    if (ingredienteOpcion == 1) {
                        System.out.println("INGREDIENTES: Leche");
                        int precioPorBebida = 
                    } else if (ingredienteOpcion == 2) {
                        System.out.println("INGREDIENTES: Azúcar");
                    } else if (ingredienteOpcion == 3) {
                        System.out.println("INGREDIENTES: Canela");
                    } else if (ingredienteOpcion == 4) {
                        System.out.println("INGREDIENTES: Miel");
                    } else if (ingredienteOpcion == 5) {
                        System.out.println("INGREDIENTES: Limón");
                    }
                } else if (bebidaOpcion == 2) {
                    System.out.println("BEBIDA No" + i + ": Café mediano");
                    System.out.println("PRECIO: " + (2.5 + precioIngredientes) + "€");
                } else if (bebidaOpcion == 3) {
                    System.out.println("BEBIDA No" + i + ": Café grande");
                    System.out.println("PRECIO: " + (3 + precioIngredientes) + "€");
                } else if (bebidaOpcion == 4) {
                    System.out.println("BEBIDA No" + i + ": Té pequeño");
                    System.out.println("PRECIO: " + (1.5 + precioIngredientes) + "€");
                } else if (bebidaOpcion == 5) {
                    System.out.println("BEBIDA No" + i + ": Té mediano");
                    System.out.println("PRECIO: " + (1.75 + precioIngredientes) + "€");
                } else if (bebidaOpcion == 6) {
                    System.out.println("BEBIDA No" + i + ": Té grande");
                    System.out.println("PRECIO: " + (2 + precioIngredientes) + "€");
                } else if (bebidaOpcion == 7) {
                    System.out.println("BEBIDA No" + i + ": Chocolate pequeño");
                    System.out.println("PRECIO: " + (3 + precioIngredientes) + "€");
                } else if (bebidaOpcion == 8) {
                    System.out.println("BEBIDA No" + i + ": Chocolate mediano");
                    System.out.println("PRECIO: " + (3.5 + precioIngredientes) + "€");
                } else if (bebidaOpcion == 9) {
                    System.out.println("BEBIDA No" + i + ": Chocolate grande");
                    System.out.println("PRECIO: " + (4 + precioIngredientes) + "€");
            } 

            System.out.println("TOTAL: " + total + "€");

        } else if (opcion == 0) {
                salir = false;
                System.out.println("Gracias por su visita. ¡Hasta pronto!");
            } 
    }
}
