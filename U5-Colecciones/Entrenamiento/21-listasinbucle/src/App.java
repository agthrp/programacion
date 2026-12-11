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

        // Mostramos la lista elemento a elemento sin bucle
        System.out.println(lista.get(0));
        System.out.println(lista.get(1));
        System.out.println(lista.get(2));
        System.out.println(lista.get(3));
        System.out.println(lista.get(4));
    }
}
