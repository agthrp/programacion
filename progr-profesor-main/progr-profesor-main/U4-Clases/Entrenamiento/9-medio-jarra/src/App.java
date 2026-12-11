import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduzca la capacidad de la jarra 1... ");
        double jarra1Capacidad = scanner.nextDouble();
        scanner.nextLine();

        // Creamos la jarra 1 con la capacidad introducida y la rellenamos completamente
        Jarra jarra1 = new Jarra(jarra1Capacidad);
        jarra1.rellenar();

        System.out.print("Introduzca la capacidad de la jarra 2... ");
        double jarra2Capacidad = scanner.nextDouble();
        scanner.nextLine();

        // Creamos la jarra 2 con la capacidad introducida y la rellenamos a la mitad
        Jarra jarra2 = new Jarra(jarra2Capacidad, jarra2Capacidad / 2);

        System.out.println("Jarra 1: " + jarra1.info());
        System.out.println("Jarra 2: " + jarra2.info());

        jarra1.vertir(0.5);

        System.out.println("Jarra 1: " + jarra1.info());

        jarra2.rellenar();
        jarra2.vertir();

        System.out.println("Jarra 2: " + jarra2.info());

        jarra1.rellenar(0.1);
        System.out.println("Jarra 1: " + jarra1.info());

        scanner.close();
    }
}
