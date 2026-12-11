import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*Debes implementar un programa que simule la comanda de una mesa en un restaurante.
        El programa dispone un menú en el que se podrán seleccionar primeros platos, segundos platos y postres, teniendo cada uno de ellos un precio asociado por unidad.
        Por cada elección el programa preguntará la cantidad de dicho plato, almacenará la información y volverá a mostrar el menú hasta que se pulse la opción 0.

        Una vez terminada la comanda el programa debe de imprimir todas las peticiones, cantidad y el precio total de la comida (ver imagen adjunta). 
        
        Modifica el ticket para que adquiera el siguiente aspecto:


        Si el importe final está entre 20 y 30€ entonces se aplican 2€ de descuento.
        Si el importe final está entre 30 y 50€ entonces se aplican 3€ de descuento.
        Si el importe final supera 50€ entonces se aplican 5€ de descuento.
        */
        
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
        int unidades1 = 0;
        int unidades2 = 0;
        int unidades3 = 0;

        // ponemos el boolean para salir del buble
        boolean fin = true;

        // va acumulando lo que pide el cliente
        String comanda1 = "";
        String comanda2 = "";
        String comanda3 = "";

        // precio total
        double preciototal = 0;
        double precio = 0;

        String ticket1 = "";
        String ticket2 = "";
        String ticket3 = "";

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

            comanda1 = "";
            comanda2 = "";
            comanda3 = "";

            // vamos clasificando la comida
            if (comida == 1) {
                comanda1 = comanda1 + nombreplato1 + " ";
                precio = plato1;
            } else if (comida == 2) {
                comanda1 = comanda1 + nombreplato2 + " ";
                precio = plato2;
            } else if (comida == 3) {
                comanda1 = comanda1 + nombreplato3 + " ";
                precio = plato3;
            } else if (comida == 4) {
                comanda2 = comanda2 + nombreplato4 + " ";
                precio = plato4;
            } else if (comida == 5) {
                comanda2 = comanda2 + nombreplato5 + " ";
                precio = plato5;
            } else if (comida == 6) {
                comanda2 = comanda2 + nombreplato6 + " ";
                precio = plato6;
            } else if (comida == 7) {
                comanda2 = comanda2 + nombreplato7 + " ";
                precio = plato7;
            } else if (comida == 8) {
                comanda3 = comanda3 + nombreplato8 + " ";
                precio = plato8;
            } else if (comida == 9) {
                comanda3 = comanda3 + nombreplato9 + " ";
                precio = plato9;
            } else if (comida == 10) {
                comanda3 = comanda3 + nombreplato10 + " ";
                precio = plato10;
            }

            // unidades y vamos formando y organizando el ticket
            if (comida >= 1 && comida <=3) {
                System.out.println("Coloca las unidades que el cliente quiera");
                unidades1 = sc.nextInt();
                sc.nextLine();
                comanda1 = comanda1 + " x " + unidades1;

                preciototal = precio * unidades1;

            } else if (comida >= 4 && comida <=7) {
                System.out.println("Coloca las unidades que el cliente quiera");
                unidades2 = sc.nextInt();
                sc.nextLine();
                comanda2 = comanda2 + " x " + unidades1;

                preciototal = precio * unidades2;
            } else if (comida >= 8 && comida <=10) {
                System.out.println("Coloca las unidades que el cliente quiera");
                unidades3 = sc.nextInt();
                sc.nextLine();
                comanda3 = comanda3 + " x " + unidades3;

                preciototal = precio * unidades3;
            } else {
                System.out.println("Fin de la comanda");
                fin = false;
            }

            // ponemos las cosas en el ticket
            if (comida != 0) {
                ticket1 = ticket1 + "\n" + comanda1;
                ticket2 = ticket2 + "\n" + comanda2;
                ticket3 = ticket3 + "\n" + comanda3;
            }

            // descuentos
            if (preciototal >= 20 && preciototal < 30) {
                preciototal = preciototal - 2;
            } else if (preciototal >= 30 && preciototal < 50) {
                preciototal = preciototal - 3;
            } else if (preciototal >= 50) {
                preciototal = preciototal - 5;
            }
        }

        // el  ticket
        System.out.println("----------");
        System.out.println("PRIMEROS PLATOS");
        System.out.println(ticket1);
        System.out.println("SEGUNDOS PLATOS");
        System.out.println(ticket2);
        System.out.println("POSTRES");
        System.out.println(ticket3);
        System.out.println("Total: " + preciototal);
        System.out.println("----------");

    }
}
