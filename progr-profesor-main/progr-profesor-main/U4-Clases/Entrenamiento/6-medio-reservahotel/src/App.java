import java.time.LocalDate;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Creación del scanner
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nombre del cliente: ");
        String nombre = scanner.nextLine();

        System.out.print("Fecha de entrada (YYYY-MM-DD): ");
        LocalDate entrada = LocalDate.parse(scanner.nextLine());

        System.out.print("¿Desea indicar fecha de salida? (s/n): ");
        String opcion = scanner.nextLine();

        // Creamos la referencia, pero no el objeto aún
        ReservaHotel reserva = null;

        if (opcion.equalsIgnoreCase("s")) {
            System.out.print("Fecha de salida (YYYY-MM-DD): ");
            LocalDate salida = LocalDate.parse(scanner.nextLine());
            // Ahora sí creamos el objeto, y hacemos que la referencia apunte a él
            reserva = new ReservaHotel(nombre, entrada, salida);
        } else {
            // Ahora sí creamos el objeto, y hacemos que la referencia apunte a él
            reserva = new ReservaHotel(nombre, entrada);
        }

        System.out.println();
        System.out.println(reserva.info());
        // Forma compacta de un condicional que solo tiene una instrucción en cada rama
        System.out.println("¿Reserva válida? " + (reserva.esValida() ? "Sí" : "No"));

        System.out.print("Introduce una fecha para comprobar si está incluida (YYYY-MM-DD): ");
        LocalDate fechaConsulta = LocalDate.parse(scanner.nextLine());

        System.out.println( "¿La reserva incluye esa fecha? " + (reserva.incluyeFecha(fechaConsulta) ? "Sí" : "No"));

        // Cierre del scanner
        scanner.close();
    }
}
