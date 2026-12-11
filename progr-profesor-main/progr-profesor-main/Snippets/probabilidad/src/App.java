public class App {
    public static void main(String[] args) throws Exception {

        /* Un jugador tiene un 42% de acierto en tiro de tres en baloncesto 
         * ¿Cómo puedo saber si encesta cuando lanza a canasta?
         */

        int probabilidad = 42;

        // Genero un número aleatorio de entre todos los valores probables (desde 0 hasta 100)
        int x = 100;
        int y = 1;
        int aleatorio = ((int)Math.floor(Math.random() * x)) + y;

        // Si ese número está entre 1 y 41 entonces ha encestado
        if (aleatorio <= probabilidad) {
            System.out.println("CANASTA!!!");
        }
        else {
            System.out.println("FALLO!!!");
        }

    }
}
