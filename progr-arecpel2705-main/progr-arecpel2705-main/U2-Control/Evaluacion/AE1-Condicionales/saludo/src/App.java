import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // programa q pida al usu nombre y apellido
        // si alguno está vacio o son iguales se mandara un mensaje
        // sino se saludara como "Hola nompre apellido!!"

        System.out.println("Introduzca su nombre");
        String nom = scanner.nextLine();

        System.out.println("Introduzca su apellido");
        String ape = scanner.nextLine();

        boolean igual = nom.equals(ape);
        int nomvacio = nom.length();
        int apevacio = ape.length();

        if (igual) {
            System.out.println("El nombre y apellidos son iguales.");
        } else if (nomvacio == 0) {
            System.out.println("El nombre está vacío.");
        } else if (apevacio == 0) {
            System.out.println("El apellido está vacío.");
        } else {
            System.out.println("Hola " + nom + " " + ape + "!!!");
        }
    }
}
