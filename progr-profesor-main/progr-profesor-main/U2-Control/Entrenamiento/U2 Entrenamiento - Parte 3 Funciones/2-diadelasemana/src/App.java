import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Dime un número del 1 al 7... ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        String texto = traduceDia(numero);
        System.out.println(texto);

        scanner.close();
    }

    private static String traduceDia(int numeroDia) {
        String textoDia;
        switch (numeroDia) {
            case 1:
                textoDia = "Lunes";
                break;
            case 2:
                textoDia = "Martes";
                break;
            case 3:
                textoDia = "Miércoles";
                break;
            case 4:
                textoDia = "Jueves";
                break;
            case 5:
                textoDia = "Viernes";
                break;
            case 6:
                textoDia = "Sábado";
                break;
            case 7:
                textoDia = "Domingo";
                break;
            default:
                textoDia = "Día no válido";
                break;
        }

        return textoDia;
    }
}
