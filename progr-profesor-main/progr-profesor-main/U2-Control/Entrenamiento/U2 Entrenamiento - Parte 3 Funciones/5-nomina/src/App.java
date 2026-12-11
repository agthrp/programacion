import java.util.Scanner;

public class App {
        
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        final int COEFICIENTE = 65;
        final int BONUS_MINIMO = 0;
        final int BONUS_MAXIMO = 500;

        System.out.println("CÁLCULO DE NÓMINA");

        System.out.print("Introduzca el nombre del empleado... ");
        String nombre = scanner.nextLine();

        System.out.print("Introduzca el número de días trabajados... ");
        int numeroDiasTrabajados = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Introduzca el bonus (0-500)... ");
        int bonus = scanner.nextInt();
        scanner.nextLine();

        boolean bonusValido = validaBonus(bonus, BONUS_MINIMO, BONUS_MAXIMO);

        if (bonusValido) {
            int nomina = calculaNomina(numeroDiasTrabajados, bonus, COEFICIENTE);
            System.out.println("La nómina de " + nombre + " asciende a " + nomina + "€");
        } else {
            System.out.println("Bonus no válido");
        }

        scanner.close();
    }

    private static boolean validaBonus(int bonus, int bonusMinimo, int bonusMaximo) {
        return bonus >= bonusMinimo && bonus <= bonusMaximo;
    }

    private static int calculaNomina(int numeroDiasTrabajados, int bonus, int coeficiente) {
        return numeroDiasTrabajados * coeficiente + bonus;
    }
}
