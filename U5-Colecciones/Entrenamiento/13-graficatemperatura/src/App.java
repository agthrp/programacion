/**
 * Realiza un programa que pida la temperatura media que ha hecho
 * en cada mes de un determinado año (array de 12 posiciones) y que muestre a
 * continuación un diagrama de barras horizontales (p. ej. con asteriscos) con
 * esos datos.Utiliza una función que devuelva una cadena que represente la
 * barra dada la temperatura media.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Creamos el array con los meses del año
        String[] meses = creaMeses();

        // Creamos el array con las temperaturas medias de los meses del año
        int[] temperaturasMediasMensuales = recogeTemperaturaMeses(scanner, meses);

        // Imprime por pantalla una version grafica de la informacion del array
        imprimeGrafica(meses, temperaturasMediasMensuales);

        // Cerramos el scanner
        scanner.close();
    }

    /**
     * Genera un array con los meses del año.
     * 
     * @return Devuelve un array con los meses del año.
     */
    private static String[] creaMeses() {
        // En la creación del array cargamos los valores de forma explícita
        String[] meses = new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto",
                "Septiembre", "Octubre", "Noviembre", "Diciembre" };
        return meses;
    }

    /**
     * Genera un array con las temperaturas medias de los meses del año introducidas
     * por el usuario.
     * 
     * @param meses Array con los meses del año.
     * @return Array con las temperaturas.
     */
    private static int[] recogeTemperaturaMeses(java.util.Scanner scanner, String[] meses) {
        int[] temperaturasMedias = new int[meses.length];
        for (int i = 0; i < temperaturasMedias.length; i++) {
            System.out.print("Introduzca la temperatura media de " + meses[i] + "... ");
            temperaturasMedias[i] = scanner.nextInt();
        }
        return temperaturasMedias;
    }

    /**
     * Imprime por pantalla una grafica usando la informacion de un array numerico
     * 
     * @param meses        La referencia del array de los meses
     * @param temperaturas La referencia del array numerico
     * @param año          El año del cual pertenece la grafica
     */
    private static void imprimeGrafica(String[] meses, int[] temperaturas) {
        for (int i = 0; i < meses.length; i++) {
            System.out.print(meses[i]);
            String separacion = construyeSeparacion();
            System.out.print(separacion);
            String barra = construyeBarra(temperaturas[i]);
            System.out.println(barra);
        }
    }

    /**
     * Construye una cadena de tabulados.
     * 
     * @return Una cadena de caractereres formada por tabulados;
     */
    private static String construyeSeparacion() {
        return "\t\t\t";
    }

    /**
     * Construye una representación gráfica en forma de barra.
     * @param numero Número que se quiere representar.
     * @return Barra para diagrama.
     */
    private static String construyeBarra(int numero) {
        String barra = "";
        for (int i = 0; i < numero; i++) {
            barra += "*";
        }
        return barra;
    }
}
