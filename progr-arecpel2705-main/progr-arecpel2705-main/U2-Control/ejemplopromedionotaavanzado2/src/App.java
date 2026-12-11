import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
                Scanner scanner = new Scanner(System.in);

        // solicitar al usu notas hasta que el usu ponga 0
        // imprimir la nota media sin contar el 0

        System.out.println("Introduzca una nota (0 para finalizar)");
        int nota = scanner.nextInt();
        scanner.nextLine();



        int sumaNotas = 0;
        int numNotas = 0;

        while (nota > 0) {
            sumaNotas = sumaNotas + nota;
            numNotas++;

            System.out.println("Introduzca una nota (0 para finalizar)");
            nota = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Acaba de introducir las notas nº " + numNotas);

        }

        if (numNotas == 0) {
            System.out.println("No se puede calcular la nota media");
        } else {
            int notaMedia = sumaNotas / numNotas;
        }
    }
}
