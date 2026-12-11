/**
 * Repite el ejercicio anterior pero ahora imprime los valores usando un bucle
 * for, un bucle while y un bucle do-while.
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Creación del array
        int[] numeros = new int[5];

        // Asignación de valores
        numeros[0] = 12;
        numeros[1] = 8;
        numeros[2] = 3;
        numeros[3] = 1;
        numeros[4] = 99;

        // Recorrido completo utilizando bucles
        // Atención a los límites:
        // Primera iteración: la variable contador debe ser 0
        // Última iteración: la variable contador debe ser 4 (tamaño del array - 1)

        // Recorrido completo utilizando un bucle for
        for (int i = 0; i < 5; i++) {
            System.out.println(numeros[i]);
        }

        // Recorrido completo utilizando un bucle while
        int j = 0;
        while (j < 5) {
            System.out.println(numeros[j]);
            j++;
        }

        // Recorrido completo utilizando un bucle do-while
        int k = 0;
        do {
            System.out.println(numeros[k]);
            k++;
        } while (k < 5);
    }
}
