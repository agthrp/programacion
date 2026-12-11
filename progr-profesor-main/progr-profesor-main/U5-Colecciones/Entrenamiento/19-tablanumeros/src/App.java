import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        final int FILAS = 6;
        final int COLUMNAS = 10;

        int[][] tablaNumeros = generaAleatorios(FILAS, COLUMNAS, 0, 1000);
        imprime(tablaNumeros);

        // Imprime máximo y mínimo
        int[] posicionMinimo = minimoTabla(tablaNumeros);
        int[] posicionMaximo = maximoTabla(tablaNumeros);
        System.out.println("Mínimo:" + posicionMinimo[0] + ", " + posicionMinimo[1]);
        System.out.println("Máximo:" + posicionMaximo[0] + ", " + posicionMaximo[1]);
    }

    private static int[] maximoTabla(int[][] tablaNumeros) {
        int[] posicionMaximo = new int[2];
        int maximo = tablaNumeros[0][0];
        for (int i = 0; i < tablaNumeros.length; i++) {
            for (int j = 0; j < tablaNumeros[0].length; j++) {
                if (tablaNumeros[i][j] > maximo) {
                    maximo = tablaNumeros[i][j];
                    posicionMaximo[0] = i;
                    posicionMaximo[1] = j;
                }
            }
        }
        return posicionMaximo;
    }

    private static int[] minimoTabla(int[][] tablaNumeros) {
        int[] posicionMinimo = new int[2];
        int minimo = tablaNumeros[0][0];
        for (int i = 0; i < tablaNumeros.length; i++) {
            for (int j = 0; j < tablaNumeros[0].length; j++) {
                if (tablaNumeros[i][j] < minimo) {
                    minimo = tablaNumeros[i][j];
                    posicionMinimo[0] = i;
                    posicionMinimo[1] = j;
                }
            }
        }
        return posicionMinimo;
    }

    private static void imprime(int[][] tablaNumeros) {
        for (int i = 0; i < tablaNumeros.length; i++) {
            System.out.print("[");
            for (int j = 0; j < tablaNumeros[0].length; j++) {
                System.out.print(tablaNumeros[i][j]);
                System.out.print(" ");
            }
            System.out.println("]");
        }
    }

    /**
     * Devuelve un array de números aleatorios dado un intervalo.
     * 
     * @param totalNumeros El tamaño del array
     * @param desde        Límite inferior del intervalo.
     * @param hasta        Límite superior del intervalo.
     * @return Array de números aleatorios.
     */
    private static int[][] generaAleatorios(int filas, int columnas, int desde, int hasta) {
        int[][] tablaNumeros = new int[filas][columnas];
        Random random = new Random();
        for (int i = 0; i < tablaNumeros.length; i++) {
            for (int j = 0; j < tablaNumeros[0].length; j++) {
                tablaNumeros[i][j] = random.nextInt(hasta - desde + 1) + desde;
            }
        }
        return tablaNumeros;
    }
}
