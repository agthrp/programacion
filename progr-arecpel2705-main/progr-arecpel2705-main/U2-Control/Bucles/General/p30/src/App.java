import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*Realiza una programa que calcule las horas transcurridas entre dos horas de
    dos días de la semana. No se tendrán en cuenta los minutos ni los segundos.
    El día de la semana se puede pedir como un número (del 1 al 7) o como una
    cadena (de “lunes” a “domingo”). Se debe comprobar que el usuario introduce
    los datos correctamente y que el segundo día es posterior al primero.
         */

        System.out.println("Introduzca el primer dia (Del 1 al 7)");
        String dia1 = sc.nextLine();

        System.out.println("Introduzca la primera hora");
        int hora1 = sc.nextInt();
        sc.nextLine();

        System.out.println("Introduzca el segundo dia (Del 1 al 7)");
        String dia2 = sc.nextLine();

        System.out.println("Introduzca la segunda hora");
        int hora2 = sc.nextInt();
        sc.nextLine();

        boolean dia1bien = 1 >= 7;
        boolean dia2bien = 1 >= 7;

        boolean hora1bien = 1 >= 24;
        boolean hora2bien = 1 >= 24;

        if (!dia1bien || !dia2bien) {
            System.out.println("Introduzca un día válido");
        } else if (!hora1bien || !hora2bien) {
            System.out.println("Introduzca una hora válida");
        } else if (dia1 == dia2) {
            System.out.println("Los dias no pueden ser el mismo");
        }

        while () {
            int hora = ;
            }
        }
    }
}
