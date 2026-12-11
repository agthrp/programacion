/* Proyecto 11-cuadradoscubos
Define tres arrays de 20 números enteros cada uno, con nombres numero, cuadrado y
cubo. Carga el array numero con valores aleatorios entre 0 y 100. En el array cuadrado se
deben almacenar los cuadrados de los valores que hay en el array numero. En el array cubo
se deben almacenar los cubos de los valores que hay en numero. A continuación, muestra
el contenido de los tres arrays dispuestos en tres columnas. Usa al menos 3 funciones. */

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {

        final int NUMEROS = 20;


        ArrayList<Integer> numeros = creaListaNumerosAleatorios(NUMEROS);
        ArrayList<Integer> cuadrados = new ArrayList<>();
        ArrayList<Integer> cubos = new ArrayList<>();

        Random aleatorio = new Random();
        for (int i = 0; i < NUMEROS; i++) {
            numeros.add(aleatorio.nextInt(0, 100));
        }
        //        nombre lista y nombre colección
        /* for (Integer numero : numeros) {
            int cuadrado = numero * numero;
            cuadrados.add(cuadrado);
            int cubo = numero * numero * numero;
            cubos.add(cubo);
        } */

        for (Integer numero : numeros) {
            System.out.println(numero);
        }

        for (Integer cuadrado : cuadrados) {
            System.out.println(cuadrado);
        }

        for (Integer cubo : cubos) {
            System.out.println(cubo);
        }

        imprimeLista(numeros);
        imprimeLista(cuadrados);
        imprimeLista(cubos);

        imprimeEnParalelo(numeros, cuadrados, cubos);

    }

    // creamos una lista donde se añadan automaticamente los numeros aleatorios
    private static ArrayList<Integer> creaListaNumerosAleatorios(int numeros) {
        ArrayList<Integer> lista = new ArrayList<>();
        Random aleatorio = new Random();
        for (int i = 0; i < numeros; i++) {
            lista.add(aleatorio.nextInt(0, 100));        
        }
        return lista;
    }

    private static void creaListaDeCuadrados(ArrayList<Integer> numeros) {
        ArrayList<Integer> cuadrados = new ArrayList<>();
        for (Integer numero : numeros) {
            int cuadrado = numero * numero;
            cuadrados.add(cuadrado);
        }
    }

    private static void creaListaDeCubos(ArrayList<Integer> numeros) {
        ArrayList<Integer> cubos = new ArrayList<>();
        for (Integer numero : numeros) {
            int cubo = numero * numero;
            cubos.add(cubo);
        }
    }

    private static void imprimeLista(ArrayList<Integer> lista) {
        for (Integer elemento : lista) {
            System.out.println(elemento);            
        }
    }

    private static void imprimeEnParalelo(ArrayList<Integer> numeros, ArrayList<Integer> cuadrados, ArrayList<Integer> cubos) {
        int totalNumeros = numeros.size();
        for (int j = 0; j < totalNumeros; j++) {
            String linea = String.format("%d\t%d\t%d", numeros.get(j), cuadrados.get(j), cubos.get(j));
            System.out.println(linea);
        }
    }
}
