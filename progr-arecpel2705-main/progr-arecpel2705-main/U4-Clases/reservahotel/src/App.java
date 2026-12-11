/* Crea una clase ReservaHotel que represente una reserva de hotel. Una reserva debe
almacenar información básica sobre el cliente y las fechas de estancia.
La reserva debe permitir:
● Crear una reserva indicando el nombre del cliente, la fecha de entrada y la fecha de
salida. También debe ser posible crear una reserva indicando solo el nombre del
cliente y la fecha de entrada, asumiendo una estancia de una sola noche.
● Calcular el número total de noches de la reserva.
● Comprobar si la reserva es válida (la fecha de salida debe ser posterior a la de
entrada).
● Indicar si la reserva incluye una fecha concreta proporcionada como parámetro
(sería como preguntar: ¿el 22 de octubre está incluido en la reserva?). Se asume
que la fecha de entrada sí está incluida, mientras que la fecha de salida no.
● Obtener una descripción textual de la reserva con toda la información relevante.
La clase no debe realizar entrada ni salida por consola.
Para comprobar su correcto funcionamiento utiliza la clase App para:
● Pedir por teclado los datos necesarios para crear una o varias reservas.
● Crear los objetos correspondientes usando los distintos constructores.
● Llamar a todos los métodos de la clase y mostrar los resultados por consola. */
import java.time.LocalDate;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime su nombre");
        String nombre = sc.nextLine();

        System.out.println("Dime la fecha de entrada");
        LocalDate fechaEntrada = sc.

        ReservaHotel reserva = new ReservaHotel(nombre, null, null)

        sc.close();
    }
}
