/*implementa un programa que calcule la nomina de un empleado en una empresa. Elprograma solicitará un nombre,
num de dias trabajados y un bonus (valor entre 0 y 500)
-Si el valor del bonus no se encuentra el el intervalo espedcificado, se informará al usuariio y 
el programa finaliza.
-El calculo de la nómina se realiza multiplicando por el coeficiente (65) el num de dias trabajados y sumando el bonus.
Debes de implementar y usar 2 funciones:
-Para comprobar si el valor delbonus es válido
-Para realizar el calculo de la nomina
-Para realizar el calculo de las horas extraordinarias*/
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su nombre");
        String nombre = sc.nextLine();

        System.out.println("Ingrese el número de dias trabajados");
        int diasTrabajado = sc.nextInt();
        sc.nextLine();

        System.out.println("Ingrese su bonus (0-500...)");
        int bonus = sc.nextInt();
        sc.nextLine();

        boolean bonusValido = comprueba(bonus);

        if (bonusValido) {
            int nomina = calculo(diasTrabajado, bonus);
            System.out.println("La nomina es de " + nomina);
        }

        sc.close();
    }
    private static boolean comprueba(int bonus) {
        return bonus >= 0 && bonus <= 500;
    }
    private static int calculo(int diasTrabajado, int bonus){
        return diasTrabajado * 65 + bonus;
    }
    private static int calculaHorasExtraordinarias (int diasTrabajado){
        final int coeficiente = 65;
        return (diasTrabajado / 2) * coeficiente;
    }
}
