import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduzca el primer número... ");
        int numero1 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Introduzca el segundo número... ");
        int numero2 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Introduzca la operación (1: Suma, 2: Resta, 3: Producto, 4: Cociente)... ");
        int operacion = scanner.nextInt();
        scanner.nextLine();

        int resultado;

        switch (operacion) {
            case 1:
                resultado = suma(numero1, numero2);
                break;
            case 2:
                resultado = resta(numero1, numero2);
                break;
            case 3:
                resultado = producto(numero1, numero2);
                break;
            case 4:
                resultado = cociente(numero1, numero2);
                break;
            default:
                resultado = 0;
                break;
        }

        System.out.println("El resultado es " + resultado);

        scanner.close();
    }

    private static int suma(int n1, int n2) {
        int res = n1 + n2;
        return res;
    }
    
    private static int resta(int n1, int n2) {
        int res = n1 - n2;
        return res;
    }

    private static int producto(int n1, int n2) {
        int res = n1 * n2;
        return res;
    }

    private static int cociente(int n1, int n2) {
        int res = n1 / n2;
        return res;
    }
}
