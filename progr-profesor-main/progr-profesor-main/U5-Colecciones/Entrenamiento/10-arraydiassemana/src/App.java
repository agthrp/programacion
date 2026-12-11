/**
 * Declara un array de 7 posiciones y rellénalo con los días de la semana.
 * Imprime todos los días.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creación del array con valores explícitos
        String[] diasSemana = new String[] { "lunes", "martes", "miércoles", "jueves", "viernes", "sabado", "domingo" };
        // También se podría crear e inicializar el array de esta forma:
        //String[] diasSemana = { "lunes", "martes", "miércoles", "jueves", "viernes", "sabado", "domingo" };

        // Recorremos y mostramos (mejor la longitud del array que el número de elementos literal)
        for (int i = 0; i < diasSemana.length; i++) {
            System.out.println(diasSemana[i]);
        }
    }
}
