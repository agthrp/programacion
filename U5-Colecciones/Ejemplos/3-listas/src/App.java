import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        int[] miArray = new int[5];
        ArrayList<Integer> miLista = new ArrayList<>();
        ArrayList<LocalDate> miLista2 = new ArrayList<>();
        ArrayList<String> miLista3 = new ArrayList<>();

        Random random = new Random();

        // Doy valor a todas las posiciones del array
        for (int i = 0; i < miArray.length; i++) {
            miArray[i] = random.nextInt(0, 100);
        }

        // Inserto 100 elementos en la lista
        for (int j = 0; j < 5; j++) {
            int numero = random.nextInt(0, 100);
            System.out.println(numero);
            miLista.add(numero);
        }

        for (int k = 0; k < 5; k++) {
            System.out.println(miLista.get(k));
        }

        //miLista.clear();
        //miLista.remove(54);

        for (Integer numero : miLista) {
            System.out.println(numero);
        }

        for (int contador = 0; contador < miLista.size(); contador++) {
            int numero = miLista.get(contador);
            System.out.println(numero);
        }

    }
}
