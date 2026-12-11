/* Proyecto 3-arrayexplicito
Crea un array de 10 números enteros e inicialízalo de forma explícita. Calcula e imprime la
suma de todos los elementos. */

public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        System.out.println(suma);
    }
}
