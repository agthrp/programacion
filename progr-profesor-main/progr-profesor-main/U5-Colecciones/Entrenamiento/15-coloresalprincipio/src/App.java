/**
 * Escribe un programa que pida 8 palabras y las almacene en un
 * array. A continuación, las palabras correspondientes a colores se deben
 * almacenar al comienzo y las que no son colores a continuación. Puedes
 * utilizar tantos arrays auxiliares como quieras. Los colores que conoce el
 * programa deben estar en otro array y son los siguientes: verde, rojo, azul,
 * amarillo, naranja, rosa, negro, blanco y morado. Usa al menos 3 funciones
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Empezamos a utilizar constantes
        final int TOTAL_PALABRAS = 8;

        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Array con los colores (con valores explícitos)
        String[] colores = new String[] { "verde", "rojo", "azul",
                "amarillo", "naranja", "rosa", "negro", "blanco", "morado" };

        // Array de números aleatorios
        String[] palabras = generaPalabras(scanner, TOTAL_PALABRAS);
        imprime(palabras);

        // Array sólo con los colores en las primeras posiciones
        // Vamos a necesitar el total de palabras que son colores, por lo que no podemos
        // encapsular este código en una función (con este enfoque para la resolución)
        // El array debe tener la misma longitud que el original (todos podrían ser
        // colores)
        String[] palabrasColores = new String[TOTAL_PALABRAS];
        // Para evitar que salga null al imprimir (en un futuro sabremos qué significa)
        inicializaPalabras(palabrasColores);
        int totalPalabrasColores = 0;
        for (int i = 0; i < palabras.length; i++) {
            if (esColor(palabras[i], colores)) {
                palabrasColores[totalPalabrasColores] = palabras[i];
                totalPalabrasColores++;
            }
        }
        imprime(palabrasColores);

        // Array sólo con los no colores en las primeras posiciones
        // Vamos a necesitar el total de palabras que son no colores, por lo que no
        // podemos
        // encapsular este código en una función (con este enfoque para la resolución)
        // El array debe tener la misma longitud que el original (todos podrían ser
        // no colores)
        String[] palabrasNoColores = new String[TOTAL_PALABRAS];
        // Para evitar que salga null al imprimir (ya sabemos que los array de String inicializan las casillas a null)
        inicializaPalabras(palabrasNoColores);
        int totalPalabrasNoColores = 0;
        for (int i = 0; i < palabras.length; i++) {
            if (!esColor(palabras[i], colores)) {
                palabrasNoColores[totalPalabrasNoColores] = palabras[i];
                totalPalabrasNoColores++;
            }
        }
        imprime(palabrasNoColores);

        // Array con las palabras reorganizadas
        String[] palabrasColoresNoColores = combinaColoresNoColores(palabrasColores, totalPalabrasColores,
                palabrasNoColores, totalPalabrasNoColores);
        imprime(palabrasColoresNoColores);

        // Cerramos el scanner
        scanner.close();
    }

    /**
     * Genera un array con palabras introducidas desde teclado.
     * @param scanner Escáner para lectura.
     * @param totalPalabras Total de palabras que serán leidas.
     * @return Array de palabras.
     */
    private static String[] generaPalabras(java.util.Scanner scanner, int totalPalabras) {
        String[] palabras = new String[totalPalabras];
        for (int i = 0; i < palabras.length; i++) {
            System.out.print("Introduzca una palabra... ");
            palabras[i] = scanner.nextLine();
        }
        return palabras;
    }

    /**
     * Inicializa un array de cadenas de caracteres con "*".
     * @param palabras Array de cadenas.
     */
    private static void inicializaPalabras(String[] palabras) {
        for (int i = 0; i < palabras.length; i++) {
            palabras[i] = "*";
        }
    }

    /**
     * Indica si una palabra es un color.
     * 
     * @param palabra Palabra que queremos evaluar.
     * @param colores Array con los colores.
     * @return Verdadero si es color. Falso en caso contrario.
     */
    private static boolean esColor(String palabra, String[] colores) {
        // Hay que relizar una búsqueda para averiguar si la palabra se encuentra en los
        // colores
        // Utilizamos un bucle while para parar justo cuando la encontremos
        boolean encontrado = false;
        int i = 0;
        while (i < colores.length && !encontrado) {
            if (colores[i].equals(palabra)) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return encontrado;
    }

    /**
     * Crea un array con los colores a la izquierda y los no colores a la
     * derecha.
     * 
     * @param palabrasColores        Array de palabras que son colores a la izquierda.
     * @param totalPalabrasColores   Total de palabras colores.
     * @param palabrasNoColores      Array de palabras que son no colores a la izquierda.
     * @param totalPalabrasNoColores Total de palabras no colores.
     * @return Array con los colores a la izquierda y los no colores a la derecha.
     */
    private static String[] combinaColoresNoColores(String[] palabrasColores, int totalPalabrasColores,
            String[] palabrasNoColores, int totalPalabrasNoColores) {
        String[] palabrasColoresNoColores = new String[palabrasColores.length];

        // Volcamos todos los colores en el array reorganizado
        // Topamos el bucle para no dar vueltas innecesarias
        for (int i = 0; i < totalPalabrasColores; i++) {
            palabrasColoresNoColores[i] = palabrasColores[i];
        }

        // Aquí está la dificultad
        // Tenemos que iterar sobre dos arrays (esto ya le hemos hecho muchas veces),
        // pero en este caso los índices no coinciden (cada array va por su cuenta):
        // El array de no colores debe comenzar en 0 (los no colores están en la
        // izquierda)
        // El array reorganizado no empieza en 0, ya que tiene los colores
        // Una solución sería utilizar dos contadores diferentes, uno para cada array
        // Otra solución sería encontrar la relación entre los dos contadores, que
        // existe:
        for (int i = 0; i < totalPalabrasNoColores; i++) {
            palabrasColoresNoColores[i + totalPalabrasColores] = palabrasNoColores[i];
        }

        return palabrasColoresNoColores;
    }

    /**
     * Imprime por pantalla un array.
     * 
     * @param palabras Array de palabras.
     */
    private static void imprime(String[] palabras) {
        // Pintamos el array entre corchetes, es su típica representación
        System.out.print("[");
        for (int i = 0; i < palabras.length; i++) {
            System.out.print(palabras[i]);
            if (i < palabras.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println("]");
    }

}
