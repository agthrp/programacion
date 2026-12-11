/*
 * Un restaurante nos ha encargado una aplicación para colocar a los
clientes en sus mesas. Los requerimientos son los siguientes:
● En una mesa se pueden sentar de 0 (mesa vacía) a 4 comensales (mesa
llena).
● Cuando llega un cliente se le pregunta cuántos son. De momento el
programa no está preparado para colocar a grupos mayores a 4, por tanto, si
un cliente dice por ejemplo que son un grupo de 6, el programa dará el
mensaje “Lo siento, no admitimos grupos de 6, haga grupos de 4 personas
como máximo e intente de nuevo”.
● Para el grupo que llega, se busca siempre la primera mesa libre (con 0
personas). Si no quedan mesas libres, se busca donde haya un hueco para
todo el grupo, por ejemplo si el grupo es de dos personas, se podrá colocar
donde haya una o dos personas.
● Inicialmente, las mesas se cargan con valores aleatorios entre 0 y 4.
● Cada vez que se sientan nuevos clientes se debe mostrar el estado de las
mesas.
● Los grupos no se pueden romper aunque haya huecos sueltos suficientes.
 */
public class App {

    public static void main(String[] args) throws Exception {

        // Empezamos a utilizar constantes
        final int TOTAL_MESAS = 10;
        final int MAXIMO_CLIENTES_POR_MESA = 4;

        // Creamos el array de mesas con valores aleatorios y lo mostramos en formato
        // apropiado
        int[] mesas = generaAleatorios(TOTAL_MESAS, 0, 4);
        System.out.println(generaEstadoSala(mesas));

        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int comensales;

        do {
            comensales = solicitaNumeroComensales(scanner);
            if (comensales > 0) {
                // Se ha introducido un valor válido de comensales
                // Hacemos esta distinción para que no se muestre el estado de la sala si se ha
                // pulsado 0 o negativo
                if (comensales > 4) {
                    // No se permiten más de 4 comensales
                    System.out.println(
                            "Lo siento, no admitimos grupos de 6, haga grupos de 4 personas como máximo e intente de nuevo");
                } else {
                    // Buscamos la primera mesa vacía
                    int primeraMesaVacia = buscaMesaVacia(mesas);
                    if (primeraMesaVacia < mesas.length) {
                        // Hemos encontrado una mesa vacía en la posición primeraMesaVacia
                        mesas[primeraMesaVacia] = comensales;
                        System.out.println("Por favor, siéntense en la mesa nº" + (primeraMesaVacia + 1));
                    } else {
                        // No hay ninguna mesa vacía
                        // Tratamos de reubicarlos en alguna mesa con huecos
                        int primeraMesaConHueco = buscaMesaConHueco(comensales, mesas, MAXIMO_CLIENTES_POR_MESA);
                        if (primeraMesaConHueco < mesas.length) {
                            // Hemos encontrado una mesa con hueco suficiente en la posición
                            // primeraMesaConHueco
                            mesas[primeraMesaConHueco] += comensales;
                            System.out.println("Tendrán que compartir mesa. Por favor, siéntense en la mesa nº"
                                    + (primeraMesaConHueco + 1));

                        } else {
                            // No hay ninguna mesa con huecos suficientes
                            System.out.println("Lo siento, en estos momentos no queda sitio.");
                        }
                    }
                }
                // Muestra el estado de la sala
                System.out.println(generaEstadoSala(mesas));
            }
        } while (comensales > 0);

        // Finaliza la aplicación
        System.out.println("Gracias. Hasta pronto.");

        scanner.close();
    }

    /**
     * Devuelve un array de números aleatorios dado un intervalo.
     * 
     * @param totalNumeros El tamaño del array
     * @param desde        Límite inferior del intervalo.
     * @param hasta        Límite superior del intervalo.
     * @return Array de números aleatorios.
     */
    private static int[] generaAleatorios(int totalNumeros, int desde, int hasta) {
        int[] numeros = new int[totalNumeros];
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = generaAleatorio(desde, hasta);
        }
        return numeros;
    }

    /**
     * Devuelve un valor entero aleatorio dado un intervalo.
     * 
     * @param desde Límite inferior del intervalo.
     * @param hasta Límite superior del intervalo.
     * @return Número entero aleatorio.
     */
    private static int generaAleatorio(int desde, int hasta) {
        int valoresPosibles = hasta - desde + 1;
        int primerValor = desde;
        int aleatorio = ((int) Math.floor(Math.random() * valoresPosibles)) + primerValor;
        return aleatorio;
    }

    /**
     * Solicita el número de comensales por teclado.
     * 
     * @param scanner Escáner para lectura desde teclado.
     * @return El número de comensales indicado.
     */
    private static int solicitaNumeroComensales(java.util.Scanner scanner) {
        System.out.print("¿Cuántos son? (Introduzca -1 para salir del programa): ");
        return scanner.nextInt();
    }

    /**
     * Busca una mesa vacía.
     * 
     * @param mesas Mesas en las que se buscará una vacía.
     * @return El índice de la mesa si se ha encontrado una vacía. El nº total de
     *         mesas en caso contrario.
     */
    private static int buscaMesaVacia(int[] mesas) {
        boolean encontrado = false;
        int i = 0;
        while (i < mesas.length && !encontrado) {
            if (mesas[i] == 0) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return i;
    }

    /**
     * Busca una mesa con huecos suficientes para los comensales.
     * 
     * @param comensales            Número de comensales.
     * @param mesas                 Mesas en las que se buscará una vacía.
     * @param maximoClientesPorMesa Máximo de clientes que caben en una mesa.
     * @return El índice de la mesa si se ha encontrado una con hueco. El nº total
     *         de mesas en caso contrario.
     */
    private static int buscaMesaConHueco(int comensales, int[] mesas, int maximoClientesPorMesa) {
        boolean encontrado = false;
        int i = 0;
        while (i < mesas.length && !encontrado) {
            if (mesas[i] + comensales <= maximoClientesPorMesa) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return i;
    }

    /**
     * Genera la información en formato texto del estado de la sala.
     * 
     * @param mesas Mesas.
     * @return Información en formato texto del estado de la sala.
     */
    private static String generaEstadoSala(int[] mesas) {
        String estadoSala = "";

        estadoSala += "Mesa nº";
        estadoSala += "\t";
        estadoSala += "\t";
        for (int i = 0; i < mesas.length; i++) {
            estadoSala += i + 1;
            estadoSala += "\t";
        }
        estadoSala += "\n";

        estadoSala += "Ocupación";
        estadoSala += "\t";
        for (int i = 0; i < mesas.length; i++) {
            estadoSala += mesas[i];
            estadoSala += "\t";
        }
        estadoSala += "\n";

        return estadoSala;
    }
}
