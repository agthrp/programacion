import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Escáner para entrada de datos
        Scanner scanner = new Scanner(System.in);

        // Solicita la edad
        System.out.print("Introduzca la edad... ");
        int edad = scanner.nextInt();
        scanner.nextLine();

        // Solicita el tipo de entrada
        System.out.print("Introduzca el tipo de entrada... ");
        String tipoEntrada = scanner.nextLine();

        // Convierte el tipo de entrada a mayúsculas para facilitar la comparación
        String tipoEntradaMayusculas = tipoEntrada.toUpperCase();

        // Indican el tipo de entrada
        boolean tipoEntradaNormal = tipoEntradaMayusculas.equals("NORMAL");
        boolean tipoEntradaVIP = tipoEntradaMayusculas.equals("VIP");

        // Indica si la edad es válida en general
        boolean edadValida = edad >= 0 && edad <= 120;

        // Verifica si la entrada es válida
        boolean tipoEntradaValida = tipoEntradaNormal || tipoEntradaVIP;

        if (!edadValida) {
            // La edad introducida no es válida
            System.out.println("La edad introducida no es válida.");
        } else if (!tipoEntradaValida) {
            // El tipo de entrada introducido no es válido
            System.out.println("El tipo de entrada introducido no es válido.");
        } 
        else if (edad < 2 || edad < 5 && tipoEntradaNormal) {
            // Los menores de 2 años no pueden entrar al parque bajo ninguna circunstancia
            // Los menores de 5 años no pueden entrar al parque con entrada normal
            System.out.println("No puede entrar al parque.");
        }
        else if (edad >= 5 && edad < 18 && tipoEntradaNormal) {
            // Los menores de 18 años no pueden entrar al parque solos
            System.out.println("Sólo puede entrar con acompañante.");
        }
        else {
            // Acceso permitido
            System.out.println("Bienvenido al parque.");
        }

        // Cierre del escáner
        scanner.close();
    }
}
