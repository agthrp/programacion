import java.util.*;

/**
 * Define tres listas de 20 números enteros cada uno, con nombres numeros,
 * cuadrados y cubos. Carga la lista numeros con valores aleatorios entre 0
 * y 100. En la lista cuadrados se deben almacenar los cuadrados de los valores
 * que hay en la lista numeros. En la lista cubos se deben almacenar los cubos de
 * los valores que hay en numeros. A continuación, muestra el contenido de las
 * tres listas dispuestas en tres columnas. Usa al menos 3 funciones.
 */
public class App {
    public static void main(String[] args) throws Exception {
        final int NUMEROS = 4;

        ArrayList<Integer> numeros = creaListaNumerosAleatorios(NUMEROS);
        ArrayList<Integer> cuadrados = creaListaCuadrados(numeros);
        ArrayList<Integer> cubos = creaListaCubos(numeros);

        imprimeLista(numeros);
        imprimeLista(cuadrados);
        imprimeLista(cubos);

        imprimeEnParalelo(numeros, cuadrados, cubos);
    }

    private static ArrayList<Integer> creaListaNumerosAleatorios(int numeros) {
        ArrayList<Integer> lista = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < numeros; i++) {
            lista.add(random.nextInt(0, 100));
        }
        return lista;
    }

    private static ArrayList<Integer> creaListaCuadrados(ArrayList<Integer> numeros) {
        ArrayList<Integer> cuadrados = new ArrayList<>();
        for (Integer numero : numeros) {
            int cuadrado = numero * numero;
            cuadrados.add(cuadrado);
        }
        return cuadrados;
    }

    private static ArrayList<Integer> creaListaCubos(ArrayList<Integer> numeros) {
        ArrayList<Integer> cubos = new ArrayList<>();
        for (Integer numero : numeros) {
            int cubo = numero * numero * numero;
            cubos.add(cubo);
        }
        return cubos;
    }

    private static void imprimeLista(ArrayList<Integer> lista) {
        for (Integer elemento : lista) {
            System.out.println(elemento); 
        }
    }   

    private static void imprimeEnParalelo(ArrayList<Integer> numeros, 
        ArrayList<Integer> cuadrados, ArrayList<Integer> cubos) {
        int totalNumeros = numeros.size();            
        for (int j = 0; j < totalNumeros; j++) {
            String linea = String.format("%d\t%d\t%d", numeros.get(j), cuadrados.get(j), cubos.get(j));
            System.out.println(linea);
        }
    }
}
