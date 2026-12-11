/* Proyecto 12-rotacion
Escribe un programa que lea 6 números por teclado y que los almacene en un array. Crea
un nuevo array rotando los elementos del array original, es decir, el elemento de la posición
0 debe pasar a la posición 1, el de la 1 a la 2, etc. El número que se encuentra en la última
posición debe pasar a la posición 0. Finalmente, muestra el contenido del array. Usa al
menos 3 funciones. */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int[] numeros = generarNumeros(6, sc);

        int[] rotar = rotamiento(numeros);

        mostrarResultado(rotar);

        sc.close();
    }

    private static int[] generarNumeros(int totalNumeros, java.util.Scanner sc) {
        int[] numeros = new int[totalNumeros];
        for(int i = 0; i < numeros.length; i++) {
            System.out.println("Introduzca el numero que desee:");
            numeros[i] = sc.nextInt();
        }
        return numeros;
    }

    private static int[] rotamiento(int[] numeros) {
        int[] numerosRotados = new int[numeros.length];
        for(int i = 0; i <  numeros.length - 1; i++) {
            numerosRotados[i + 1] = numeros[i];
        }

        return numerosRotados;
    }

    private static void mostrarResultado(int[] numeros) {
        System.out.print("[");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i]);
            if (i < numeros.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println("]");
    }    
}
