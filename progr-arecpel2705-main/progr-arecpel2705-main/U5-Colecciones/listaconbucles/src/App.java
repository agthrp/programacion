/* Proyecto 2-arrayconbucles
Repite el ejercicio anterior pero ahora imprime los valores usando un bucle for, un bucle
while y un bucle do-while. */

import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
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
        lista.add(n5);

        // mostramos la lista elemento con bucle
        for (Integer n : lista) {
            System.out.println(n);
        }

        // esto es lo mismo que arriba, solo que el de arriba esta comprimido
        for (int i = 0; i < lista.size(); i++) {
            int n = lista.get(i);
            System.out.println(n);
        }
    }
}
