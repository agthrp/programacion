import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // Realiza un programa que vaya pidiendo núm hasta que se introduzca un
        // num negativo y nos diga cuantos núm se han introducido, la media de
        // los impares y el mayor de los pares. El núm negativo sólo se utiliza para
        // indicar el final de la introducción de datos pero no se incluye en el cómputo.
        
        int contarImp = 0;
        int sumaImp = 0;
        int impar = 0;

        int num = 1;

        int parmayor = 0;
        int i = 0 - 1;
        int tipo = i % 2;

        while (num > 0) {
            System.out.println("Introduce números (Negativo para finalizar)");
            num = sc.nextInt();
            sc.nextLine();

            i++;
            if (tipo == 0) {
                System.out.println("Este número es par");
                if (num > parmayor) {
                    parmayor = num > num;
                }
            } else if (tipo != 0){
                System.out.println("Este número es impar");
                contarImp++;
                int mediaImp = sumaImp / contarImp;
            }
        }
        System.out.println("Se han introducido " + i + " números");

        sc.close();
    }
}
