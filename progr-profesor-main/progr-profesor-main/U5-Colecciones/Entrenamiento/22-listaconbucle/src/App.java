import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        // Declaramos y creamos la lista
        ArrayList<Integer> lista = new ArrayList<>();

        // 5 números
        int numero1 = 324;
        int numero2 = 12;
        int numero3 = 0;
        int numero4 = -234;
        int numero5 = 3;

        // Añadimos los números anteriores a la lista
        lista.add(numero1);
        lista.add(numero2);
        lista.add(numero3);
        lista.add(numero4);
        lista.add(numero5);

        // Mostramos la lista elemento a elemento con bucle foreach
        for (Integer numero : lista) {
            System.out.println(numero);
        }

        // Equivalente al bucle anterior
        for (int i = 0; i< lista.size(); i++) {
            int numero = lista.get(i);
            System.out.println(numero);
        }
    }
}
