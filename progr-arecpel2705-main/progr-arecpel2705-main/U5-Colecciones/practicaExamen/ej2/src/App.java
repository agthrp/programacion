/* Proyecto 2-arrayconbucles
Repite el ejercicio anterior pero ahora imprime los valores usando un bucle for, un bucle
while y un bucle do-while. */

public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[5];

        numeros[0] = 1;
        numeros[1] = 4;
        numeros[2] = 54;
        numeros[3] = 14;
        numeros[4] = 21;

        // buble for
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

        // bucle while
        int i = 0;
        while (i < numeros.length) {
            System.out.println(numeros[i]);
            i++;
        }

        // bucle do while
        int j = 0;
        do {
            System.out.println(numeros[j]);
            j++;
        } while (j < numeros.length);
    }
}
