public class App {
    public static void main(String[] args) throws Exception {
        /*
         * siendo:
         * X -> Tamaño del intervalo (número de valores posibles).
         * Y -> Primer número del intervalo.
         * 
         * Ejemplo de uso
         * Para generar un aleatorio entre 3 y 10:
         * X=8 (entre 3 y 10 hay 8 valores)
         * Y=3
         */

        int x = 8;
        int y = 3;

        System.out.println("Generación de un número aleatorio");
        int aleatorio = ((int) Math.floor(Math.random() * x)) + y;
        System.out.println(aleatorio);

        System.out.println("Generación de 100 números aleatorios");
        for (int i = 0; i < 100; i++) {
            aleatorio = ((int) Math.floor(Math.random() * x)) + y;
            System.out.println(aleatorio);
        }
    }
}
