/**
 * Crea un array de 8 números decimales (float) y rellénalo con los valores que
 * quieras. A continuación busca y muestra el valor máximo y el valor mínimo del
 * array.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creación del array
        float[] decimales = new float[8];

        // Asignación de valores
        decimales[0] = 1.1f;
        decimales[0] = 2.4f;
        decimales[0] = 4.6f;
        decimales[0] = 7.67f;
        decimales[0] = 3.98f;
        decimales[0] = 5.12f;
        decimales[0] = 9.0f;
        decimales[0] = 8.66f;

        // Solución 1: almacenar los valores máximo y mínimo

        // Inicializamos con el primer valor (necesitamos una referencia inicial)
        float valorMaximo = decimales[0];
        float valorMinimo = decimales[0];

        // Recorremos, preguntamos y, si procede, actualizamos
        // Podríamos empezar a contar en 1, ¿sabrías por qué?
        for (int i = 0; i < 8; i++) {
            if (decimales[i] < valorMinimo) {
                valorMinimo = decimales[i];
            }
            if (decimales[i] > valorMaximo) {
                valorMaximo = decimales[i];
            }
        }

        System.out.println("Minimo: " + valorMinimo);
        System.out.println("Maximo: " + valorMaximo);

        // Solución 2: almacenar la posición en la que se encuentran los valores máximo
        // y mínimo

        // Inicializamos con el primer valor (necesitamos una referencia inicial)
        int posicionMaximo = 0;
        int posicionMinimo = 0;

        // Recorremos, preguntamos y, si procede, actualizamos
        // Podríamos empezar a contar en 1, ¿sabrías por qué?
        for (int i = 0; i < 8; i++) {
            if (decimales[i] < decimales[posicionMinimo]) {
                posicionMinimo = i;
            }
            if (decimales[i] > decimales[posicionMaximo]) {
                posicionMaximo = i;
            }
        }

        // Impresión
        System.out.println("Minimo: " + decimales[posicionMinimo]);
        System.out.println("Maximo: " + decimales[posicionMaximo]);
    }
}
