/* Proyecto 3-arrayexplicito
Crea un array de 10 números enteros e inicialízalo de forma explícita. Calcula e imprime la
suma de todos los elementos. */

public class App {
    public static void main(String[] args) throws Exception {
        int numeros[] = new int[10];

        numeros[0] = 1;
        numeros[1] = 11;
        numeros[2] = 14;
        numeros[3] = 71;
        numeros[4] = 31;
        numeros[5] = 22;
        numeros[6] = 89;
        numeros[7] = 99;
        numeros[8] = 55;
        numeros[9] = 66;

        int suma = 0;

        for (int i = 0; i < numeros.length; i++){
            suma = suma + numeros[i];
        }

        System.out.println(suma);

    }
}
