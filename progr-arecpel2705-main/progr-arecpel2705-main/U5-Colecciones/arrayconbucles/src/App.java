/* Proyecto 2-arrayconbucles
Repite el ejercicio anterior pero ahora imprime los valores usando un bucle for, un bucle
while y un bucle do-while. */

public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[5];

        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        // FOR
        System.out.println("Bucle for:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }


        // WHILE
        System.out.println("Bucle while:");
        int i = 0;
        while (i < numeros.length) {
            System.out.println(numeros[i]);
            i++;
        }

        // DO-WHILE 
        System.out.println("Bucle do-while:");
        i = 0;
        do {
            System.out.println(numeros[i]);
            i++;
        } while (i < numeros.length);
    }
}
