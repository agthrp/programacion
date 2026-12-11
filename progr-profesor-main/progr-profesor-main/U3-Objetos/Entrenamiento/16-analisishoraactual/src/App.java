import java.time.LocalTime;

public class App {
    public static void main(String[] args) throws Exception {
        // Obtener la hora actual del sistema
        // LocalTime no tiene constructores públicos, se usa el método estático now()
        // Pero el efecto es el mismo que usar un constructor, se crea un nuevo objeto
        LocalTime horaActual = LocalTime.now();

        // Mostrar hora, minutos y segundos
        System.out.println("Hora actual:");
        System.out.println("Hora: " + horaActual.getHour());
        System.out.println("Minutos: " + horaActual.getMinute());
        System.out.println("Segundos: " + horaActual.getSecond());

        // Sumar 90 minutos
        LocalTime horaMas90 = horaActual.plusMinutes(90);

        // Mostrar resultado
        System.out.println();
        System.out.println("Hora tras sumar 90 minutos: " + horaMas90);
    }
}
