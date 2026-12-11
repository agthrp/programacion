import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
        int x = 8;
        System.out.println(x);

        // Creación de array de enteros
        int[] calificaciones = new int[10];
        System.out.println(calificaciones[3]);

        calificaciones[5] = 10;
        calificaciones[2] = 7;
        System.out.println(calificaciones[5]); 
        calificaciones[9] = 5;

        int i = 0;
        // Cálculos con i
        calificaciones[i + 1] = 666;

        String[] nombres = new String[5];
        System.out.println(nombres[1]);

        LocalDate[] fechas = new LocalDate[5];
        System.out.println(fechas[1]);

        int[] arrayConInicializacionExplicita = new int[] { 4, 99, -56};
        int[] aaa = { 4, 99, -56};




        int[] notas = new int[] { 6, 3, 10, 9, 4, 8 };
        int valorParaBusqueda = 10;

        int posicion = 0;
        boolean encontrado = false;
        while (posicion < notas.length && !encontrado) {
            if (notas[posicion] == valorParaBusqueda) {
                encontrado = true;
            }
            else {
                posicion++;
            }
        }
        
        if (encontrado) {
            System.out.println("Encontrado en la posicion " + posicion);
        }
        else {
            System.out.println("No encontrado.");
        }
    }

}
