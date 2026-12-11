import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // Escribe un programa que lea una cantidad indefinida de núm hasta que el
        // usu ingrese un núm negativo. El programa debe mostrar el núm mayor de los
        //núm introducidos utilizando una variable acumuladora.

        int i = 0;

        int x = 0;
        
        while (i >= 0) {
            System.out.print("Dime un número: ");
            i = sc.nextInt();
            sc.nextLine();

            if (i > x) {
                x = i;
            } 
        }
        System.out.println("El mayor numero es: " + x);

    }
}
