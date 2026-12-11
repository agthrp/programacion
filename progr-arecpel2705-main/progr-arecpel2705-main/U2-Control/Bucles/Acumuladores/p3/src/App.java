import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        //Escribe un programa que lea una serie de números hasta 
        //que se ingrese un 0. El programa debe contar cuántos núm 
        //positivos y cuántos negativos se han ingresado utilizando 
        //variables acumuladoras.

        int num = 1;
        int posi = 0;
        int nega = 0;

        while (num != 0) {
            System.out.println("Dime series de numeros");
            num = sc.nextInt();
            sc.nextLine();

        if (num > 0) {
        posi++;
        } else if (num < 0) {
        nega++;
        } else {
            System.out.println("Se ha acado el bucle");
        }

        }

        System.out.println("Los numeros positivos son: " + posi);
        System.out.println("Los numeros negativos son: " + nega);
        
        sc.close();

    }
}
