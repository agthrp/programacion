import java.time.LocalDateTime;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar la fecha y hora al usuario
        System.out.print("Introduce una fecha y hora (YYYY-MM-DDTHH:MM): ");
        String textoFechaHora = scanner.nextLine();

        // Convertir la cadena a LocalDateTime
        LocalDateTime fechaHoraInicial = LocalDateTime.parse(textoFechaHora);

        // Calcular la nueva fecha y hora
        // Los métodos no modifican el objeto original, sino que devuelven uno nuevo
        // ¿Por qué? Porque los objetos de fecha y hora en Java funcionan así.
        // Fíjate en que puedes encadenar múltiples llamadas a métodos:
        // El resultado de la primera llamada (plusDays) es un nuevo objeto al cual se le
        // aplica la segunda llamada (plusHours)
        LocalDateTime fechaHoraFinal = fechaHoraInicial.plusDays(2).plusHours(3);

        // Mostrar resultados
        System.out.println("Fecha y hora inicial: " + fechaHoraInicial);
        System.out.println("Fecha y hora final:   " + fechaHoraFinal);

        // Cerrar el scanner
        scanner.close();
    }
}
