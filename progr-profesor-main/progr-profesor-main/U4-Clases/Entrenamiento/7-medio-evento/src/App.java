import java.time.LocalDateTime;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Creación del scanner para entrada de datos
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nombre del evento... ");
        String nombre = scanner.nextLine();

        System.out.print("Fecha y hora del evento (YYYY-MM-DDTHH:MM)... ");
        LocalDateTime fechaHora = LocalDateTime.parse(scanner.nextLine());

        System.out.print("¿Desea indicar lugar y precio? (s/n)... ");
        String opcion = scanner.nextLine();

        // Creamos la referencia, pero no el objeto aún
        Evento evento = null;

        if (opcion.equalsIgnoreCase("s")) {
            System.out.print("Lugar... ");
            String lugar = scanner.nextLine();
            System.out.print("Precio... ");
            double precio = scanner.nextDouble();
            scanner.nextLine();
            // Ahora sí creamos el objeto, y hacemos que la referencia apunte a él
            evento = new Evento(nombre, lugar, fechaHora, precio);
        } else {
            // Ahora sí creamos el objeto, y hacemos que la referencia apunte a él
            evento = new Evento(nombre, fechaHora);
        }

        System.out.println();
        System.out.println(evento.info());

        System.out.print("¿Desea modificar el precio o aplicar un descuento? (1/2)... ");
        int eleccion = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer
        if (eleccion == 1) {
            System.out.print("Introduce el nuevo precio... ");
            double nuevoPrecio = scanner.nextDouble();
            evento.modificarPrecio(nuevoPrecio);
        } else {
            System.out.print("Introduce un porcentaje de descuento... ");
            int descuento = scanner.nextInt();
            evento.modificarPrecio(descuento);
        }

        System.out.println(evento.info());

        if (evento.enCurso()) {
            System.out.println("El evento ya ha comenzado.");
        } else {
            System.out.println("El evento aún no ha comenzado.");
            System.out.println("Horas hasta el inicio: " + evento.horasHastaInicio());
        }

        // Cierre del scanner
        scanner.close();
    }
}
