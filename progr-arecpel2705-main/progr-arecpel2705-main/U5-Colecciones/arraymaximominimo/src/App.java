/* Proyecto 4-arraymaximominimo
Crea un array de 8 números decimales (float) y rellénalo con los valores que quieras. A
continuación busca y muestra el valor máximo y el valor mínimo del array */

public class App {
    public static void main(String[] args) throws Exception {
        float[] numeros = {8.5f, 50.2f, 6.3f, 41.1f, 45.9f, 78.4f, 99.9f, 55.5f};

        float maximo = numeros[0];
        float minimos = numeros[0];

        for (int i = 0; i < numeros.length; i++) {
            if(numeros[i] > maximo) {
                maximo = numeros[i];
            } 
            if (numeros[i] < minimos) {
                minimos = numeros[i];
            }
        }

        System.out.println("Máx: " + maximo);
        System.out.println("Min: " + minimos);

    }
}
