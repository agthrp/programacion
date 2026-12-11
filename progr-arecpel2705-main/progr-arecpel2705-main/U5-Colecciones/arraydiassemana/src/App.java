/* Proyecto 10-arraydiassemana
Declara un array de 7 posiciones y rellénalo con los días de la semana. Imprime todos los
días */

public class App {
    public static void main(String[] args) throws Exception {
        String[] dias = new String[7];

        dias[0] = "Lunes";
        dias[1] = "Martes";
        dias[2] = "Miércoles";
        dias[3] = "Jueves";
        dias[4] = "Viernes";
        dias[5] = "Sábado";
        dias[6] = "Domingo";

        for(int i = 0; i < dias.length; i++) {
            System.out.println(dias[i]);
        }
    }
}
