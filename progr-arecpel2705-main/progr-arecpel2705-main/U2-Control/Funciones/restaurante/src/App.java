/*Debes implementar un programa que simule la comanda de una mesa en un restaurante.
El programa dispone un menú en el que se podrán seleccionar primeros platos, segundos
platos y postres, teniendo cada uno de ellos un precio asociado por unidad.
Por cada elección el programa preguntará la cantidad de dicho plato, almacenará la
información y volverá a mostrar el menú hasta que se pulse la opción 0.
Una vez terminada la comanda el programa debe de imprimir todas las peticiones, cantidad
y el precio total de la comida:
----------
PRIMEROS PLATOS
Salmorejo x 2 = X.XX€
Sopa picadillo x 4 = X.XX€
SEGUNDOS PLATOS
Paella x 3 = X.XX€
POSTRES
Fruta x 4 = X.XX€
Café x 3 = X.XX€
TOTAL A PAGAR: X.XX€
----------
Ten presente que los platos no tienen porqué solicitarse en orden.
Debes comprobar que el código del plato es válido, en caso contrario vuelve a solicitarlo.
Además, asegúrate de que sólo se pueden solicitar entre 1 y 10 unidades de un plato,
volviendo a preguntar por el código del plato si no se cumple.
Los posibles descuentos a aplicar serían los siguientes:
● Si el importe final está entre 20 y 30€ entonces se aplican 2€ de descuento.
● Si el importe final está entre 30 y 50€ entonces se aplican 3€ de descuento
● Si el importe final supera 50€ entonces se aplican 5€ de descuento.
La lista de platos y precios es la siguiente:
Primeros platos
1. Salmorejo (5€)
2. Sopa picadillo (4€)
3. Ensalada de atún (4.5€)
Segundos platos
4. Paella (6€)
5. Salmón (8€)
6. Codillo al horno (9€)
7. Lentejas (5€)
Postres
8. Fruta (1.5€)
9. Café (1.25€)
10. Helado (2€)
Notas:
● Para simplificar no vamos a utilizar constantes definidas en la función main, pero
intenta repetir el menor código posible.
● Puedes enfocar el proyecto de tres formas diferentes:
○ Implementarlo de forma completa, definiendo las funciones que consideres
oportunas (complejidad alta).
○ Observar la declaración de funciones propuesta y a partir de ahí implementar
la función principal y las propuestas (complejidad media).
○ Tomar la función principal y las declaraciones de funciones propuestas e
implementarlas (complejidad baja) */
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Cadenas para acumular los platos pedidos
        String primerosPlatos = "";
        String segundosPlatos = "";
        String postres = "";

        // Total acumulado
        double total = 0.0;

        // Código del plato seleccionado
        int codigo;

        do {
            muestraMenu();
            codigo = solicitaEntero(scanner, "Selecciona un plato (0 para terminar): ");

            if (esCodigoValido(codigo)) {
                int cantidad = solicitaEntero(scanner, "Cantidad: ");
                if (esCantidadValida(cantidad)) {
                    // Nombre y precio del plato
                    String nombrePlato = dameNombrePlato(codigo);
                    double precioPlato = damePrecio(codigo);

                    // Crea la línea para el ticket y la acumula donde corresponda
                    String linea = creaNuevaLinea(nombrePlato, precioPlato, cantidad);
                    if (esPrimerPlato(codigo)) {
                        primerosPlatos += linea;
                    } else if (esSegundoPlato(codigo)) {
                        segundosPlatos += linea;
                    } else {
                        postres += linea;
                    }

                    // Acumulamos el total
                    total += precioPlato * cantidad;
                } else {
                    // Cantidad no válida
                    mensajeError("Cantidad no válida. Inténtalo de nuevo.");
                }
            } else if (codigo == 0) {
                // Fin de la orden
                mensajeFin("Finalizando la orden...");
            } else {
                // Código no válido
                mensajeError("Código no válido. Inténtalo de nuevo.");
            }
        } while (codigo != 0);

        double descuento = calculaDescuento(total);
        double totalFinal = total - descuento;

        imprimeComanda(primerosPlatos, segundosPlatos, postres, total, descuento, totalFinal);

        scanner.close();
    }

    private static int solicitaEntero(Scanner scanner, String mensaje) {
        System.out.println(mensaje);
        int num = scanner.nextInt();
        return 0;
    }

    private static void muestraMenu() {
        System.out.println("Primeros Platos:");
        System.out.println("1. Salmorejo (5€)");
        System.out.println("2. Sopa picadillo (4€)");
        System.out.println("3. Ensalada de atún (4.5€)");
        System.out.println("Segundos platos");
        System.out.println("4. Paella (6€)");
        System.out.println("5. Salmón (8€)");
        System.out.println("6. Codillo al horno (9€)");
        System.out.println("7. Lentejas (5€)");
        System.out.println("Postres");
        System.out.println("8. Fruta (1.5€)");
        System.out.println("9. Café (1.25€)");
        System.out.println("10. Helado (2€)");
    }

    private static boolean esCodigoValido(int codigo) {
        codigo = 0;
        return false;
    }

    private static boolean esCantidadValida(int cantidad) {
        if (cantidad == 0) {
            return false;
        } else {
            return true;
        }
    }

    private static String dameNombrePlato(int codigo) {
        String nombrePlato = "";
        switch (codigo) {
            case 1:
                nombrePlato = "Salmorejo";
                break;
            case 2:
                nombrePlato = "Sopa picadillo";
                break;
            case 3:
                nombrePlato = "Ensalada de atún";
                break;
            case 4:
                nombrePlato = "Paella";
                break;
            case 5:
                nombrePlato = "Salmón";
                break;
            case 6:
                nombrePlato = "Codillo al horno";
                break;
            case 7:
                nombrePlato = "Lentejas";
                break;
            case 8:
                nombrePlato = "Frutas";
                break;
            case 9:
                nombrePlato = "Café";
                break;
            case 10:
                nombrePlato = "Helado";
                break;
            default:
                break;
        }
        return nombrePlato;
    }

    private static double damePrecio(int codigo) {
        double precioPlato = 0;
        switch (codigo) {
            case 1:
                precioPlato = 5;
                break;
            case 2:
                precioPlato = 4;
                break;
            case 3:
                precioPlato = 4.5;
                break;
            case 4:
                precioPlato = 6;
                break;
            case 5:
                precioPlato = 8;
                break;
            case 6:
                precioPlato = 9;
                break;
            case 7:
                precioPlato = 5;
                break;
            case 8:
                precioPlato = 1.5;
                break;
            case 9:
                precioPlato = 1.25;
                break;
            case 10:
                precioPlato = 2;
            default:
                break;
        }
        return precioPlato;
    }

    private static String creaNuevaLinea(String nombrePlato, double precioPlato, int cantidad) {
        return nombrePlato + "x" + cantidad + " = " + precioPlato;
    }

    private static boolean esPrimerPlato(int codigo) {
        if (codigo >= 1 && codigo <= 3){
            return true;
        }
        else {
            return false;
        }
    }

    private static boolean esSegundoPlato(int codigo) {
        if (codigo >= 4 && codigo <= 7){
            return true;
        }
        else {
            return false;
        }
    }

    private static double calculaDescuento(double total) {
        if (total > 20 && total < 30) {
            total = total -2;
        } else if (total > 30 && total < 50) {
            total = total - 3;
        } else if (total > 50) {
            total = total - 5;
        } else {
            // nada
        }
        return total;
    }

    private static void imprimeComanda(String primeros, String segundos, String postres,
            double total, double descuento, double totalFinal) {
        System.out.println("--------------------");
        System.out.println("PRIMEROS PLATOS");
        System.out.println(primeros);
        System.out.println("SEGUNDOS PLATOS");
        System.out.println(segundos);
        System.out.println("POSTRES");
        System.out.println(postres);
        System.out.println("TOTAL:" + total);
        System.out.println("DESCUENTO: " + descuento);
        System.out.println("TOTAL A PAGAR: " + totalFinal);
        System.out.println("--------------------");
    }

    private static void mensajeFin(String mensaje) {
        System.out.println("¡¡¡Gracias por venir!!!");
    }

    private static void mensajeError(String mensaje) {
        System.out.println("Ha ocurrido un error");
    }
}
