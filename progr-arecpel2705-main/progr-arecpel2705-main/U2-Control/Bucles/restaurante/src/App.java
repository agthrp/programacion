import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*Debes implementar un programa que simule la comanda de una mesa en un restaurante.
        El programa dispone un menú en el que se podrán seleccionar primeros platos, segundos platos y postres, teniendo cada uno de ellos un precio asociado por unidad.
        Por cada elección el programa preguntará la cantidad de dicho plato, almacenará la información y volverá a mostrar el menú hasta que se pulse la opción 0.

        Una vez terminada la comanda el programa debe de imprimir todas las peticiones, cantidad y el precio total de la comida (ver imagen adjunta). */
        
        // caracter salto de línea: \n

        // ponemos los precios de los platos
        double plato1 = 5; // salmorejo
        double plato2 = 4; // sopa picadillo
        double plato3 = 4.5; // ensalada de atún
        double plato4 = 6; // paella
        double plato5 = 8; // salmón
        double plato6 = 9; // codillo al horno
        double plato7 = 5; // lentejas
        double plato8 = 1.5; // fruta
        double plato9 = 1.25; // café
        double plato10 = 2; // helado

        // ponemos los platos como números
        String nombreplato1 = "Salmorejo";
        String nombreplato2 = "Sopa picadillo";
        String nombreplato3 = "Ensalada de atún";
        String nombreplato4 = "Paella";
        String nombreplato5 = "Salmón";
        String nombreplato6 = "Codillo al horno";
        String nombreplato7 = "Lentejas";
        String nombreplato8 = "Fruta";
        String nombreplato9 = "Café";
        String nombreplato10 = "Helado";

        int unidades = 0;

        // ponemos el boolean para salir del buble
        boolean fin = true;

        // va acumulando lo que pide el cliente
        String comanda = "";

        // precio total
        double preciototal = 0;
        double precio = 0;

        String ticket = "";

        // empezamos el bucle
        while (fin) {
            // la carta
            System.out.println(" *** RESTAURANTE IES VEGA DE MIJAS ****");
            System.out.println(" ----------------------------------");
            System.out.println("Primeros platos");
            System.out.println(" 1. Salmorejo (5€)");
            System.out.println(" 2. Sopa picadillo (4€)");
            System.out.println(" 3. Ensalada de atún (4.5€)");
            System.out.println("Segundos platos");
            System.out.println(" 4. Paella (6€)");
            System.out.println(" 5. Salmón (8€)");
            System.out.println(" 6. Codillo al horno (9€)");
            System.out.println(" 7. Lentejas (5€)");
            System.out.println("Postres");
            System.out.println(" 8. Fruta (1.5€)");
            System.out.println(" 9. Café (1.25€)");
            System.out.println("10. Helado (2€)");
            System.out.println();
            System.out.println();
            System.out.println("0. SALIR (Imprimir Ticket + FIN) ");

            System.out.println("Selecciona la opción deseada por el cliente...");
            int comida = sc.nextInt();
            sc.nextLine();

            comanda = "";

            if (comida == 1) {
                comanda = comanda + nombreplato1 + " ";
                precio = plato1;
            } else if (comida == 2) {
                comanda = comanda + nombreplato2 + " ";
                precio = plato2;
            } else if (comida == 3) {
                comanda = comanda + nombreplato3 + " ";
                precio = plato3;
            } else if (comida == 4) {
                comanda = comanda + nombreplato4 + " ";
                precio = plato4;
            } else if (comida == 5) {
                comanda = comanda + nombreplato5 + " ";
                precio = plato5;
            } else if (comida == 6) {
                comanda = comanda + nombreplato6 + " ";
                precio = plato6;
            } else if (comida == 7) {
                comanda = comanda + nombreplato7 + " ";
                precio = plato7;
            } else if (comida == 8) {
                comanda = comanda + nombreplato8 + " ";
                precio = plato8;
            } else if (comida == 9) {
                comanda = comanda + nombreplato9 + " ";
                precio = plato9;
            } else if (comida == 10) {
                comanda = comanda + nombreplato10 + " ";
                precio = plato10;
            }

            if (comida != 0) {
                System.out.println("Coloca las unidades que el cliente quiera");
                unidades = sc.nextInt();
                sc.nextLine();
                comanda = comanda + " x " + unidades;
                preciototal = precio * unidades;

            } else {
                System.out.println("Fin de la comanda");
                fin = false;
            }
            if (comida != 0) {
                ticket = ticket + "\n" + comanda;
            }
        }

        // el  ticket
        System.out.println("----------");
        System.out.println(ticket);
        System.out.println("Total: " + preciototal);
        System.out.println("----------");

    }
}
