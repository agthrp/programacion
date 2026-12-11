import java.time.LocalDate;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar la fecha al usuario
        System.out.print("Introduce una fecha (YYYY-MM-DD): ");
        String textoFecha = scanner.nextLine();

        // ATENCIÓN: Convertir la cadena a LocalDate
        // Usamos LocalDate.parse() que espera el formato ISO (YYYY-MM-DD)
        // Esto será muy habitual en el futuro
        // Se asume que el usuario no se equivoca al introducir la fecha
        LocalDate fechaIntroducida = LocalDate.parse(textoFecha);

        // Obtener la fecha actual
        LocalDate fechaActual = LocalDate.now();

        // Comparar fechas
        if (fechaIntroducida.isBefore(fechaActual)) {
            System.out.println("La fecha introducida es anterior a la fecha actual.");
        } else if (fechaIntroducida.isAfter(fechaActual)) {
            System.out.println("La fecha introducida es posterior a la fecha actual.");
        } else {
            System.out.println("La fecha introducida es igual a la fecha actual.");
        }

        // Cerrar el scanner
        scanner.close();
    }
}
