/**
 * Crea un array de 10 números enteros e inicialízalo de forma explícita.
 * Calcula e imprime la suma de todos los elementos.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creación del array y asignación de valores de forma explícita
        int[] numeros = new int[] { 11, 22, 33, 44, 55, 66, 77, 88, 99, 111 };
        // También se podría crear e inicializar el array de esta forma:
        //int[] numeros = { 11, 22, 33, 44, 55, 66, 77, 88, 99, 111 };

        // Suma de sus elementos
        int sumaNumeros = 0;
        for (int i = 0; i < 10; i++) {
            sumaNumeros += numeros[i];
        }

        // Impresión
        System.out.println(sumaNumeros);
    }
}
