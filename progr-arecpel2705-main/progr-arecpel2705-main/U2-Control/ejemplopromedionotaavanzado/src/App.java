import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in) ;
        // solicita al usu el nº de notas a introducir
        // posteriormente introduce las notas e imprime la nota media

        int sumaNotas = 0;

        System.out.println("Dime cuantas notas vas a decir");
        int num = scanner.nextInt();
        scanner.nextLine();
        
        for (int i = 0; i < num; i++) {
            System.out.print("Dame tu nota: ");
            int nota = scanner.nextInt();
            scanner.nextLine();

            sumaNotas = sumaNotas + nota;
        }

        int promedio = sumaNotas / num;
        System.out.println("La nota media es " + promedio);

        scanner.close();
    }
}
