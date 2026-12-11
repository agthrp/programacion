import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // pedir edad usu y tipo entrada (normal o vip)
        // mostrar mensajes de error si algo no se cumple
        // si se cumple es Bienvenido al parque

        System.out.println("Introduzca su edad:");
        int edad = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Introduzca el tipo de entrada que tienes:");
        String tipo = scanner.nextLine();

        String tipomin = tipo.toLowerCase();

        boolean tipoValid = tipomin.equals("normal") || tipomin.equals("vip");
        boolean edadValid = edad >= 0 && edad <= 120;

        if (!edadValid) {
            System.out.println("Introduzca una edad válida.");
        } else if (edadValid) {
            if (edad < 5) {
                System.out.println("Los menores de 5 años no pueden entrar.");
            } else if (edad >= 5 && edad < 18) {
                System.out.println("Los mayores de 5 años y los menores de 18 pueden entrar sólo con acompañante.");
            } else {
                System.out.println("Bienvenido al parque");
            }
        } else if (tipomin.equals("vip")) {
            if (edad < 2) {
                System.out.println("Los menores de 2 años no pueden entrar con Vip.");
            } else {
                System.out.println("Bienvenido al parque");
            }
        } else {
            System.out.println("Bienvenido al parque.");
        }
    }
}
