/* Proyecto 5-arrayparesimpares
Crea un array de 10 enteros y rellénalo con valores aleatorios. Cuenta cuántos números
pares e impares hay e imprime el resultado. */

public class App {
    public static void main(String[] args) throws Exception {
        int[] enteros = {9, 4 , 4, 8, 36, 578, 74, 47, 7, 5};

        int par = 0;
        int impar = 0;

        for (int i = 0; i < enteros.length; i++) {
            if (enteros[i] % 2 == 0) {
                par++;
            } else {
                impar++;
            }
        }

        System.out.println("Pares: " + par + " Impares: " + impar);
    }
}
