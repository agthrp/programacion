/* Proyecto 11-cuadradoscubos
Define tres arrays de 20 números enteros cada uno, con nombres numero, cuadrado y
cubo. Carga el array numero con valores aleatorios entre 0 y 100. En el array cuadrado se
deben almacenar los cuadrados de los valores que hay en el array numero. En el array cubo
se deben almacenar los cubos de los valores que hay en numero. A continuación, muestra
el contenido de los tres arrays dispuestos en tres columnas. Usa al menos 3 funciones. */
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = numRam(20, 0, 100);
        int[] cuadrados = calculacadro(numeros);
        int[] cubos = cubos(numeros);

        info(numeros, cuadrados, cubos);
    }

    private static int[] numRam(int total, int desde, int hasta) {
        int[] numero =  new int[total];
        Random random = new Random();
        for (int i = 0; i < numero.length; i++) {
            numero[i] =  random.nextInt(hasta - desde + 1) + desde;
        }
        return numero;
    }

    private static int[] calculacadro(int[] numeros) {
        int[] cuadrado = new int[numeros.length];
        for (int i = 0; i < cuadrado.length; i++) {
            cuadrado[i] = numeros[i] * numeros[i];
        }
        return cuadrado;
    }

    private static int[] cubos(int[] numeros)  {
        int[] cubo = new int[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            cubo[i] = numeros[i] * numeros[i];
        }
        return cubo;
    }

    private static void  info(int[] numeros, int[] cuadrados, int[] cubos) {
        for (int i = 0; i <numeros.length; i++) {
            System.out.println(numeros[i] + " - " + cuadrados[i] + " - " + cubos[i]);
        }
    }
}
