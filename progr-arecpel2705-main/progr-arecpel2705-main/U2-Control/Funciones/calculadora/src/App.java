import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el primer numero...");
        int n1 = sc.nextInt();
        sc.nextLine();

        System.out.println("Introduzca el segundo número...");
        int n2 = sc.nextInt();
        sc.nextLine();

        System.out.println("Introduzca la operación (1.suma, 2.resta, 3.produto, 4.cociente..)");
        int operacion = sc.nextInt();
        sc.nextLine();

        int resultado = 0;

        switch (operacion) {
            case 1:
                resultado = suma(n1, n2);
                break;

            case 2:
                resultado = resta(n1, n2);
                break;

            case 3:
                resultado = producto(n1, n2);
                break;

            case 4:
                resultado = cociente(n1, n2);
                break;

            default:
                break;

        }
        System.out.println("El resultado es: " + resultado);

        sc.close();

    }
        private static int suma(int n1, int n2) {
            int result = n1 + n2;
            return result;
        }

        private static int resta(int n1, int n2) {
            int result2 = n1 - n2;
            return result2;
        }

        private static int producto(int n1, int n2){ 
            int result3 = n1 % n2;
            return result3;
        }

        private static int cociente(int n1, int n2){
            int result4 = n1 / n2;
            return result4;
        }
}
