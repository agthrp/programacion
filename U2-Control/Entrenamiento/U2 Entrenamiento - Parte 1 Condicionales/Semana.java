import java.util.Scanner;

public class Semana {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nombre = scanner.nextLine();

        int nota1 = scanner.nextInt();
        scanner.nextLine();

        int nota2 = scanner.nextInt();
        scanner.nextLine();

        int nota3 = scanner.nextInt();
        scanner.nextLine();

        int media = (nota1 + nota2 + nota3) / 3;
        
        if (media >= 5 && media <= 10) {
            System.out.println("Aprobado");
        }
        else if (media < 5 && media >= 0) {
            System.out.println("Suspenso");
        }
        else {
            System.out.println("ERROR");
        }


        

    }
}