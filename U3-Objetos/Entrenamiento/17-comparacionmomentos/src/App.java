import java.time.LocalDateTime;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar la primera fecha y hora
        // Utilizamos el formato ISO_LOCAL_DATE_TIME: "YYYY-MM-DDTHH:MM"
        // El método estático parse de LocalDateTime convierte el texto en un objeto LocalDateTime
        // Lo utilizaremos mucho en el futuro
        // Asumimos que el usuario introduce las fechas y horas en el formato correcto
        
        System.out.print("Introduce la primera fecha y hora (YYYY-MM-DDTHH:MM): ");
        String textoFechaHora1 = scanner.nextLine();
        LocalDateTime fechaHora1 = LocalDateTime.parse(textoFechaHora1);

        System.out.print("Introduce la segunda fecha y hora (YYYY-MM-DDTHH:MM): ");
        String textoFechaHora2 = scanner.nextLine();
        LocalDateTime fechaHora2 = LocalDateTime.parse(textoFechaHora2);

        // Comparar las fechas y horas
        if (fechaHora1.isBefore(fechaHora2)) {
            System.out.println("La primera fecha y hora ocurrió antes que la segunda.");
        } else if (fechaHora1.isAfter(fechaHora2)) {
            System.out.println("La primera fecha y hora ocurrió después que la segunda.");
        } else {
            System.out.println("Ambas fechas y horas son iguales.");
        }

        // Cerrar el scanner
        scanner.close();
    }
}
