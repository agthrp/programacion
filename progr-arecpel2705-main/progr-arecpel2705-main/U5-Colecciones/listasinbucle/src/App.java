/* Proyecto 1-arraysinbucle
Declara un array de 5 enteros. Asigna valores (los que quieras) a cada posición del array e
imprime los valores uno a uno sin utilizar ninguna estructura de control. */

import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        // declaramos y creamos la lista
        ArrayList<Integer> lista = new ArrayList<>();

        // 5 numeros
        int n1 = 324;
        int n2 = 33;
        int n3 = 77;
        int n4 = 88;
        int n5 = 1;

        // añadimos los números anteriores a la lista
        lista.add(n1);
        lista.add(n2);
        lista.add(n3);
        lista.add(n4);
        lista.add(n5); //iterado si ponemos delante del n5, un "0,"

        // mostramos la lista elemento a elemento sin bucle
        System.out.println(lista.get(0));
        System.out.println(lista.get(1));
        System.out.println(lista.get(2));
        System.out.println(lista.get(3));
        System.out.println(lista.get(4));

        sc.close();
    }
}
